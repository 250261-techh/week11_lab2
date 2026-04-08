package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;



public class LayoutExplorer extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        Button File = new Button("File");
        Button Save = new Button("Save");
        Button Cancel = new Button("Cancel");
        HBox hbox = new HBox(File, Save,Cancel);
        hbox.setSpacing(10);
        hbox.setPadding(new Insets(10));
        hbox.setStyle("-fx-background-color: gold;");
        hbox.setAlignment(Pos.TOP_LEFT);

        Label Courses = new Label("Courses");
        Label Course1 = new Label("CS101");
        Label Course2 = new Label("CS201");
        Label Course3 = new Label("CS221");
        Label Course4 = new Label("CS301");
        VBox vbox = new VBox(Courses,Course1,Course2,Course3,Course4);
        vbox.setPadding(new Insets(10));
        vbox.setSpacing(8);

        Label firstname = new Label("First name");
        TextField first = new TextField();
        Label lastname = new Label("Last Name");
        TextField last = new TextField();
        GridPane gridPane = new GridPane();
        gridPane.add(firstname,0,0);
        gridPane.add(first,0,1);
        gridPane.add(lastname,1,0);
        gridPane.add(last,1,1);
        gridPane.setAlignment(Pos.CENTER);
        gridPane.setHgap(5);
        gridPane.setVgap(5);
        gridPane.setPadding(new Insets(10));


        BorderPane root = new BorderPane();
        root.setTop(hbox);
        root.setLeft(vbox);
        root.setCenter(gridPane);
        stage.setTitle("LayoutExplorer");
        stage.setScene(new Scene(root,450,300));
        stage.show();

    }
}
