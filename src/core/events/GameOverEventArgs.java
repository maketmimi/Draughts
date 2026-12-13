package core.events;

import core.Piece;


public class GameOverEventArgs extends SimpleEventArgs{

    private final Piece.EnPlayers _winner;

    public GameOverEventArgs(Object source, Piece.EnPlayers _winner) {
        super(source);
        this._winner = _winner;
    }

    public Piece.EnPlayers getWinner() {
        return _winner;
    }
    
}
