package es.gossan.telefonia.mm.reseller.app.services.cdrs;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;
import java.util.function.Consumer;

import javax.validation.constraints.NotEmpty;

import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.Session;

import es.gossan.telefonia.mm.reseller.app.BusinessException;

@Component("sftpConnector")
@Scope("prototype")
public class SFTPConnector implements DownloadManager {

    private static final Logger LOGGER = LogManager.getLogger(SFTPConnector.class);

    @NotEmpty
    @Value("${app.reseller.it.mm.movil.cdr.sftp.host}")
    private String host;
    @NotEmpty
    @Value("${app.reseller.it.mm.movil.cdr.sftp.port}")
    private int port;
    @NotEmpty
    @Value("${app.reseller.it.mm.movil.cdr.sftp.user}")
    private String user;
    @NotEmpty
    @Value("${app.reseller.it.mm.movil.cdr.sftp.pass}")
    private String pass;
    @NotEmpty
    @Value("${app.reseller.it.mm.movil.cdr.sftp.dir}")
    private String dir;
    @NotEmpty
    @Value("${app.reseller.it.mm.movil.cdr.dir.mirror}")
    private String mirrorPath;

    private boolean openConnection;
    private ChannelSftp sftpChannel;
    private Session session;

    public SFTPConnector() {
        openConnection = false;
        sftpChannel = null;
        session = null;
    }

    @SuppressWarnings("unchecked")
    public List<String> getFiles() {
        List<String> fileNameList = null;
        if (openConnection) {
            try {
                fileNameList = new ArrayList<>();

                if (StringUtils.isBlank(dir))
                    sftpChannel.cd("/");
                else
                    sftpChannel.cd(dir);

                Vector<ChannelSftp.LsEntry> vector;

                vector = sftpChannel.ls("mvno_*");

                for (ChannelSftp.LsEntry entry : vector) {
                    fileNameList.add(entry.getFilename());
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
            if (!sftpChannel.isConnected()) {
                LOGGER.info("Close connection, retry... ");
                connect();
            }
            try {
                sftpChannel.lcd(mirrorPath);
                sftpChannel.get(fileName, fileName);

                reader = new BufferedReader(new InputStreamReader(new FileInputStream(mirrorPath + "/" + fileName), StandardCharsets.ISO_8859_1));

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
            JSch jsch = new JSch();

            session = jsch.getSession(user, host, port);
            session.setPassword(pass);
            session.setConfig("StrictHostKeyChecking", "no");
            session.connect();

            sftpChannel = (ChannelSftp) session.openChannel("sftp");
            sftpChannel.connect();
            openConnection = sftpChannel.isConnected();
        } catch (Exception ex) {
            LOGGER.error(ex.getMessage(), ex);
        }
    }

    public void disconnect() {
        if (sftpChannel != null && sftpChannel.isConnected()) {
            try {
                sftpChannel.disconnect();
            } catch (Exception e) {
                // No hacemos nada
            }
        }

        if (session != null && session.isConnected()) {
            try {
                session.disconnect();
            } catch (Exception e) {
                // No hacemos nada
            }
        }
    }
}
