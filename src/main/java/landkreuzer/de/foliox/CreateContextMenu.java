package landkreuzer.de.foliox;

import javafx.event.EventHandler;
import javafx.scene.control.*;
import javafx.stage.WindowEvent;


public final class CreateContextMenu {

    private CreateContextMenu() {}

    public static ContextMenu create(TableView<?> table) {
        ContextMenu rootMenu = new ContextMenu();
        rootMenu.setAutoHide(true);
        rootMenu.setPrefWidth(50);
        rootMenu.setOnShowing(new EventHandler<WindowEvent>() {
            public void handle(WindowEvent windowEvent) {
                System.out.println("showing");
            }
        });

        rootMenu.setOnShown(new EventHandler<WindowEvent>() {
            public void handle(WindowEvent windowEvent) {
                System.out.println("shown");
            }
        });

        rootMenu.getItems().add(showOrHideColumns(table));
        return rootMenu;
    }


    public static MenuItem showOrHideColumns(TableView<?> table) {
        Menu menu = new Menu("Spalten");

        for (TableColumn<?, ?> column : table.getColumns()) {
            CheckMenuItem item = new CheckMenuItem(column.getText());
            item.selectedProperty().bindBidirectional(column.visibleProperty());
            menu.getItems().add(item);
        }

        return menu;
    }
}
