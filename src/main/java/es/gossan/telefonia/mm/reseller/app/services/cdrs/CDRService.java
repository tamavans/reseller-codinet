package es.gossan.telefonia.mm.reseller.app.services.cdrs;

import java.io.InputStream;
import java.util.List;

import es.gossan.telefonia.mm.reseller.app.RuleException;

public interface CDRService {

    void recoveryCDRS();

    List<String> downloadList();

    InputStream getFile(String fileName) throws RuleException;
}
