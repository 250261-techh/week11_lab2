package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class TrafficLight extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        Circle circle1 = new Circle(30);
        Circle circle2 = new Circle(30);
        Circle circle3 = new Circle(30);
        Text stop = new Text("Stop");
        stop.setFont(Font.font("Times New Roman", FontWeight.BOLD,18));
        VBox vbox = new VBox(circle1,circle2,circle3,stop);
        vbox.setSpacing(5);
        vbox.setPadding(new Insets(20));
        vbox.setAlignment(Pos.CENTER);
        circle1.setFill(Color.RED);
        circle2.setFill(Color.YELLOW);
        circle3.setFill(Color.GREEN);

        circle1.setOpacity(1);
        circle2.setOpacity(0.3);
        circle3.setOpacity(0.3);




        StackPane root = new StackPane(vbox);
        stage.setTitle("Traffic Light");
        Scene scene = new Scene(root, 300, 500);
        scene.setFill(Color.DARKGRAY);
        stage.setScene(scene);
        stage.show();


    }
}
