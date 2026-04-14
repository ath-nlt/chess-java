package org.chess.client.view;

import java.io.IOException;
import java.net.URL;
import java.util.HashMap;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class ViewController {
  private final Stage stage;
  private final Scene scene;

  private final HashMap<String, Parent> viewCache = new HashMap<>();

  public ViewController(Stage stage) {
    this.scene = new Scene(new StackPane()) ;
    this.stage = stage;
    this.stage.setScene(this.scene);
  }

  public void show(String view) {
    try {
      Parent root = getView(view);
      scene.setRoot(root);
    }catch(Exception e) {
      e.printStackTrace();
    }
    stage.show();
  }

  public Stage getStage() {
    return stage;
  }

  public Scene getScene() {
    return scene;
  }

  private Parent getView(String view) throws IOException{
    if(viewCache.containsKey(view)) {
      return viewCache.get(view);
    }
    String viewPath = "/fxml/" + view + ".fxml" ;
    URL resource = getClass().getResource(viewPath);
    if(resource == null) {
      throw new IOException("FXML file not found: " + viewPath) ;
    }
    FXMLLoader loader = new FXMLLoader(resource);
    Parent root = loader.load();
    Object controller = loader.getController();
    if(controller instanceof ViewManager) {
      ((ViewManager) controller).setViewManager(this);
    } 
    viewCache.put(view, root);
    return root;
  }

}
