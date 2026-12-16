package GUI;

import GUI.helpers.GUIResources;
import core.Piece;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Point;
import javax.swing.ImageIcon;
import javax.swing.JLabel;


public class JCell extends JLabel {

    private final Point _cellCoordinates;
    private Piece _piece = null;

    public Point getCellCoordinates() {
        
        return _cellCoordinates.getLocation();
    
    }

    /**
     * note that the image is going to be scaled to the size of the cell
     * @param imageToSet the image which is going to be displayed on this cell, or null to clear it
     */
    private void setImage(ImageIcon imageToSet){
        
        if (imageToSet == null)
        {
            this.setIcon(null);
            return;
        }
        
        this.setIcon(imageToSet);
    }

    public Piece getPiece() {
        return _piece;
    }

    public void setPiece(Piece _piece) {
        this._piece = _piece;
        
        setImage(getPieceImage(_piece));
        
    }
    
    public void setCellColor(Color colorToSet){
        
        this.setBackground(colorToSet);
        
    }
    
    public JCell(Point cellCoordinates) {

        this._cellCoordinates = cellCoordinates;
        this.setHorizontalAlignment(JLabel.CENTER);
        this.setOpaque(true);
        //this.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        
    }
    
    public JCell(Point cellCoordinates, Color cellColor){
        
        this(cellCoordinates);
        
        setCellColor(cellColor);
        
    }

    private static ImageIcon getPieceImage(Piece piece){
        
        if (piece == null) return null;
        
        if (piece.getPlayer() == Piece.EnPlayers.Black)
            return piece.isKing() ? GUIResources.blackKing_Scaled : GUIResources.blackMan_Scaled;
        else
            return piece.isKing() ? GUIResources.whiteKing_Scaled : GUIResources.whiteMan_Scaled;
        
    }
    
}
