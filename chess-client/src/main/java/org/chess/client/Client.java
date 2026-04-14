package org.chess.client;

import org.chess.client.view.ViewController;
import javafx.application.Application;
import javafx.stage.Stage;

public class Client extends Application {

    @Override
    public void start(Stage stage) {
        stage.setFullScreen(true);
        stage.setTitle("Chess Client");
        stage.centerOnScreen();
        ViewController controller = new ViewController(stage);
        controller.show("homepage");
    }

    public static void main(String[] args) {
        launch(args);
    }
}
