package draughts;

import GUI.JMainScreen;
import com.formdev.flatlaf.FlatLightLaf;

public class Draughts {

    public static void main(String[] args) {

        FlatLightLaf.setup();

        new JMainScreen().setVisible(true);

    }

}
