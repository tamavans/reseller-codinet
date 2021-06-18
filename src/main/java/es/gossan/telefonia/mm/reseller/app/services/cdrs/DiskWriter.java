package es.gossan.telefonia.mm.reseller.app.services.cdrs;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import es.gossan.telefonia.mm.reseller.app.RuleException;
import es.gossan.telefonia.mm.reseller.app.documents.security.Domain;
import es.gossan.telefonia.mm.reseller.app.services.security.DomainService;

@Component
@Scope("prototype")
public class DiskWriter {

    private static final Logger LOGGER = LogManager.getLogger(DiskWriter.class);

    @Autowired
    private DomainService domainService;

    private List<Domain> domainList = null;
    private String fileName = null;
    private Map<String, FileWriter> writerDomain;

    public void init() {
        domainList = domainService.findAll();
        domainList.stream().forEach(d -> {
            if (StringUtils.isBlank(d.getPathCDRS()) || !new File(d.getPathCDRS()).exists())
                throw new RuleException("No existe directorio para la descarga de cdrs");
        });
        fileName = null;
    }

    public void open(String file) throws IOException {
        fileName = file;
        writerDomain = new HashMap<>();
    }

    public boolean exists(String file) {
        for (Domain domain : domainList)
            if (!StringUtils.isBlank(domain.getPathCDRS()) && new File(domain.getPathCDRS() + "/" + file).exists())
                return true;
        return false;
    }

    public void writeLine(String line, Domain domain) throws IOException {
        if (!writerDomain.containsKey(domain.getId())) {
            writerDomain.put(domain.getId(), new FileWriter(new StringBuilder(domain.getPathCDRS()).append("/").append(fileName).toString()));
        }
        writerDomain.get(domain.getId()).write(line);
        writerDomain.get(domain.getId()).write("\n");
    }

    public void closeFiles() {
        writerDomain.values().stream().forEach(file -> {
            try {
                file.flush();
            } catch (IOException e) {
                LOGGER.error(e.getMessage(), e);
            }
            try {
                file.close();
            } catch (IOException e) {
                LOGGER.error(e.getMessage(), e);
            }
        });
        writerDomain = null;
    }
}
