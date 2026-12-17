package landkreuzer.de.foliox;

import landkreuzer.de.foliox.Enum.*;

import java.nio.file.Path;
import java.util.List;
import java.util.UUID;

public record Media(
        UUID uuid,
        String barcode,
        String title,
        String author,
        String publisher,
        MediaType type,
        MediaLanguage language,
        String borrowed,
        MediaCategory category,
        MediaCondition condition,
        Boolean available
) {


    public Media(List<String> item) {
        this(
                UUID.fromString(item.get(0).trim()),
                item.get(1),
                item.get(2),
                item.get(3),
                item.get(4),
                EnumParser.parse(MediaType.class, item.get(5)),
                EnumParser.parse(MediaLanguage.class, item.get(6)),
                item.get(7),
                EnumParser.parse(MediaCategory.class, item.get(8)),
                EnumParser.parse(MediaCondition.class, item.get(9)),
                Boolean.parseBoolean(item.get(10).trim())
        );
    }

    public UUID getUuid() {
        return uuid;
    }

    public String getBarcode() {
        return barcode;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getPublisher() {
        return publisher;
    }

    public MediaType getType() {
        return type;
    }

    public MediaLanguage getLanguage() {
        return language;
    }

    public String getBorrowed() {
        return borrowed;
    }

    public String getBorrowedText() {
        return borrowed == null || borrowed.isBlank() ? "n/d" : borrowed;
    }

    public MediaCategory getCategory() {
        return category;
    }

    public MediaCondition getCondition() {
        return condition;
    }

    public Boolean getAvailable() {
        return available;
    }
}