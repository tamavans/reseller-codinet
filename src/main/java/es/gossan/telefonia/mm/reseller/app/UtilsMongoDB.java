package es.gossan.telefonia.mm.reseller.app;

public final class UtilsMongoDB {

    private StringBuilder searchText;

    private UtilsMongoDB(String text) {
        searchText = new StringBuilder(text);
    }

    public static UtilsMongoDB instance(String text) {
        return new UtilsMongoDB(text);
    }

    public UtilsMongoDB addIgnoreCase() {
        searchText.append("/i");
        return this;
    }

    public UtilsMongoDB addComodin() {
        searchText.append("*");
        return this;
    }

    public String toString() {
        return searchText.toString();
    }

    public UtilsMongoDB leftComodin() {
        searchText.insert(0, "*");
        return this;
    }
}
