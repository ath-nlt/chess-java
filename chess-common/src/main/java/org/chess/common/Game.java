package org.chess.common;

import org.chess.common.board.Board;

public class Game {

  public Board board;
  public boolean turn;

  public Game() {
    board = new Board();
    turn = true;
    // TODO: setup board
    // set turn to while
    // take moves change turn when valid
    // when one checkmated end game
  }

  public void nextTurn() {
    turn = !turn;
  }
}
