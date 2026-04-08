package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Ellipse;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;



public class ShapesPanel extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {

        Rectangle rect= new Rectangle(80,60);
        rect.setArcWidth(20);
        rect.setArcHeight(20);
        rect.setFill(Color.RED);
        rect.setStroke(Color.BLACK);
        rect.setStrokeWidth(2);

        Circle circle= new Circle(40);
        circle.setFill(Color.BLUE);
        circle.setStroke(Color.BLACK);
        circle.setStrokeWidth(2);

        Ellipse ellipse = new Ellipse(50,30);
        ellipse.setStroke(Color.BLACK);
        ellipse.setStrokeWidth(2);





        HBox hbox = new HBox(20, rect, circle, ellipse);
        hbox.setPadding(new Insets(20));
        primaryStage.setTitle("Shapes");
        primaryStage.setScene(new Scene(hbox, 400, 200));
        primaryStage.show();
    }
}
