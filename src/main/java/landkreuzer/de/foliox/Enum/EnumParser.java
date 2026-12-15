package landkreuzer.de.foliox.Enum;

public final class EnumParser {
    private EnumParser() {}

    public static <E extends Enum<E> & Labeled> E parse(Class<E> type, String text) {
        if (text == null || text.isBlank()) return null;
        String t = text.trim();
        for (E e : type.getEnumConstants()) {
            if (e.getLabel().equalsIgnoreCase(t) || e.name().equalsIgnoreCase(t)) {
                return e;
            }
        }
        throw new IllegalArgumentException(
                "Unbekannter " + type.getSimpleName() + ": '" + text + "'");
    }

    public interface Labeled {
        String getLabel();
    }
}