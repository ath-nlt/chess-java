package org.chess.client.controller;

import org.chess.client.view.*;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;


public class HomePageController implements ViewManager{

  private ViewController controller;

  @Override
  public void setViewManager(ViewController controller) {
    this.controller = controller;
  }

  @FXML
  private void handlePlayButtonClick(ActionEvent event) {
    System.out.println("play button clicked");
    controller.show("gamepage");
  }
}
