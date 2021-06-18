package es.gossan.telefonia.mm.reseller.app.documents;

public enum TypeCustomerPort {

    COMPANY("0"), PERSON("1");

    private String masMovilId;

    private TypeCustomerPort(String masMovilId) {
        this.masMovilId = masMovilId;
    }

    public String getMasMovilId() {
        return masMovilId;
    }

}
