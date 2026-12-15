package landkreuzer.de.foliox;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.scene.control.*;


public final class TableviewFactory {

    private TableviewFactory() {}

    public static TableView<String[]> create(ArrayList<String> columns, String[][] contents) {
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
        table.getSelectionModel().selectedItemProperty().addListener((obs, oldItem, newItems) -> {
            System.out.println(Arrays.deepToString(newItems));
            TableviewSidePanelBook.update(new Media(java.util.Arrays.asList(newItems)));
        });

        return table;
    }


    public static void save(TableView<String[]> table, File file) throws IOException {
        List<String> lines =  new ArrayList<>();
        for (String[] row : table.getItems()) {
            lines.add(String.join(" | ", row));
        }
    }
}

//public static void removeBook(TableView<String[]> String UUID)
