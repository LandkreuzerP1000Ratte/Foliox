package landkreuzer.de.foliox.Enum;

public enum MediaCondition implements EnumParser.Labeled {
    GUT("Gut"),
    MITTEL("Mittel"),
    SCHLECHT("Schlecht");

    private final String label;

    MediaCondition(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}