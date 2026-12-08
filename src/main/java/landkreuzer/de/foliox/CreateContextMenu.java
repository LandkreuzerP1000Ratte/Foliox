package landkreuzer.de.foliox;

import javafx.event.EventHandler;
import javafx.scene.control.*;
import javafx.stage.WindowEvent;


public final class CreateContextMenu {

    private CreateContextMenu() {}

    public static ContextMenu create(TableView<?> table) {
        ContextMenu rootMenu = new ContextMenu();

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

        rootMenu.getItems().add(ShowOrHideColoumns(table));

        return null;
    }


    public static MenuItem ShowOrHideColoumns(TableView<?> table) {
        Menu menu = new Menu();

        for (TableColumn<?, ?> column : table.getColumns()) {
            CheckMenuItem item = new CheckMenuItem(column.getText());
            item.setSelected(column.isVisible());

            item.selectedProperty().addListener((obs, oldValue, newValue) -> {
                column.setVisible(newValue);
                System.out.println(newValue);
            });

            column.visibleProperty().addListener((obs, oldValue, newValue) -> {
                item.setSelected(newValue);
                System.out.println(newValue);

            });

            menu.getItems().add(item);
        }
        return menu;
    }
}
