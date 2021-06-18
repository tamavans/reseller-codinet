package es.gossan.telefonia.mm.reseller.app.documents;

public enum TipoDocumentoFiscal {
    // No soportado por API DNI,
    NIF, CIF, PAS, NIE, RES, NO_DEF;

    public static TipoDocumentoFiscal of(String type) {
        for (TipoDocumentoFiscal item : TipoDocumentoFiscal.values())
            if (item.name().equalsIgnoreCase(type))
                return item;
        return NO_DEF;
    }
}
