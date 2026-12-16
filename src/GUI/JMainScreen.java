package GUI;

import GUI.helpers.ComponentFactory;
import GUI.helpers.GUIResources;
import GUI.helpers.GridBagConstraintsBuilder;
import com.formdev.flatlaf.util.SwingUtils;
import core.GameEngine;
import core.Piece;
import core.events.GameOverEventArgs;
import core.events.SimpleEventArgs;
import core.helpers.NumbersHelpers;
import core.helpers.sounds.SoundPlayer;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.MouseInfo;
import java.awt.Point;
import java.awt.Toolkit;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.net.URI;
import java.util.ArrayList;
import java.util.Currency;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.border.LineBorder;

public class JMainScreen extends JFrame {

    // initialization area
    
    private void initializeFooter(){
        
        Dimension logoDimensions = new Dimension(20, 20);
        
        JLabel jLblMalekALtamimiLogoDisplay = new JLabel();
        jLblMalekALtamimiLogoDisplay.setPreferredSize(logoDimensions);
        jLblMalekALtamimiLogoDisplay.setHorizontalAlignment(JLabel.CENTER);
        jLblMalekALtamimiLogoDisplay.setIcon(new ImageIcon(GUIResources.malekAltamimiLogo.getScaledInstance(logoDimensions.width, logoDimensions.height, Image.SCALE_SMOOTH)));
        jLblMalekALtamimiLogoDisplay.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        jLblMalekALtamimiLogoDisplay.setToolTipText("Click to visit Altamimi.ly");
        jLblMalekALtamimiLogoDisplay.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                malekAltamimiPorfolioLinkClicked(e);

            }

        });

        
        JLabel jLblMalekAltamimiPortfolioLink = ComponentFactory.CreateSimpleJLable("Altamimi.ly", Color.BLACK, JLabel.CENTER, new Font("Comic Sans MS", Font.BOLD, 15));
        jLblMalekAltamimiPortfolioLink.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        jLblMalekAltamimiPortfolioLink.setToolTipText("Click to visit Altamimi.ly");
        jLblMalekAltamimiPortfolioLink.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                malekAltamimiPorfolioLinkClicked(e);

            }
            
            @Override
            public void mouseExited(MouseEvent e) {

                malekAltamimiPorfolioLinkMouseExited(e);

            }

            @Override
            public void mouseEntered(MouseEvent e) {
                
                malekAltamimiPorfolioLinkMouseEntered(e);
            
            }
            
        });
        
        _jPnlFooter.setLayout(new GridBagLayout());
        _jPnlFooter.setOpaque(false);
        _jPnlFooter.add(jLblMalekAltamimiPortfolioLink, GridBagConstraintsBuilder.CreateConstraint(0, 0, 0.0, 0.0, GridBagConstraints.CENTER, GridBagConstraints.NONE, new Insets(3, 3, 3, 3)));
        _jPnlFooter.add(jLblMalekALtamimiLogoDisplay, GridBagConstraintsBuilder.CreateConstraint(1, 0, 0.0, 0.0, GridBagConstraints.CENTER, GridBagConstraints.NONE, new Insets(3, 3, 3, 3)));
        
    }
    
    private void initialize_jPnlGameBoard(){
        
        _jPnlGameBoard.setLayout(new GridLayout(GameEngine.numberOfRows, GameEngine.numberOfColumns, 0, 0));
        _jPnlGameBoard.setPreferredSize(new Dimension(656, 656));
        _jPnlGameBoard.setBorder(new LineBorder(new Color(64, 35, 6), 4));
        _jPnlGameBoard.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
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
        _jPnlGameBoard.addMouseMotionListener(new MouseMotionAdapter() {
            
            @Override
            public void mouseDragged(MouseEvent e) {

                mouseDraggedOnTheGameBoard(e);
                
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
    
    private void initializeSoundPlayers(){
        
        try{
            
            _pieceMoveSoundPlayer = new SoundPlayer(GUIResources.pieceMoveSoundPath);
            _errorSoundPlayer = new SoundPlayer(GUIResources.errorSoundPath);
            _gameOverSoundPlayer = new SoundPlayer(GUIResources.gameOverSoundPath);
            
        }
        catch (Exception any){
            
            JOptionPane.showMessageDialog(null, "There was an error loading the sound files, the app will continue running without the sound file.", "Draughts", JOptionPane.ERROR_MESSAGE);
            
        }
        
    }
    
    private void initializeComponents(){
        
        // this JFrame
        this.setGlassPane(new JPanel(){
        
            @Override
            protected void paintComponent(Graphics g) {

                super.paintComponent(g);

                paintAnimation(this, g);
                
            }

            @Override
            public boolean contains(int x, int y) {

                return false;
                
            }
        
        });
        this.getGlassPane().setVisible(true);
        ((JPanel)this.getGlassPane()).setOpaque(false);
        this.setTitle("Draughts");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setIconImage(GUIResources.appIcon);
        this.setMinimumSize(new Dimension(750, 750));
        this.setLocationRelativeTo(null);
        this.getContentPane().setLayout(new GridBagLayout());
        this.getContentPane().setBackground(Color.lightGray);

        // _jPnlGameBoard
        initialize_jPnlGameBoard();
        this.getContentPane().add(_jPnlGameBoard, GridBagConstraintsBuilder.CreateConstraint(0, 0, 1.0, 1.0, GridBagConstraints.CENTER, GridBagConstraints.NONE, new Insets(5, 5, 5, 5)));
        
        // _jPnlFooter
        initializeFooter();
        this.add(_jPnlFooter, GridBagConstraintsBuilder.CreateConstraint(0, 1, 1.0, 0.0, GridBagConstraints.CENTER, GridBagConstraints.BOTH, new Insets(3, 10, 3, 10)));
        
        // _gameEngine
        _gameEngine.addOnGameStateChangedListener(this::gameStateChanged);
        _gameEngine.addOnGameOverListener(this::gameOver);
        
    }
    
    // constructors & methods
    
    public JMainScreen(){
    
        initializeComponents();
        refreshGameBoard();
        initializeSoundPlayers();
        
    }
    
    private void gameStateChanged(SimpleEventArgs e){
        
        refreshGameBoard();
        
    }

    private void playGameOverSoundEffect(){
        
        playSoundEffect(_gameOverSoundPlayer);
        
    }
    
    private void gameOver(GameOverEventArgs e){
        
        String gameOverMessage = "Game Over: the winner is: " + e.getWinner().toString();

        playGameOverSoundEffect();
        
        JOptionPane.showMessageDialog(this, gameOverMessage, "Game Over", JOptionPane.INFORMATION_MESSAGE);
        
        _gameEngine.reset();
        
    }
    
    private void refreshGameBoard(){
        
        for (var cell : _boardCells)
        {
            cell.setPiece(_gameEngine.getPieceCopyAt(cell.getCellCoordinates()));
        }
        
        playPieceMoveSoundEffect();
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
            _currentAnimationImage = getAnimationImage(_sourceCell.getPiece());
            
        }
        
    }
    
    private void mouseRelesedOnGameBoard(MouseEvent e){

        if (_sourceCell == null) return;

        _currentAnimationImage = null;
        this.getGlassPane().repaint();
        
        Object source = _jPnlGameBoard.getComponentAt(e.getPoint());
        
        if (source instanceof JCell)
        {
            JCell targetCell = (JCell) source;
            
            showMoveResult(_gameEngine.move(_sourceCell.getCellCoordinates(), targetCell.getCellCoordinates()));
        }

        _sourceCell = null;
    }
    
    private void playPieceMoveSoundEffect(){
        
        playSoundEffect(_pieceMoveSoundPlayer);
        
    }
    
    private void playErrorSoundEffect(){
        
        playSoundEffect(_errorSoundPlayer);
        
    }
    
    private void playSoundEffect(SoundPlayer player){
        
        if (player != null)
        {
            if (player.isPlaying())
                player.Stop();
            
            player.rewindToStart();
            player.Play();
        }
        
    }
    
    private void showMoveResult(GameEngine.EnMoveResult result){
        
        if (!result.isSuccess())
            playErrorSoundEffect();
            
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
    
    private void malekAltamimiPorfolioLinkClicked(MouseEvent e){
        
        if (SwingUtilities.isLeftMouseButton(e))
        {
            try{

                Desktop.getDesktop().browse(new URI(GUIResources.malekAltamimiPortfolioLink));

            }
            catch (Exception any)
            {
                // do nothing
            }
        }
            
    }
    
    private void malekAltamimiPorfolioLinkMouseEntered(MouseEvent e){
        
        JLabel linkLable = (JLabel) e.getSource();
        
        linkLable.setForeground(new Color(50, 50, 50));
        
    }
    
    private void malekAltamimiPorfolioLinkMouseExited(MouseEvent e){
        
        JLabel linkLable = (JLabel) e.getSource();
        
        linkLable.setForeground(Color.BLACK);
        
    }

    private static Image getAnimationImage(Piece pieceToAnimate){
        
        if (pieceToAnimate == null) return null;
        
        if (pieceToAnimate.getPlayer() == Piece.EnPlayers.Black)
            return pieceToAnimate.isKing() ? GUIResources.blackKingAnimationImage : GUIResources.blackManAnimationImage;
        else
            return pieceToAnimate.isKing() ? GUIResources.whiteKingAnimationImage : GUIResources.whiteManAnimationImage;
        
    }
    
    public void paintAnimation(Component canvas, Graphics canvasGraphics) {
        
        if (_currentAnimationImage != null){

            Point mousePointerPosition = MouseInfo.getPointerInfo().getLocation();
            SwingUtilities.convertPointFromScreen(mousePointerPosition, canvas);
            canvasGraphics.drawImage(_currentAnimationImage, mousePointerPosition.x - 25, mousePointerPosition.y - 25, canvas);
            
        }

    }
    
    private void mouseDraggedOnTheGameBoard(MouseEvent e){
        
        if (_currentAnimationImage != null)
            this.getGlassPane().repaint();
            
    }
    
    // this frame's fields
    
    private final JPanel _jPnlGameBoard = new JPanel();
    private final ArrayList<JCell> _boardCells = new ArrayList<>();
    private final GameEngine _gameEngine = new GameEngine();
    private SoundPlayer _pieceMoveSoundPlayer = null;
    private SoundPlayer _errorSoundPlayer = null;
    private SoundPlayer _gameOverSoundPlayer = null;
    private final JPanel _jPnlFooter = new JPanel();
    private Image _currentAnimationImage = null;
}
