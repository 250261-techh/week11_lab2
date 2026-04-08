package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Ellipse;
import javafx.stage.Stage;

class EllipsePane extends Pane {
    @Override
    protected void setWidth(double w){
        this.paintEllipses();
        super.setWidth(w);
    }

    @Override
    protected void setHeight(double h){
        this.paintEllipses();
        super.setHeight(h);
    }

    private void paintEllipses() {
        this.getChildren().clear();
        for(int i=0;i<16;i++){
            Ellipse ellipse = new Ellipse(this.getWidth()/2, this.getHeight()/2, this.getWidth()/2-50, this.getHeight()/2-50);
            ellipse.setStroke(Color.color(Math.random(),Math.random(),Math.random()));
            ellipse.setRotate(i*180.0/16);
            ellipse.setFill(Color.WHITE);
            this.getChildren().add(ellipse);
        }

    }
}

public class RotatingEllipses extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        EllipsePane ellipsePane = new EllipsePane();
        ellipsePane.setHeight(500);
        StackPane root = new StackPane(ellipsePane);
        stage.setTitle("Rotating Ellipses");
        stage.setScene(new Scene(root, 500, 500));
        stage.show();
    }
}
