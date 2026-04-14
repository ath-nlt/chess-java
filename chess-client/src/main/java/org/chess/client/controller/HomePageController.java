package org.chess.client.controller;

import org.chess.client.view.*;


public class HomePageController implements ViewManager{

  private ViewController controller;

  @Override
  public void setViewManager(ViewController controller) {
    this.controller = controller;
  }

}
