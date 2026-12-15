package landkreuzer.de.foliox;

import java.net.URL;
import java.util.LinkedHashMap;
import java.util.Map;

import javafx.animation.PauseTransition;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.Popup;
import javafx.stage.Stage;
import javafx.util.Duration;


public class TableviewSidePanelBook {

    private static final LinkedHashMap<String, String> itemMap = new LinkedHashMap<>();
    private static TableView<Map.Entry<String, String>> table;


    public static VBox create(String defImageName, Stage primaryStage) {
        VBox root = new VBox(10);
        root.setFillWidth(true);
        root.setPadding(new Insets(10));
        root.setMaxWidth(550);
        root.setPrefWidth(400);

        itemMap.clear();
        itemMap.put("UUID:",       "n/d");
        itemMap.put("Barcode:",    "n/d");
        itemMap.put("Title:",      "n/d");
        itemMap.put("Author:",     "n/d");
        itemMap.put("Publisher:",  "n/d");
        itemMap.put("Type:",       "n/d");
        itemMap.put("Language:",   "n/d");
        itemMap.put("Borrowed:",   "n/d");
        itemMap.put("Category:",   "n/d");
        itemMap.put("Condition:",  "n/d");
        itemMap.put("Available:",  "n/d");




        VBox items = new VBox(20);
        items.setPadding(new Insets(10));
        VBox.setVgrow(items, Priority.ALWAYS);

        table = new TableView<>();
        table.setPlaceholder(new Label("n/d"));

        table.setRowFactory(tableview -> {
            final TableRow row = new TableRow<>();
            final Tooltip tooltip = new Tooltip();
            tooltip.setShowDelay(Duration.millis(200));

            row.hoverProperty().addListener((obs, wasHovered, isNowHovered) -> {
                final Map.Entry<String, String> item = (Map.Entry<String, String>) row.getItem();
                if (isNowHovered && item != null) {
                    tooltip.setText(item.getKey() + " " + item.getValue());
                    if (row.getTooltip() == null) {
                        row.setTooltip(tooltip);
                    }
                } else if (!isNowHovered) {
                    row.setTooltip(null);
                }
            });
            return row;
        });

        TableColumn<Map.Entry<String, String>, String> keyCol = new TableColumn<>("Feld");
        keyCol.setCellValueFactory(cd -> new SimpleStringProperty(cd.getValue().getKey()));
        keyCol.setSortable(false);
        keyCol.setResizable(false);
        keyCol.setPrefWidth(100);

        TableColumn<Map.Entry<String, String>, String> valueCol = new TableColumn<>("Wert");
        valueCol.setCellValueFactory(cd -> new SimpleStringProperty(cd.getValue().getValue()));
        valueCol.setSortable(false);
        valueCol.setResizable(false);
        valueCol.setPrefWidth(400);

        table.getColumns().addAll(keyCol, valueCol);
        table.setItems(FXCollections.observableArrayList(itemMap.entrySet()));

        VBox.setVgrow(table, Priority.SOMETIMES);
        items.getChildren().add(table);

        root.getChildren().addAll(createCover(primaryStage, defImageName), items);

        return root;
    }


    public static void update(Media selected) {
        if (table == null || selected == null) return;

        itemMap.put("UUID:",       String.valueOf(selected.getUuid()));
        itemMap.put("Barcode:",    String.valueOf(selected.getBarcode()));
        itemMap.put("Title:",      String.valueOf(selected.getTitle()));
        itemMap.put("Author:",     String.valueOf(selected.getAuthor()));
        itemMap.put("Publisher:",  String.valueOf(selected.getPublisher()));
        itemMap.put("Type:",       String.valueOf(selected.getType()));
        itemMap.put("Language:",   String.valueOf(selected.getLanguage()));
        itemMap.put("Borrowed:",   String.valueOf(selected.getBorrowed()));
        itemMap.put("Category:",   String.valueOf(selected.getCategory()));
        itemMap.put("Condition:",  String.valueOf(selected.getCondition()));
        itemMap.put("Available:",  String.valueOf(selected.getAvailable()));

        table.refresh();
    }


    public static ScrollPane createCover(Stage primaryStage, String defImageName) {
        VBox content = new VBox(20);
            content.setPadding(new Insets(10));

        URL resource = TableviewSidePanelBook.class.getResource("/landkreuzer/de/foliox/" + defImageName);
            if (resource != null) {
            ImageView defImage = new ImageView(new Image(resource.toExternalForm()));
            defImage.setPreserveRatio(true);
            defImage.setFitWidth(150);
            content.getChildren().add(defImage);
        } else {
            Label popupLabel = new Label("Default Image was not found: " + defImageName);
            popupLabel.setStyle("-fx-background-color: #39b0bf; -fx-padding: 8; -fx-border-color: black;");
            Poppy.popupErrorDisplay(primaryStage, popupLabel);
        }

        ScrollPane scrollPane = new ScrollPane(content);
            scrollPane.setFitToWidth(true);

            return scrollPane;
    }



}