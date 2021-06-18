package es.gossan.telefonia.mm.reseller.app.dto.it.movil;

public enum RiskAction {

    AMPLIACION_RIESGO_MES_EN_CURSO("A"),

    CAMBIO_RIESGO_MENSUAL("M"),

    BLOQUEO_LINEA_SUPERA_R_MENSUAL("L"),

    NO_BLOQUEO_LINEA_SUPERA_R_MENSUAL("U"),

    NO_DESBLOQUEO_AUTO_DIA_UNO("K"),

    DESBLOQUEO_AUTO_DIA_UNO("H");

    private String action;

    private RiskAction(String action) {
        this.action = action;
    }

    public String getAction() {
        return action;
    }
}
