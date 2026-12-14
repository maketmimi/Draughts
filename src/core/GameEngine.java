package core;

import core.events.GameOverEvent;
import core.events.GameOverEventArgs;
import core.events.GeneralEvent;
import core.events.IGameOverListener;
import core.events.IGeneralListener;
import core.events.SimpleEventArgs;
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
        InvalidPoint,
        Invalid_GameOver;
        
        public boolean isSuccess(){
            
            return this == Sucessfull_WithEating || this == Sucessfull_WithoutEating;
            
        }
        
    }
    
    private Piece[][] _gameState = new Piece[numberOfRows][numberOfColumns];
    private Piece.EnPlayers _currentPlayer = Piece.EnPlayers.White; // initially White
    private final GeneralEvent _onGameStateChanged = new GeneralEvent();
    private final GameOverEvent _onGameOver = new GameOverEvent();
    private boolean _isGameOver = false;

    public void addOnGameOverListener(IGameOverListener listenerToAdd) {
        _onGameOver.addListener(listenerToAdd);
    }

    public void addOnGameStateChangedListener(IGeneralListener listenerToAdd) {
        _onGameStateChanged.addListener(listenerToAdd);
    }
    
    /**
     * creates a new object of the game engine
     */
    public GameEngine() {

        initializeGameState();
    
    }

    private void initializeGameState(){

        // black pieces
        for (int row = 0; row <= 2; row++)
        {
            for (int column = NumbersHelpers.isOdd(row) ? 0 : 1; column < numberOfColumns; column += 2)
            {
                _gameState[row][column] = new Piece(Piece.EnPlayers.Black);
            }
        }
        
        // white pieces
        for (int row = 5; row < numberOfRows ; row++)
        {
            for (int column = NumbersHelpers.isOdd(row) ? 0 : 1; column < numberOfColumns; column += 2)
            {
                _gameState[row][column] = new Piece(Piece.EnPlayers.White);
            }
        }
        
    }
    
    private void makeGameOver(Piece.EnPlayers winner){
        
        _isGameOver = true;
        _onGameOver.fire(new GameOverEventArgs(this, winner));
        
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
    
    private void setPieceAt(Piece newPiece, Point cellPoint){
        
        _gameState[cellPoint.y][cellPoint.x] = newPiece;
        
    }
    
    private boolean isDiagonalMove(Point from, Point to){
        
        int x_diffrence = Math.abs(to.x - from.x);
        int y_diffrence = Math.abs(to.y - from.y);
        
        return x_diffrence == y_diffrence; 
        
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
    
    private EnMoveResult canMove(Point from, Point to, Piece.EnPlayers playerTurn){
        
        if (playerTurn == null) throw new IllegalArgumentException("playerTurn cannot be null");
        
        if (!isValidPoint(from) || !isValidPoint(to)) return EnMoveResult.InvalidPoint;
        if (getPieceAt(from) == null) return EnMoveResult.IllegalMove_EmptySource;
        if (getPieceAt(from).getPlayer() != playerTurn) return EnMoveResult.IllegalMove_WrongPlayerTurn;
        
        if (from.equals(to)) return EnMoveResult.IllegalMove_SamePlaces;
        if (getPieceAt(to) != null) return EnMoveResult.IllegalMove_Blocked;
        if (!isDiagonalMove(from, to)) return EnMoveResult.IllegalMove_DiagonalMoveOnly;
        if (!isForwardMove(from, to, playerTurn.getForwardMoveDirection()) && !getPieceAt(from).isKing()) return EnMoveResult.IllegalMove_ForwardOnly;

        int stepSize = Math.abs(to.x - from.x);
        
        if (!NumbersHelpers.isNumberInRange(stepSize, 1, 2)) return EnMoveResult.IllegalMove_OneStepOnly;
        
        if (stepSize == 2)
        {
            Piece pieceToEat = getPieceAt(getPlaceToEat(from, to));
            
            if (pieceToEat == null) return EnMoveResult.IllegalMove_OneStepOnly;
            if (pieceToEat.getPlayer() != playerTurn.getOpponent()) return EnMoveResult.IllegalMove_Blocked;

            return EnMoveResult.Sucessfull_WithEating;
        }

        return EnMoveResult.Sucessfull_WithoutEating;
    }
    
    /**
     * checks whether you can perform a move from the a point to another
     * @param from the source cell coordinates
     * @param to the target cell coordinates
     * @return an enum value indicating the result
     */
    public EnMoveResult canMove(Point from, Point to){

        if (_isGameOver) return EnMoveResult.Invalid_GameOver;
        
        return canMove(from, to, getCurrentPlayer());
        
    }
    
    /**
     * moves a piece from a point to another
     * @param from the point containing the piece to move
     * @param to the point to move the piece to
     * @return an enum value indicating the move result
     */
    public EnMoveResult move(Point from, Point to){

        EnMoveResult canMoveResult = canMove(from, to);
        
        if (!canMoveResult.isSuccess()) return canMoveResult;
        
        setPieceAt(getPieceAt(from), to);
        setPieceAt(null, from);

        if (canMoveResult == EnMoveResult.Sucessfull_WithEating)
            setPieceAt(null, getPlaceToEat(from, to));
        
        Piece movedPiece = getPieceAt(to);
        if (!movedPiece.isKing() && movedPiece.getPlayer().getForwardMoveDirection().getKingRowIndex() == to.y)
            movedPiece.makeKing();
        
        _onGameStateChanged.fire(new SimpleEventArgs(this));
        
        if (!haveLegalMoves(getNextPlayer()))
            makeGameOver(getCurrentPlayer());
        else
            nextPlayer();
        
        return canMoveResult;
    }
 
    private boolean haveLegalMoves(Point cellPoint){
        
        Point from = cellPoint;
        Point to;
        
        Piece pieceToMove = getPieceAt(from);
        
        if (pieceToMove == null) return false;
        
        Piece.EnPlayers playerTurn = pieceToMove.getPlayer();
        
        int[] incremntValuesForOneStep = {+1, -1};
        
        for (int x = 0; x < incremntValuesForOneStep.length; x++)
        {
            for (int y = 0; y < incremntValuesForOneStep.length; y++)
            {
                to = new Point(from.x + incremntValuesForOneStep[x], from.y + incremntValuesForOneStep[y]);
                
                if (canMove(from, to, playerTurn).isSuccess())
                    return true;
            }
        }
        
        int[] incremntValuesForTowSteps = {+2, -2};
        
        for (int x = 0; x < incremntValuesForTowSteps.length; x++)
        {
            for (int y = 0; y < incremntValuesForTowSteps.length; y++)
            {
                to = new Point(from.x + incremntValuesForTowSteps[x], from.y + incremntValuesForTowSteps[y]);
                
                if (canMove(from, to, playerTurn).isSuccess())
                    return true;
            }
        }
        
        return false;
    }
    
    /**
     * Checks whether a player has more legal moves to make
     * @param playerToCheck the player to check
     * @return true if the playerToCheck has more legal moves
     */
    public boolean haveLegalMoves(Piece.EnPlayers playerToCheck){

        Point cellPoint;
        
        for (int y = 0; y < numberOfRows; y++)
        {
            for (int x = 0; x < numberOfColumns; x++)
            {
                cellPoint = new Point(x, y);
                
                if (getPieceAt(cellPoint) == null || getPieceAt(cellPoint).getPlayer() != playerToCheck) continue;
             
                if (haveLegalMoves(cellPoint)) return true;
            }
        }
        
        return false;
    }
 
    public Piece getPieceCopyAt(Point cellCoordinates){
        
        if (!isValidPoint(cellCoordinates)) return null;
        
        Piece pieceToCopy = _gameState[cellCoordinates.y][cellCoordinates.x];
        
        return pieceToCopy == null ? null : pieceToCopy.copy();
        
    }
    
    private void resetGameState(){

        _gameState = new Piece[numberOfRows][numberOfColumns]; // set all null
        
        initializeGameState();
        
    }
    
    public void reset(){
        
        resetGameState();
        _currentPlayer = Piece.EnPlayers.White;
        _isGameOver = false;
        
        _onGameStateChanged.fire(new SimpleEventArgs(this));
    }
    
}
