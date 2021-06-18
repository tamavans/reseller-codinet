package es.gossan.telefonia.mm.reseller.app.services.it.movil;

public enum StatusLineAction {
    CALL_BARING("J"), HOT_LINE("H"), FRAUDE("F"), HURTO("H"), DESBLOQUEO("R");
    private String code;

    private StatusLineAction(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }
}
