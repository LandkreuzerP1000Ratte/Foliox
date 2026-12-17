package landkreuzer.de.foliox;

import java.io.File;
import java.io.IOException;
import java.util.*;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.SplitPane;
import javafx.scene.control.TableView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;


public class Main extends Application {

    public static void main(String[] args) throws IOException {
        launch(args);
        AppPaths.init();
    }

    private final ArrayList<String> tableColumns = new ArrayList<>(List.of("UUID", "Barcode", "Title", "Author", "Publisher", "Type", "Language", "Borrowed", "Category", "Condition", "Available"));


    @Override
    public void start(Stage primaryStage) {

        BorderPane root = new BorderPane();

        File bookFile = new File(System.getProperty("user.dir"),
                "src/main/resources/landkreuzer/de/foliox/formated_books.txt");

        String[][] allRows = FileEditor.readAll(bookFile).toArray(new String[0][]);

        TableView<String[]> tabl = TableviewFactory.create(tableColumns, allRows, primaryStage);
        VBox table = new VBox(tabl);
        VBox.setVgrow(table, Priority.ALWAYS);
        table.setMinWidth(250);


        Scene scene = new Scene(root, 1280, 800, Color.web("#313131"));
        System.out.println("created:" + scene);

        VBox sidePanel = TableviewSidePanelBook.create("ImagePlaceholder.png", tabl, primaryStage);
        sidePanel.setMinWidth(350);
        sidePanel.setPrefWidth(450);
        sidePanel.setMaxWidth(550);

        HBox bar = TableviewFactory.bottomBar();
        bar.setMaxHeight(50);
        bar.setBackground(new Background(new BackgroundFill(Color.RED, CornerRadii.EMPTY, Insets.EMPTY)));
        VBox vBox = new VBox(table, bar);


        SplitPane split = new SplitPane(vBox, sidePanel);

        Map<String, Node> pages = new LinkedHashMap<>();
        pages.put("Bücher", split);
        pages.put("Schüler", new Label("Schüler kommt noch"));
        pages.put("Öffnungszeiten", new Label("Öffnungszeiten kommt noch"));
        pages.put("Einstellungen", new Label("Einstellungen kommt noch"));

        root.setLeft(new StagePanel(root, pages));
        root.setCenter(split);

        tabl.setContextMenu(CreateContextMenu.create(tabl));

        scene.getStylesheets().add(Objects.requireNonNull(getClass().getResource("prism-dark.css")).toExternalForm());

        primaryStage.setTitle("Foliox");
        primaryStage.setScene(scene);
        primaryStage.setFullScreen(false);
        primaryStage.setFullScreenExitHint("");
        primaryStage.show();

        Platform.runLater(() -> split.setDividerPositions(0.7));
    }
}