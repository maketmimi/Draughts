package GUI;

import GUI.helpers.GUIResources;
import GUI.helpers.GridBagConstraintsBuilder;
import com.formdev.flatlaf.util.SwingUtils;
import core.GameEngine;
import core.events.GameOverEventArgs;
import core.events.SimpleEventArgs;
import core.helpers.NumbersHelpers;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.border.LineBorder;

public class JMainScreen extends JFrame {

    // initialization area
    
    private void initialize_jPnlGameBoard(){
        
        _jPnlGameBoard.setLayout(new GridLayout(GameEngine.numberOfRows, GameEngine.numberOfColumns, 0, 0));
        _jPnlGameBoard.setPreferredSize(new Dimension(656, 656));
        _jPnlGameBoard.setBorder(new LineBorder(new Color(64, 35, 6), 4));
        _jPnlGameBoard.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseReleased(MouseEvent e) {
                
                if (!SwingUtilities.isLeftMouseButton(e)) return;

                mouseRelesedOnGameBoard(e);

            }

            @Override
            public void mousePressed(MouseEvent e) {

                if (!SwingUtilities.isLeftMouseButton(e)) return;
                
                mousePressedOnGameBoard(e);

            }
        
        });
        
        for (int y = 0; y < GameEngine.numberOfRows; y++)
        {
            for (int x = 0; x < GameEngine.numberOfColumns; x++)
            {
                Point cellCoordinates = new Point(x, y);
                JCell cellToAdd = new JCell(cellCoordinates,getCellColor(cellCoordinates));
                
                _boardCells.add(cellToAdd);
                _jPnlGameBoard.add(cellToAdd);
            }
        }
        
    }
    
    private void initializeComponents(){
        
        // this JFrame
        this.setTitle("Draughts");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setIconImage(GUIResources.appIcon);
        this.setMinimumSize(new Dimension(750, 750));
        this.setLocationRelativeTo(null);
        this.getContentPane().setLayout(new GridBagLayout());
        this.getContentPane().setBackground(Color.lightGray);

        // _jPnlGameBoard
        initialize_jPnlGameBoard();
        this.getContentPane().add(_jPnlGameBoard, GridBagConstraintsBuilder.CreateConstraint(0, 0));
        
        // _gameEngine
        _gameEngine.addOnGameStateChangedListener(this::gameStateChanged);
        _gameEngine.addOnGameOverListener(this::gameOver);
        
    }
    
    // constructors & methods
    
    public JMainScreen(){
    
        initializeComponents();
        refreshGameBoard();
        
    }
    
    private void gameStateChanged(SimpleEventArgs e){
        
        refreshGameBoard();
        
    }
    
    private void gameOver(GameOverEventArgs e){
        
        String gameOverMessage = "Game Over: the winner is: " + e.getWinner().toString();
        
        JOptionPane.showMessageDialog(this, gameOverMessage, "Game Over", JOptionPane.INFORMATION_MESSAGE);
        
        _gameEngine.reset();
        
    }
    
    private void refreshGameBoard(){
        
        for (var cell : _boardCells)
        {
            cell.setPiece(_gameEngine.getPieceCopyAt(cell.getCellCoordinates()));
        }
        
    }
    
    private static Color getCellColor(Point cellCoordinates){
        
        if ((NumbersHelpers.isEven(cellCoordinates.x) && NumbersHelpers.isEven(cellCoordinates.y)) || (NumbersHelpers.isOdd(cellCoordinates.x) && NumbersHelpers.isOdd(cellCoordinates.y)))
        {
            // white
            return Color.WHITE;
        }
        else
        {
            // brown
            return new Color(66, 35, 4);
        }
        
    }
    
    private JCell _sourceCell = null;
    private void mousePressedOnGameBoard(MouseEvent e){
        
        Object source = _jPnlGameBoard.getComponentAt(e.getPoint());
        
        if (source instanceof JCell){
            
            _sourceCell = (JCell) source;
            
        }
        
    }
    
    private void mouseRelesedOnGameBoard(MouseEvent e){

        if (_sourceCell == null) return;

        Object source = _jPnlGameBoard.getComponentAt(e.getPoint());
        
        if (source instanceof JCell)
        {
            JCell targetCell = (JCell) source;
            
            showMoveResult(_gameEngine.move(_sourceCell.getCellCoordinates(), targetCell.getCellCoordinates()));
        }

        _sourceCell = null;
    }
    
    private void showMoveResult(GameEngine.EnMoveResult result){
        
        switch (result) {
            case IllegalMove_Blocked:
                JOptionPane.showMessageDialog(this, "Cannot move there!", "Illegal Move!", JOptionPane.ERROR_MESSAGE);
                break;
            case IllegalMove_DiagonalMoveOnly:
                JOptionPane.showMessageDialog(this, "Only diagonal moves are allowed", "Illegal Move!", JOptionPane.ERROR_MESSAGE);
                break;
            case IllegalMove_ForwardOnly:
                JOptionPane.showMessageDialog(this, "Man pieces can only move forward!", "Illegal Move!", JOptionPane.ERROR_MESSAGE);
                break;
            case IllegalMove_OneStepOnly:
                JOptionPane.showMessageDialog(this, "You can only move one step at a time!", "Illegal Move!", JOptionPane.ERROR_MESSAGE);
                break;
            case IllegalMove_WrongPlayerTurn:
                JOptionPane.showMessageDialog(this, "Wrong player turn! it is the " + _gameEngine.getCurrentPlayer() + "'s turn", "Illegal Move!", JOptionPane.ERROR_MESSAGE);
                break;
        }
        
    }
    
    // this frame's fields
    
    private final JPanel _jPnlGameBoard = new JPanel();
    private final ArrayList<JCell> _boardCells = new ArrayList<>();
    private GameEngine _gameEngine = new GameEngine();
    
}
