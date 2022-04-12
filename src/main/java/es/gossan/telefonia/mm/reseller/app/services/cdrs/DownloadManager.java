package es.gossan.telefonia.mm.reseller.app.services.cdrs;

import java.util.List;
import java.util.function.Consumer;

import es.gossan.telefonia.mm.reseller.app.BusinessException;

public interface DownloadManager {
    List<String> getFiles();

    void processFile(String fileName, Consumer<String> consumer) throws BusinessException;

    void connect();

    void disconnect();
}
