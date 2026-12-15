package landkreuzer.de.foliox.Enum;

public enum MediaType implements EnumParser.Labeled {
    BUCH("Buch"),
    ZEITSCHRIFT("Zeitschrift"),
    DVD("DVD");

    private final String label;

    MediaType(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}