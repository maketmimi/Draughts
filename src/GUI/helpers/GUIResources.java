package GUI.helpers;

import java.awt.Image;
import java.awt.Toolkit;
import javax.swing.ImageIcon;


public final class GUIResources {

    public static final Image blackMan = Toolkit.getDefaultToolkit().createImage("assets/blackman.png");
    public static final Image whiteMan = Toolkit.getDefaultToolkit().createImage("assets/whiteman.png");
    public static final Image whiteKing = Toolkit.getDefaultToolkit().createImage("assets/whiteking.png");
    public static final Image blackKing = Toolkit.getDefaultToolkit().createImage("assets/blackking.png");
    public static final ImageIcon blackMan_Scaled = new ImageIcon(blackMan.getScaledInstance(64, 64, Image.SCALE_SMOOTH));
    public static final ImageIcon whiteMan_Scaled = new ImageIcon(whiteMan.getScaledInstance(64, 64, Image.SCALE_SMOOTH));
    public static final ImageIcon whiteKing_Scaled = new ImageIcon(whiteKing.getScaledInstance(64, 64, Image.SCALE_SMOOTH));
    public static final ImageIcon blackKing_Scaled = new ImageIcon(blackKing.getScaledInstance(64, 64, Image.SCALE_SMOOTH));
    public static final Image appIcon = Toolkit.getDefaultToolkit().createImage("assets/appicon.png");
    
    
}
