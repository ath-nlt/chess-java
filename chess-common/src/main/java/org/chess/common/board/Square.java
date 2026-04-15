package org.chess.common.board;

public class Square {

  public int row, col;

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

