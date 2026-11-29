package landkreuzer.de.foliox;

import java.awt.event.MouseEvent;
import java.beans.EventHandler;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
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
        });
        return table;
    }


    public static void save(TableView<String[]> table, File file) throws IOException {
        List<String> lines =  new ArrayList<>();
        for (String[] row : table.getItems()) {
            lines.add(String.join(" | ", row));
        }
    }


    public static MenuButton createColumnToggle(TableView<?> table) {
        MenuButton button = new MenuButton("Spalten");
        for (TableColumn<?, ?> col : table.getColumns()) {
            CheckMenuItem item = new CheckMenuItem(col.getText());
            item.selectedProperty().bindBidirectional(col.visibleProperty());
            button.getItems().add(item);
        }


        ContextMenu contextMenu = new ContextMenu();
        MenuItem testItem = new MenuItem("Test");
        testItem.setOnAction(e -> System.out.println("Test clicked"));
        contextMenu.getItems().add(testItem);
        table.setContextMenu(contextMenu);

        return button;
    }
}
//public static void removeBook(TableView<String[]> String UUID)
