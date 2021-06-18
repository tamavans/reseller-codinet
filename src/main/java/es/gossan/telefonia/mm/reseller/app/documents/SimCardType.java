package es.gossan.telefonia.mm.reseller.app.documents;

public enum SimCardType {

    PRE_PAY("1"), POST_PAY("0");

    private String masMovilId = null;

    private SimCardType(String masMovilId) {
        this.masMovilId = masMovilId;
    }

    public String getMasMovilId() {
        return this.masMovilId;
    }

    public static SimCardType of(String masMovilId) {
        for (SimCardType item : SimCardType.values())
            if (item.getMasMovilId().equalsIgnoreCase(masMovilId))
                return item;
        return null;
    }
}
