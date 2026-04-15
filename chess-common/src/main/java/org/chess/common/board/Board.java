package org.chess.common.board;

import org.chess.common.board.Square;

import org.chess.common.chesspieces.ChessPiece;

public class Board {
  private final int ROW = 8, COL = 8;
  private ChessPiece[][] state;

  public Board() {
    
  }

  public ChessPiece pieceOnSquare(Square pos) {
    return state[pos.row][pos.col];
  }
}
