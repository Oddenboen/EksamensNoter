package Opgaver.GUI;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class Gui extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        primaryStage.setTitle("Test vindue");
        GridPane pane1 = new GridPane();
        GridPane pane2 = new GridPane();
        initContet(pane1,pane2);

        HBox root = new HBox(10);
        root.getChildren().addAll(pane1,pane2);

        Scene scene = new Scene(root);

        primaryStage.setHeight(800);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void initContet(GridPane pane1, GridPane pane2) {
        paneSettings(pane1,pane2);
        firstPane(pane1);
        secondPane(pane2);
    }

    private static void paneSettings(GridPane firstPane, GridPane secondPane) {
        firstPane.setPadding(new Insets(20));
        firstPane.setHgap(10);
        firstPane.setVgap(10);

        secondPane.setPadding(new Insets(20));
        secondPane.setHgap(10);
        secondPane.setVgap(10);
    }
    ListView<Integer> lvInteger = new ListView<>();
    Button btnSortering = new Button("En knap");
    ListView<Character> lvChar = new ListView<>();

    private void firstPane(GridPane pane) {
        Label grossister = new Label("Integers");
        pane.add(grossister,0,0);
        lvInteger.getItems().addAll(1,2,3,4,5);
        pane.add(lvInteger,0,1,3,1);

        pane.add(btnSortering,0,2);
        pane.add(lvChar,0,3);
        lvChar.getItems().addAll('c','A','b');
        lvChar.setOnMouseClicked(e -> {
            Character selectedChar = lvChar.getSelectionModel().getSelectedItem();
            if (selectedChar != null)
                clickChar(selectedChar);
        });
        btnSortering.setOnAction(e -> System.out.println("Denne funktion er ikke færdig implementeret"));
    }

    TextField tfTal = new TextField();
    Button btnPrint = new Button("Udskriv tal");
    TextField tfUdskriv = new TextField();
    private void secondPane(GridPane pane) {
        tfTal.setPromptText("Skriv et tal");
        pane.add(tfTal,0,0);
        pane.add(btnPrint,0,1);
        btnPrint.setOnAction(e-> printTal());
        tfUdskriv.setEditable(false);
        pane.add(tfUdskriv,0,2);
    }

    private void printTal() {
        try {
            double tal = Double.parseDouble(tfTal.getText());
            tfUdskriv.setText(String.valueOf(tal));
        } catch (NumberFormatException e) {
            System.out.println("Ugyldigt input");
        }
    }

    private void clickChar(Character c) {
        System.out.println(c);
    }
}
