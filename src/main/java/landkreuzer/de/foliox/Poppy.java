package landkreuzer.de.foliox;

import javafx.animation.PauseTransition;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.Border;
import javafx.scene.layout.BorderPane;
import javafx.stage.Popup;
import javafx.stage.PopupWindow;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.awt.event.ActionEvent;
import java.awt.event.MouseEvent;
import java.beans.EventHandler;
import java.io.File;
import java.util.EventListener;

public class Poppy {

    public static void errorPopup(Stage stage, Label errorHead, Label errorTail) { // ich weiß das die bennenung der Variablen scheiße ist *_*


        Popup popup = new Popup();

        BorderPane layout = new BorderPane();
        layout.onMouseClickedProperty(e -> );

        ImageView alertIcon = new ImageView(String.valueOf(Poppy.class.getResource("/landkreuzer/de/foliox/" + "alertIcon.svg")));


        popup.getContent().add(layout);

    }
}