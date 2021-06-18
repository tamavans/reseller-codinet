package es.gossan.telefonia.mm.reseller.app.dto.it.movil;

public enum TypeShareBonus {

    NEW("0"), USED("1");

    private String value;

    private TypeShareBonus(String value) {
        this.value = value;
    }

    public String value() {
        return this.value;
    }
}
