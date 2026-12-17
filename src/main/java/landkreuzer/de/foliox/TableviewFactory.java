package landkreuzer.de.foliox;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;


public final class TableviewFactory {

    private TableviewFactory() {}

    public static TableView<String[]> create(ArrayList<String> columns, String[][] contents, Stage primaryStage) {
        TableView<String[]> table = new TableView<>();
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);

        for (int i = 0; i < columns.size(); i++) {
            final int colIndex = i;
            TableColumn<String[], String> column = new TableColumn<>(columns.get(i));
            column.setCellValueFactory(cell -> {
                String[] row = cell.getValue();
                return new SimpleStringProperty(colIndex < row.length ? row[colIndex] : "");
            });
            table.getColumns().add(column);
        }
        table.setItems(FXCollections.observableArrayList(contents));

        return table;
    }

    public static HBox bottomBar() {

        HBox bar = new HBox();



        Button searchButton = new Button("Search");
        bar.getChildren().add(searchButton);

        return bar;
    }


    public static void save(TableView<String[]> table, File file) throws IOException {
        List<String> lines =  new ArrayList<>();
        for (String[] row : table.getItems()) {
            lines.add(String.join(" | ", row));
        }
    }
}

//public static void removeBook(TableView<String[]> String UUID)
