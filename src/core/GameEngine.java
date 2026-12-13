package core;

import com.sun.net.httpserver.Authenticator;
import core.events.GameOverEvent;
import core.events.GeneralEvent;
import core.helpers.NumbersHelpers;
import java.awt.Point;


public class GameEngine {

    public static final byte numberOfColumns = 8; 
    public static final byte numberOfRows = 8; 

    public enum EnMoveResult{

        Sucessfull_WithoutEating,
        Sucessfull_WithEating,
        IllegalMove_Blocked,
        IllegalMove_ForwardOnly,
        IllegalMove_DiagonalMoveOnly,
        IllegalMove_OneStepOnly,
        IllegalMove_EmptySource,
        IllegalMove_WrongPlayerTurn,
        IllegalMove_SamePlaces,
        InvalidPoint
        
    }
    
    private final Piece[][] _gameState = new Piece[numberOfRows][numberOfColumns];
    private Piece.EnPlayers _currentPlayer = Piece.EnPlayers.White; // initially White
    private final GeneralEvent _onGameStateChanged = new GeneralEvent();
    private final GameOverEvent _onGameOver = new GameOverEvent();

    /**
     * creates a new object of the game engine
     */
    public GameEngine() {
    
        // TODO initialization
    
    }

    private void initializeGameState(){
        
        // TODO
        
    }
    
    /**
     * gives a copy of the game state
     * @return a new copy of the current game state
     */
    public Piece[][] getGameState() {

        Piece[][] stateToReturn = new Piece[numberOfRows][numberOfColumns];
        
        for (int row = 0; row < numberOfRows; row++)
        {
            for (int column = 0; column < numberOfColumns; column++)
            {

                stateToReturn[row][column] = _gameState[row][column].copy();

            }
        }
        
        return stateToReturn;
    }

    /**
     * @return the current player
     */
    public Piece.EnPlayers getCurrentPlayer() {
        return _currentPlayer;
    }

    /**
     * sets the current player
     * @param _currentPlayer the new value for the current player
     */
    private void setCurrentPlayer(Piece.EnPlayers _currentPlayer) {
        this._currentPlayer = _currentPlayer;
    }
    
    /**
     * this returns the next player without changing the value of the _currentPlayer
     * @return the next player
     */
    public Piece.EnPlayers getNextPlayer(){
        
        return getCurrentPlayer() == Piece.EnPlayers.White ? Piece.EnPlayers.Black : Piece.EnPlayers.White;
        
    }
    
    /**
     * switches to the next player
     */
    private void nextPlayer(){
        
        setCurrentPlayer(getNextPlayer());
        
    }
    
    /**
     * ensures that the point is in the range of the board and not null
     * @param point point to check
     * @return true if the point is valid otherwise false
     */
    private boolean isValidPoint(Point point){
        
        return point != null && NumbersHelpers.isNumberInRange(point.x, 0, numberOfColumns - 1)
               && NumbersHelpers.isNumberInRange(point.y, 0, numberOfRows - 1); 
        
    }
    
    private Piece getPieceAt(Point cellPoint){
        
        if (!isValidPoint(cellPoint)) throw new IllegalArgumentException("invalid cellPoint");
        
        return _gameState[cellPoint.y][cellPoint.x];
        
    }
    
    private boolean isDiagonalMoveInRange(Point from, Point to){
        
        int x_diffrence = Math.abs(to.x - from.x);
        int y_diffrence = Math.abs(to.y - from.y);
        
        return x_diffrence == y_diffrence && NumbersHelpers.isNumberInRange(x_diffrence, 1, 2); 
        
    }
    
    private boolean isForwardMove(Point from, Point to, Piece.EnForwardMoveDirection forwardMoveDirection){
        
        if (forwardMoveDirection == Piece.EnForwardMoveDirection.Up)
            return to.y < from.y;
        else
            return to.y > from.y;
    }
    
    private Point getPlaceToEat(Point from, Point to){
        
        int x_AdditionValue = to.x < from.x ? -1 : 1;
        int y_AdditionValue = to.y < from.y ? -1 : 1;
        
        Point placeToEat = new Point();
        
        placeToEat.x = from.x + x_AdditionValue;
        placeToEat.y = from.y + y_AdditionValue;
        
        return placeToEat;
    }
    
    /**
     * checks whether you can perform a move from the a point to another
     * @param from the source cell coordinates
     * @param to the target cell coordinates
     * @return an enum value indicating the result
     */
    public EnMoveResult canMove(Point from, Point to){

        if (!isValidPoint(from) || !isValidPoint(to)) return EnMoveResult.InvalidPoint;
        if (getPieceAt(from) == null) return EnMoveResult.IllegalMove_EmptySource;
        if (getPieceAt(from).getPlayer() != getCurrentPlayer()) return EnMoveResult.IllegalMove_WrongPlayerTurn;
        
        if (from.equals(to)) return EnMoveResult.IllegalMove_SamePlaces;
        if (getPieceAt(to) != null) return EnMoveResult.IllegalMove_Blocked;
        if (!isDiagonalMoveInRange(from, to)) return EnMoveResult.IllegalMove_DiagonalMoveOnly;
        if (!isForwardMove(from, to, _currentPlayer.getForwardMoveDirection()) && !getPieceAt(from).isKing()) return EnMoveResult.IllegalMove_ForwardOnly;

        // this is going to be 1 or 2
        int stepSize = Math.abs(to.x - from.x);
        
        if (stepSize == 2)
        {
            Piece pieceToEat = getPieceAt(getPlaceToEat(from, to));
            
            if (pieceToEat == null) return EnMoveResult.IllegalMove_OneStepOnly;
            if (pieceToEat.getPlayer() != getCurrentPlayer().getOpponent()) return EnMoveResult.IllegalMove_Blocked;

            return EnMoveResult.Sucessfull_WithEating;
        }

        return EnMoveResult.Sucessfull_WithoutEating;
    }
    
    public EnMoveResult move(Point from, Point to){
        
        // TODO
        
    }
 
    public boolean haveLegalMoves(Piece.EnPlayers playerToCheck){
        
        // TODO
        
    }
    
}
