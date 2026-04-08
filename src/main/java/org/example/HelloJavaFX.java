package org.example;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;


public class HelloJavaFX extends Application {
    @Override
            public void start(Stage primaryStage){
        Text name = new Text("Shaxriyor Do'ngboyev");
        name.setFont(Font.font("Times New Roman", FontWeight.BOLD, FontPosture.ITALIC, 20));
        Text id = new Text("ID: 250261");
        id.setFill(Color.RED);

        VBox box = new VBox(10, name, id);
        box.setAlignment(Pos.CENTER);

        StackPane root = new StackPane(box);
        primaryStage.setTitle("Student Card");
        primaryStage.setScene(new Scene(root,300,150));
        primaryStage.show();








    }
    public static void main(String[] args){
        launch(args);
    }


}
