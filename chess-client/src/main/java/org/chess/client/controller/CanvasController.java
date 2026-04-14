package org.chess.client.controller;

// import org.chess.common.Game;
import java.util.HashSet;
import java.util.Set;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.scene.shape.StrokeLineCap;

public class CanvasController {

  // Game game;
  Square squarePress;
  double sh, sw;
  GraphicsContext gc;
  Set<Square> markedSet;
  Set<Arrow> arrowSet;

  @FXML
  private Canvas canvas;

  @FXML
  private void initialize() {
    markedSet = new HashSet<>();
    arrowSet = new HashSet<>();
    gc = canvas.getGraphicsContext2D();
    // game = new Game();
    drawBoard();
    drawPieces();
    canvas.setOnMousePressed(this::handlePress);
    canvas.setOnMouseReleased(this::handleRelease);
  }

  private void handlePress(MouseEvent event) {
      double x = event.getX();
      double y = event.getY();
      if(event.getButton() == MouseButton.SECONDARY) {
        squarePress = new Square((int)(y/sh), (int)(x/sw));
      }
      else if(event.getButton() == MouseButton.PRIMARY) {
        markedSet.clear();
        arrowSet.clear();
        redraw();
      }
  }

  private void handleRelease(MouseEvent event) {
      double x = event.getX();
      double y = event.getY();
      if(event.getButton() == MouseButton.SECONDARY) {
        Square squareRelease = new Square((int)(y/sh), (int)(x/sw));
        if(squareRelease.equals(squarePress)) {
          markSquare(squarePress);
        }
        else {
          markArrow(new Arrow(squarePress, squareRelease));
        }
      }else if(event.getButton() == MouseButton.PRIMARY) {
        
      }
  }

  private void markSquare(Square s) {
    if(markedSet.contains(s)){
      markedSet.remove(s);
    }else {
      markedSet.add(s);
    }
    redraw();
  }

  private void markArrow(Arrow a) {
    if(arrowSet.contains(a)) {
      arrowSet.remove(a);
    } else {
      arrowSet.add(a);
    }
    redraw();
  }

  private void drawMarking() {
    for(Square s : markedSet) {
      gc.setFill(new Color(0.78, 0.2, 0.0, 0.3));
      gc.fillRect(s.col*sw, s.row*sh, sw, sh);
    }
  }

  private void drawArrows() {
    for(Arrow a : arrowSet) {
      gc.setStroke(new Color(0.78, 0.2, 0.0, 0.3));
      gc.setLineWidth(sw/4);
      gc.setLineCap(StrokeLineCap.BUTT);
      // gc.strokeLine(a.fromCol*sw + sw/2, a.fromRow*sh + sh/2, a.toCol*sw + sw/2, a.toRow*sh + sh/2);
      double startx, starty, endx, endy;
      startx = a.fromCol*sw + sw/2;
      starty = a.fromRow*sh + sh/2;
      endx = a.toCol*sw + sw/2;
      endy = a.toRow*sh + sh/2;
      Vector ogV = new Vector(endx - startx, endy - starty);
      Vector ogU = ogV.unit();
      ogU.multiply(3.0*sw/4);
      ogV.substract(ogU);
      ogU.multiply(0.5);
      startx += ogU.x;
      starty += ogU.y;
      endx = startx + ogV.x ;
      endy = starty + ogV.y ;
      gc.strokeLine(startx, starty, endx, endy);

      //draw arrowhead
      double cx = a.toCol*sw + sw/2;
      double cy = a.toRow*sh + sh/2;
      double xs[] = {cx, 0, 0};
      double ys[] = {cy, 0, 0};

      ogU.multiply(-1.0);
      double bmx = cx + ogU.x;
      double bmy = cy + ogU.y;
      ogU = ogU.unit() ;
      ogU.multiply(sw/4);
      Vector tri1 = new Vector(-ogU.y, ogU.x);
      Vector tri2 = new Vector(ogU.y, -ogU.x);
      xs[1] = bmx + tri1.x ;
      ys[1] = bmy + tri1.y ;
      xs[2] = bmx + tri2.x ;
      ys[2] = bmy + tri2.y ;

      gc.setFill(new Color(0.78, 0.2, 0.0, 0.3));
      gc.fillPolygon(xs, ys, 3);

    }
  }

  private void redraw() {
    drawBoard();
    drawMarking();
    drawArrows();
  }

  private void drawBoard() {
    double ch = canvas.heightProperty().get();
    double cw = canvas.widthProperty().get();
    sh = ch/8;
    sw = cw/8;
    Color light = new Color(0.933, 0.933, 0.824, 1);
    Color dark = new Color(0.463, 0.588, 0.337, 1);
    for(int i = 0; i < 8 ; i++){
      for(int j = 0 ; j < 8 ; j++) {
        if(((i+j)&1) == 1) {
          gc.setFill(dark);
          gc.fillRect(i*sh, j*sw, sh, sw);
        } else {
          gc.setFill(light);
          gc.fillRect(i*sh, j*sw, sh, sw);
        }
      }
    }
  }


  private void drawPieces() {
  }

}

class Square {

  int row, col;

  public Square(int row, int col) {
    this.row = row;
    this.col = col;
  }

  @Override
  public boolean equals(Object o) {
    if(this == o) return true;
    if(!(o instanceof Square)) return false;
    Square s = (Square) o;
    return s.col == col && s.row == row;
  }

  @Override
  public int hashCode() {
    return 31*row*col;
  }
}

class Arrow {
  int fromRow, fromCol;
  int toRow, toCol;

  public Arrow(int fromRow, int fromCol, int toRow, int toCol) {
    this.fromRow = fromRow;
    this.fromCol = fromCol;
    this.toRow = toRow;
    this.toCol = toCol;
  }

  public Arrow(Square start, Square end) {
    this.fromRow = start.row;
    this.fromCol = start.col;
    this.toRow = end.row;
    this.toCol = end.col;
  }

  @Override
  public boolean equals(Object o) {
    if(this == o) return true;
    if(!(o instanceof Arrow)) return false;
    Arrow s = (Arrow) o;
    return s.fromCol == fromCol && s.fromRow == fromRow && s.toCol == toCol && s.toRow == toRow;
  }

  @Override
  public int hashCode() {
    int h = 17;
    h = 31 * h + fromRow;
    h = 31 * h + fromCol;
    h = 31 * h + toRow;
    h = 31 * h + toCol;
    return h;
  }
}

class Vector {
  double x;
  double y;

  public Vector(double x, double y) {
    this.x = x;
    this.y = y;
  }

  public double magnitude() {
    return Math.sqrt(x*x + y*y);
  }

  public Vector unit() {
    double mag = magnitude();
    return new Vector(x/mag, y/mag);
  }

  public void substract(Vector v) {
    this.x -= v.x;
    this.y -= v.y;
  }

  public void multiply(double k) {
    this.x *= k;
    this.y *= k;
  }
}
