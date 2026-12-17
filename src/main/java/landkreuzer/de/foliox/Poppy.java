package landkreuzer.de.foliox;

import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Popup;
import javafx.stage.Stage;


public class Poppy {

    public static Popup errorPopup(Label errorHead, Label errorTail, Stage stage) {
        Popup popup = new Popup();

        errorHead.setTextFill(Color.WHITE);
        errorHead.setStyle("-fx-font-weight: bold;");
        errorTail.setTextFill(Color.LIGHTGRAY);
        popup.show(stage);
        VBox layout = new VBox(5, errorHead, errorTail);
        layout.setPadding(new Insets(10));
        layout.setMinSize(160, 65);
        layout.setStyle("-fx-background-color: #442222;"
                + "-fx-border-color: #ff5555;"
                + "-fx-background-radius: 6; -fx-border-radius: 6;");

        layout.setOnMouseClicked(e -> popup.hide());

        popup.getContent().add(layout);
        popup.setAutoFix(true);

        Platform.runLater(() -> {
            popup.setX(stage.getX() + stage.getWidth()  - popup.getWidth()  - 10);
            popup.setY(stage.getY() + stage.getHeight() - popup.getHeight() - 10);
        });

        popup.show(stage);

        return popup;
    }
}