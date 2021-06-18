package es.gossan.telefonia.mm.reseller.app.documents;

import java.util.Optional;

import org.apache.commons.lang3.StringUtils;

public enum EstadoCliente {

    ACTIVO("000"), BLOQUEADO("300"), BAJA("400"), BAJA_SOLICITADA("500");

    private String code;

    private EstadoCliente(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    public static final Optional<EstadoCliente> of(String source) {
        for (EstadoCliente estado : EstadoCliente.values()) {
            if (StringUtils.equalsIgnoreCase(estado.name(), source) || StringUtils.equalsIgnoreCase(estado.code, source))
                return Optional.of(estado);
        }
        return Optional.empty();
    }
}
