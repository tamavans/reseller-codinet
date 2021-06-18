package es.gossan.telefonia.mm.reseller.app;

public class BusinessException extends Exception {

    /**
     * 
     */
    private static final long serialVersionUID = 3206952563516000922L;

    private BusinessErrorCode erroCode;

    public BusinessException(String name) {
        super(name);
    }

    public BusinessException(String name, BusinessErrorCode erroCode) {
        super(name);
        this.erroCode = erroCode;
    }

    public BusinessException(String name, Exception e) {
        super(name, e);
    }

    public BusinessErrorCode getCodError() {
        return erroCode;
    }
}
