package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.stage.Stage;



public class ColorMixer extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        double R=0.2,G=0.4,B=0.1;
        Rectangle rect = new Rectangle(200,200);
        rect.setFill(new Color(R,G,B,1));
        Label color1 = new Label("R:0.2");
        Label color2 = new Label("G:0.4");
        Label color3 = new Label("B:0.1");
        Text hex = new Text("#33661A");

        VBox vbox = new VBox(rect,color1,color2,color3,hex);
        vbox.setSpacing(8);
        vbox.setPadding(new Insets(20));
        vbox.setAlignment(Pos.CENTER);
        StackPane root = new StackPane(vbox);
        stage.setTitle("Student Card");
        stage.setScene(new Scene(root, 300, 400));
        stage.show();


    }
}
