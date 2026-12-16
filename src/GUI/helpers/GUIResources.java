package GUI.helpers;

import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Image;
import java.awt.Point;
import java.awt.Toolkit;
import javax.swing.ImageIcon;


public final class GUIResources {

    public static final Image blackMan = Toolkit.getDefaultToolkit().createImage("assets/images/blackman.png");
    public static final Image whiteMan = Toolkit.getDefaultToolkit().createImage("assets/images/whiteman.png");
    public static final Image whiteKing = Toolkit.getDefaultToolkit().createImage("assets/images/whiteking.png");
    public static final Image blackKing = Toolkit.getDefaultToolkit().createImage("assets/images/blackking.png");
    public static final Image malekAltamimiLogo = Toolkit.getDefaultToolkit().createImage("assets/images/malekaltamimilogo.png");
    public static final ImageIcon blackMan_Scaled = new ImageIcon(blackMan.getScaledInstance(64, 64, Image.SCALE_SMOOTH));
    public static final ImageIcon whiteMan_Scaled = new ImageIcon(whiteMan.getScaledInstance(64, 64, Image.SCALE_SMOOTH));
    public static final ImageIcon whiteKing_Scaled = new ImageIcon(whiteKing.getScaledInstance(64, 64, Image.SCALE_SMOOTH));
    public static final ImageIcon blackKing_Scaled = new ImageIcon(blackKing.getScaledInstance(64, 64, Image.SCALE_SMOOTH));
    public static final Image appIcon = Toolkit.getDefaultToolkit().createImage("assets/images/appicon.png");
    public static final String pieceMoveSoundPath = "assets/sounds/woodenknock.wav";
    public static final String errorSoundPath = "assets/sounds/error.wav";
    public static final String gameOverSoundPath = "assets/sounds/gameover.wav";
    public static final String malekAltamimiPortfolioLink = "https://altamimi.ly";
    
    private static final Dimension animationImageDimension = new Dimension(50, 50);
    
    public static final Image blackManAnimationImage = Toolkit.getDefaultToolkit().createImage("assets/images/animation/blackman.png").getScaledInstance(animationImageDimension.width, animationImageDimension.height, Image.SCALE_SMOOTH);
    public static final Image blackKingAnimationImage = Toolkit.getDefaultToolkit().createImage("assets/images/animation/blackking.png").getScaledInstance(animationImageDimension.width, animationImageDimension.height, Image.SCALE_SMOOTH);
    public static final Image whiteManAnimationImage = Toolkit.getDefaultToolkit().createImage("assets/images/animation/whiteman.png").getScaledInstance(animationImageDimension.width, animationImageDimension.height, Image.SCALE_SMOOTH);
    public static final Image whiteKingAnimationImage = Toolkit.getDefaultToolkit().createImage("assets/images/animation/whiteking.png").getScaledInstance(animationImageDimension.width, animationImageDimension.height, Image.SCALE_SMOOTH);
    
}
