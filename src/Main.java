import java.awt.*;
import java.io.IOException;
import javax.swing.*;
import com.formdev.flatlaf.themes.FlatMacLightLaf;
import vue.*;

/**
 * Classe principale du programme Bataille Navale.
 * Initialise l'interface graphique et lance l'application.
 */
public class Main {

    /**
     * Méthode principale qui démarre l'application.
     *
     * @param args Les arguments de la ligne de commande (non utilisés).
     * @throws IOException Si une erreur d'entrée/sortie se produit.
     */
    public static void main(String[] args) throws IOException {
        // Configuration du thème FlatLaf
        FlatMacLightLaf.setup();

        // Création de la fenêtre principale
        JFrame frame = new JFrame();
        frame.setTitle("Bataille Navale");
        frame.setSize(1500, 820);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setPreferredSize(new Dimension(1500, 820));
        frame.setMinimumSize(frame.getPreferredSize());
        frame.setMaximumSize(frame.getPreferredSize());
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        // Ajout du panneau principal
        PanelApp panelApp = new PanelApp(frame);
        frame.add(panelApp, BorderLayout.CENTER);

        // Affichage de la fenêtre
        frame.setVisible(true);
    }
}