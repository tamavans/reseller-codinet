package es.gossan.telefonia.mm.reseller.app.services.cdrs;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import javax.validation.constraints.NotEmpty;

import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import es.gossan.telefonia.mm.reseller.app.FinalkeyProperties;
import es.gossan.telefonia.mm.reseller.app.MessagesUtils;
import es.gossan.telefonia.mm.reseller.app.RuleException;
import es.gossan.telefonia.mm.reseller.app.documents.Customer;
import es.gossan.telefonia.mm.reseller.app.documents.security.Domain;
import es.gossan.telefonia.mm.reseller.app.services.CustomerService;
import es.gossan.telefonia.mm.reseller.app.services.MailService;
import es.gossan.telefonia.mm.reseller.app.services.security.AuthenticationService;

@Service
public class CDRServiceImpl implements CDRService {
    private static final int INDEX_REF_CUSTOMER = 1;
    private static final Logger LOGGER = LogManager.getLogger(CDRServiceImpl.class);

    @NotEmpty
    @Value("${app.reseller.it.mm.movil.cdr.filter.prefix}")
    private String prefix = "mvno_F44941-";

    @Autowired
    private MailService mailService;
    @Autowired
    @Qualifier("sftpConnector")
    private DownloadManager downloadManager = null;
    @Autowired
    private DiskWriter cdrWriterConnector;
    @Autowired
    private AuthenticationService authenticationService;
    @Autowired
    private CustomerService customerService;
    @Autowired
    private MessagesUtils messagesUtils;

    @Value("${app.reseller.it.mm.movil.cdr.error.mail}")
    private String mailError;

    @Override
    @Scheduled(cron = "${app.reseller.schedule.cdrs.recovery.cron}")
    public void recoveryCDRS() {
        List<String> errores = new ArrayList<>();

        try {
            downloadManager.connect();
            cdrWriterConnector.init();
            List<String> listFileName = downloadManager.getFiles();
            if (listFileName != null && !listFileName.isEmpty()) {
                for (String fileName : listFileName) {
                    if (!cdrWriterConnector.exists(fileName)) {
                        LOGGER.info("Fichero: " + fileName + ": En proceso");
                        try {
                            try {
                                cdrWriterConnector.open(fileName);
                                downloadManager.processFile(fileName, line -> {
                                    Optional<Customer> customer = customerService.findByRefNoDomain(getRefCustomer(line));
                                    if (customer.isPresent()) {
                                        try {
                                            cdrWriterConnector.writeLine(line, customer.get().getDomain());
                                        } catch (Exception e) {
                                            LOGGER.error(String.format("Fichero %s Cliente %s error al escribir la line { %s }", fileName,
                                                    customer.get().getRefClienteMasMovil(), line));
                                            LOGGER.error(e.getMessage(), e);
                                            errores.add(String.format("Fichero %s Cliente %s error al escribir la line { %s }.", fileName,
                                                    customer.get().getRefClienteMasMovil(), line));
                                        }
                                    } else {
                                        LOGGER.error(String.format("Fichero %s Cliente %s no existe.", fileName, getRefCustomer(line)));
                                        errores.add(String.format("Fichero %s Cliente %s no existe.", fileName, getRefCustomer(line)));
                                    }
                                });
                            } catch (Exception e) {
                                LOGGER.error(String.format("Fichero %s No procesado correctamente.", fileName));
                                LOGGER.error(e.getMessage(), e);
                                errores.add(String.format(
                                        "Fichero %s No procesado correctamente. Se recomienda borrar carpeta para reintentar la descarga", fileName));
                            }
                            LOGGER.info("Fichero: " + fileName + ": Finalizado");
                        } finally {
                            try {
                                cdrWriterConnector.closeFiles();
                            } catch (Exception ex) {
                                LOGGER.error(ex.getMessage(), ex);
                            }
                        }
                    }
                }
            }
        } finally {
            downloadManager.disconnect();
        }
        if (errores != null && !errores.isEmpty()) {
            StringBuilder sbuild = new StringBuilder("Errores al descargar los CDRS\n\n");
            errores.stream().forEach(err -> sbuild.append(err).append("\n"));
            mailService.sendMessage(mailError, "Error Descarga CDRS " + new SimpleDateFormat("dd/MM/yyyy").format(new Date()), sbuild.toString());
        }
    }

    public List<String> downloadList() {

        Optional<Domain> domain = authenticationService.domain();
        if (domain.isPresent() && !StringUtils.isBlank(domain.get().getPathCDRS()))
            return Arrays.stream(new File(domain.get().getPathCDRS()).listFiles()).filter(file -> file.isFile())
                    .map(file -> StringUtils.replace(file.getName(), prefix, "")).sorted((f1, f2) -> f2.compareTo(f1)).collect(Collectors.toList());
        else
            return Collections.emptyList();

    }

    public InputStream getFile(String fileName) throws RuleException {
        Optional<Domain> domain = authenticationService.domain();
        if (domain.isPresent()) {
            File fileDownload = new File(new StringBuilder(domain.get().getPathCDRS()).append("/").append(prefix).append(fileName).toString());
            if (fileDownload.exists() && fileDownload.canRead()) {
                try {
                    return new FileInputStream(fileDownload);
                } catch (FileNotFoundException e) {
                    LOGGER.error(e.getMessage(), e);
                    throw new RuleException(messagesUtils.getMessage(FinalkeyProperties.GENERIC_RESOURCE_NOT_FOUND));
                }
            }
            fileDownload = null;
        }
        return new ByteArrayInputStream(new byte[] {});
        // return new FileInputStream(
        // new StringBuilder(dir).append("/").append(prefix).append(fileName).append("/").append(domain.getName()).toString());

    }

    private String getRefCustomer(String line) {
        return StringUtils.split(line, ";")[INDEX_REF_CUSTOMER];
    }
}
