package core;

import java.awt.Color;


public class Piece{

    public enum EnForwardMoveDirection{
        
        Up(0),
        Down(7);

        private final int kingRowIndex;

        private EnForwardMoveDirection(int kingRowIndex) {
            this.kingRowIndex = kingRowIndex;
        }

        public int getKingRowIndex() {
            return kingRowIndex;
        }
        
    }
    
    public enum EnPlayers{
        
        Black(Color.BLACK, EnForwardMoveDirection.Down),
        White(Color.WHITE, EnForwardMoveDirection.Up);

        private final Color _color;
        private final EnForwardMoveDirection forwardMoveDirection;

        private EnPlayers(Color _color, EnForwardMoveDirection forwardMoveDirection) {
            this._color = _color;
            this.forwardMoveDirection = forwardMoveDirection;
        }

        public EnForwardMoveDirection getForwardMoveDirection() {
            return forwardMoveDirection;
        }
        
        public Color getColor() {
            return _color;
        }
        
        public EnPlayers getOpponent(){
            
            return this == Black ? White : Black;
            
        }
        
    }
    
    private final EnPlayers _player;
    private boolean _isKing = false;

    public Piece(EnPlayers player) {

        if (player == null) throw new IllegalArgumentException("_player must not be null");

        this._player = player;
        
    }
    
    public Piece(EnPlayers player, boolean isKing) {

        this(player);

        this._isKing = isKing;
        
    }

    public EnPlayers getPlayer() {
        return _player;
    }

    public boolean isKing() {
        return _isKing;
    }

    public void makeKing(){
        
        _isKing = true;
        
    }

    public Piece copy(){
        
        return new Piece(this._player, isKing());
        
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Piece other = (Piece) obj;
        if (this._isKing != other._isKing) {
            return false;
        }
        return this._player == other._player;
    }
    
}
