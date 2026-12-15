package landkreuzer.de.foliox.Enum;

public enum MediaLanguage implements EnumParser.Labeled {
    DEUTSCH("Deutsch"),
    ENGLISCH("Englisch"),
    FRANZOESISCH("Französisch"),
    POLNISCH("Polnisch"),
    SPANISCH("Spanisch"),
    NIEDERLAENDISCH("Niederländisch");

    private final String label;

    MediaLanguage(String label) {
        this.label = label;
    }

    @Override
    public String getLabel() {
        return label;
    }

    @Override
    public String toString() {
        return label;
    }
}