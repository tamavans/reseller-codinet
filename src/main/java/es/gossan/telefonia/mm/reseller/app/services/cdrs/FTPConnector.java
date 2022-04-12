package es.gossan.telefonia.mm.reseller.app.services.cdrs;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.function.Consumer;

import javax.validation.constraints.NotEmpty;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.jscape.inet.ftp.Ftp;
import com.jscape.inet.ftp.FtpFile;

import es.gossan.telefonia.mm.reseller.app.BusinessException;

@Component("ftpConnector")
@Scope("prototype")
public class FTPConnector implements DownloadManager {

    private static final Logger LOGGER = LogManager.getLogger(FTPConnector.class);

    @NotEmpty
    @Value("${app.reseller.it.mm.movil.cdr.ftp.host}")
    private String host;
    @NotEmpty
    @Value("${app.reseller.it.mm.movil.cdr.ftp.port}")
    private int port;
    @NotEmpty
    @Value("${app.reseller.it.mm.movil.cdr.ftp.user}")
    private String user;
    @NotEmpty
    @Value("${app.reseller.it.mm.movil.cdr.ftp.pass}")
    private String pass;
    @NotEmpty
    @Value("${app.reseller.it.mm.movil.cdr.dir.mirror}")
    private String mirrorPath;

    private boolean openConnection;
    private Ftp ftp = null;

    public FTPConnector() {
        openConnection = false;
        ftp = null;
    }

    @SuppressWarnings("unchecked")
    public List<String> getFiles() {
        List<String> fileNameList = null;
        if (openConnection) {
            try {
                Enumeration<FtpFile> results = ftp.getDirListing("mvno_*");
                // ftp.listFiles("/", (file) -> StringUtils.startsWith(file.getName(), "mvno_"));
                FtpFile file = null;
                fileNameList = new ArrayList<>(150);
                while (results.hasMoreElements()) {
                    file = results.nextElement();
                    fileNameList.add(file.getFilename());
                }
            } catch (Exception ex) {
                LOGGER.error(ex.getMessage(), ex);
            }
        }
        return fileNameList;
    }

    public void processFile(String fileName, Consumer<String> consumer) throws BusinessException {
        BufferedReader reader = null;
        if (openConnection) {
            if (!ftp.isConnected()) {
                LOGGER.info("Close connection, retry... ");
                connect();
            }
            try {
                // ByteArrayOutputStream ftpFileContent = new ByteArrayOutputStream(400_000);
                // ftp.download(ftpFileContent, fileName);
                //
                // reader = new BufferedReader(
                // new InputStreamReader(new ByteArrayInputStream(ftpFileContent.toByteArray()), StandardCharsets.ISO_8859_1));
                // ftpFileContent = null;

                reader = new BufferedReader(new InputStreamReader(new FileInputStream(ftp.download(fileName)), StandardCharsets.ISO_8859_1));

                String line = null;

                while ((line = reader.readLine()) != null) {
                    consumer.accept(line);
                }
            } catch (Exception e) {
                LOGGER.error(e.getMessage(), e);
                throw new BusinessException(e.getMessage(), e);
            } finally {
                if (reader != null) {
                    try {
                        reader.close();
                    } catch (IOException e) {
                        LOGGER.error(e.getMessage(), e);
                    }
                }

            }
        } else {
            throw new BusinessException("No connection!");
        }
    }

    public void connect() {
        openConnection = false;
        try {
            ftp = new Ftp(host, user, pass, port);
            ftp.connect();
            ftp.setLocalDir(new File(mirrorPath));
            openConnection = ftp.isConnected();
        } catch (Exception ex) {
            LOGGER.error(ex.getMessage(), ex);
        }
    }

    public void disconnect() {
        if (ftp != null && ftp.isConnected()) {
            try {
                ftp.disconnect();
            } catch (Exception e) {
                LOGGER.error(e.getMessage(), e);
            }
        }
    }
}
