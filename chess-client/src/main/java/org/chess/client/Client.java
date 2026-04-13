package org.chess.client;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import javafx.scene.layout.StackPane;

public class Client extends Application {

    @Override
    public void start(Stage stage) {
        Label label = new Label("Chess Client");
        StackPane root = new StackPane(label);
        Scene scene = new Scene(root, 600, 400);

        stage.setFullScreen(true);
        stage.setTitle("Chess Client");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
