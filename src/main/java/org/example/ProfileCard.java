package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class ProfileCard extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        Label name =new Label("Mark Grayson");
        name.setFont(Font.font("Times New Roman",FontWeight.BOLD,20));
        name.setTextFill(Color.WHITE);
        name.setStyle("-fx-background-color: #2C3E50;");
        HBox hbox = new HBox(name);
        hbox.setPadding(new Insets(12));
        hbox.setAlignment(Pos.TOP_CENTER);



        GridPane gridPane = new GridPane();
        gridPane.setVgap(10);
        gridPane.setHgap(10);
        gridPane.setPadding(new Insets(20));
        gridPane.add(new Label("Department:"),0,0);
        gridPane.add(new Label("Physics"),1,0);
        gridPane.add(new Label("Year:"),0,1);
        gridPane.add(new Label("Freshman"),1,1);
        gridPane.add(new Label("GPA:"),0,2);
        gridPane.add(new Label("3.1"),1,2);


        Label univeristy = new Label("New Uzbekistan University");
        univeristy.setAlignment(Pos.CENTER);
        univeristy.setStyle("-fx-background-color: #ECF0F1; -fx-font-size: 13;");
        univeristy.setPadding(new Insets(8));


        BorderPane root = new BorderPane();
        root.setTop(hbox);
        root.setCenter(gridPane);
        root.setBottom(univeristy);

        stage.setTitle("Profile Card");
        stage.setScene(new Scene(root,400,250));
        stage.show();
    }
}
