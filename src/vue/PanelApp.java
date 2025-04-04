package vue;

import java.awt.*;
import java.io.IOException;
import com.formdev.flatlaf.themes.*;
import controller.Commencez;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

/**
 * Classe représentant le panneau d'accueil de l'application.
 * Ce panneau affiche une image, un titre, et un bouton pour commencer le jeu.
 */
public class PanelApp extends JPanel {
    /**
     * Image d'arrière-plan représentant un navire.
     */
    private ImageIcon imageShip;

    /**
     * Chemin vers l'image d'arrière-plan.
     */
    private String cheminImage = "/assets/shipstyled.jpeg";

    /**
     * Bouton pour commencer le jeu.
     */
    private JButton buttonCommencer;

    /**
     * Couleur de fond principale.
     */
    private Color color = new Color(13, 30, 44);

    /**
     * Constructeur de la classe PanelApp.
     * Initialise le panneau d'accueil avec une image, un titre, et un bouton.
     *
     * @param frame La fenêtre principale de l'application.
     * @throws IOException Si une erreur d'entrée/sortie se produit lors du chargement des ressources.
     */
    public PanelApp(JFrame frame) throws IOException {
        FlatMacLightLaf.setup();
        setLayout(new BorderLayout());
        setBackground(color);
        setBorder(new EmptyBorder(10, 30, 30, 20));

        // Chargement de l'image d'arrière-plan
        imageShip = new ImageIcon(this.getClass().getResource(cheminImage));
        JLabel label = new JLabel(imageShip);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Définition du style du bouton "Commencer"
        buttonCommencer = new JButton("COMMENCER LE JEU");
        buttonCommencer.setFont(new Font("Arial", Font.BOLD, 25));
        buttonCommencer.setForeground(Color.WHITE);
        buttonCommencer.setBackground(Color.ORANGE);
        buttonCommencer.setAlignmentX(Component.CENTER_ALIGNMENT);
        buttonCommencer.setFocusPainted(false);
        buttonCommencer.addActionListener(new Commencez(frame));
        buttonCommencer.setPreferredSize(new Dimension(450, 85));

        // Empêche le redimensionnement du bouton "Commencer"
        buttonCommencer.setMaximumSize(buttonCommencer.getPreferredSize());
        buttonCommencer.setMinimumSize(buttonCommencer.getPreferredSize());

        // Animation du bouton "Commencer"
        Timer buttonTimer = new Timer(500, e -> {
            if (buttonCommencer.getText().equals("COMMENCER LE JEU")) {
                buttonCommencer.setText(""); // Vide pour clignoter
            } else {
                buttonCommencer.setText("COMMENCER LE JEU");
            }
            if (isJOptionPaneVisible()) {
                buttonCommencer.setText("COMMENCER LE JEU");
                ((Timer) e.getSource()).stop();
            }
        });
        buttonTimer.start();

        // Création du panneau centré
        JPanel centeredPanel = new JPanel(new GridBagLayout());
        centeredPanel.setOpaque(false);

        // Conteneur pour le contenu principal
        JPanel containPanel = new JPanel();
        containPanel.setLayout(new BoxLayout(containPanel, BoxLayout.Y_AXIS));
        containPanel.setOpaque(false);

        // Titre de l'application
        JLabel title = new JLabel("BATAILLE NAVALE");
        title.setFont(new Font("Georgia", Font.BOLD, 36));
        title.setForeground(Color.WHITE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        title.setBorder(BorderFactory.createEmptyBorder(50, 0, 30, 0));

        // Ajout des composants au panneau principal
        containPanel.add(title);
        containPanel.add(Box.createVerticalStrut(20));
        containPanel.add(label);
        containPanel.add(Box.createVerticalStrut(60));
        containPanel.add(buttonCommencer);
        centeredPanel.add(containPanel);
        this.add(centeredPanel, BorderLayout.CENTER);
    }

    /**
     * Vérifie si un JOptionPane est visible dans la fenêtre.
     * Cette méthode est utilisée pour arrêter l'animation du bouton "Commencer".
     *
     * @return true si un JOptionPane est visible, false sinon.
     */
    private static boolean isJOptionPaneVisible() {
        for (Window w : Window.getWindows()) {
            if (w instanceof JDialog) {
                return true;
            }
        }
        return false;
    }

    /**
     * Méthode appelée lorsque le panneau est ajouté à un conteneur.
     * Peut être utilisée pour effectuer des actions supplémentaires lors de l'ajout.
     */
    @Override
    public void addNotify() {
        super.addNotify();
    }
}