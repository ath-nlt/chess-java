package org.chess.client.controller;

import org.chess.client.view.ViewController;
import org.chess.client.view.ViewManager;

// import javafx.fxml.FXML;
// import javafx.scene.canvas.Canvas;
// import javafx.scene.canvas.GraphicsContext;
// import javafx.scene.paint.Color;

public class GamePageController implements ViewManager{

  private ViewController controller;

  @Override
  public void setViewManager(ViewController controller) {
    this.controller = controller;
  }
}
