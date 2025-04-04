package vue;

import javax.swing.*;

import controller.*;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;

import model.*;

/**
 * Classe représentant le panneau principal du jeu.
 * Ce panneau gère l'affichage des grilles des joueurs, le placement des bateaux,
 * et les interactions pour démarrer ou recommencer une partie.
 */
public class PanelJeu extends JPanel {
	/**
     * L'orchestrateur qui gère le déroulement de la partie.
     */
    private Orchestrateur orchestrateur;

    /**
     * Le panneau représentant la grille du joueur 1.
     */
    private PanelMer panel1;

    /**
     * Le panneau représentant la grille du joueur 2.
     */
    private PanelMer panel2;

    /**
     * Compteur pour suivre l'état de la partie.
     */
    private int compteur = 0;

    /**
     * Label affichant l'état actuel de la partie.
     */
    private JLabel partieMoment;

    /**
     * Panneau contenant les grilles des joueurs.
     */
    private JPanel panelControl;

    /**
     * Panneau pour le placement des bateaux.
     */
    private JPanel panelPlaceBateau;

    /**
     * Nombre de bateaux déjà placés sur la grille du joueur.
     */
    private int nbPlace;

    /**
     * Couleur de fond principale.
     */
    private Color color = new Color(13, 30, 44);

    /**
     * Couleur secondaire pour les éléments graphiques.
     */
    private Color color2 = new Color(132, 195, 254, 255);

    /**
     * Couleur tertiaire pour les éléments graphiques.
     */
    private Color color3 = new Color(16, 35, 57);

    /**
     * Nombre total de bateaux à placer.
     */
    private int nbBateaux;

    /**
     * La fenêtre principale du jeu.
     */
    private JFrame frame;

	/**
     * Constructeur de la classe PanelJeu.
     * Initialise les panneaux et les composants nécessaires pour le jeu.
     *
     * @param orchestrateur L'orchestrateur de la partie.
     * @param panel1        Le panneau représentant la grille du joueur 1.
     * @param panel2        Le panneau représentant la grille du joueur 2.
     * @param frame         La fenêtre principale du jeu.
     */
	public PanelJeu(Orchestrateur orchestrateur, PanelMer panel1, PanelMer panel2,JFrame frame) {
		this.orchestrateur = orchestrateur;
		this.panel1 = panel1;
		this.panel2 = panel2;
		this.frame = frame;
		nbPlace = 0;
		nbBateaux = orchestrateur.getPartie().getLongueurs().length;
		setBackground(color);
		setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
		partieMoment = new JLabel("PLACER VOS BATEAUX");
		partieMoment.setForeground(Color.WHITE);
		partieMoment.setFont(new Font("Arial", Font.BOLD, 28));
		partieMoment.setAlignmentX(Component.CENTER_ALIGNMENT);
		panelControl = new JPanel();// Ce panel gardera les deux PanelMer et le PanelProba
		panelControl.setBackground(color);
		panelControl.setLayout(new FlowLayout(FlowLayout.LEFT, 150, 10));
		JPanel panelIntermediaire = new JPanel();
		panelIntermediaire.setLayout(new BoxLayout(panelIntermediaire, BoxLayout.X_AXIS));
		panelIntermediaire.setBackground(color);
		panelIntermediaire.add(Box.createHorizontalStrut(100));
		panelIntermediaire.add(panel1);
		panelIntermediaire.add(Box.createHorizontalStrut(120));
		panelIntermediaire.add(panel2);
		panelControl.add(panelIntermediaire);
		panelPlaceBateau = new JPanel();
		panelPlaceBateau.setBackground(color);
		panelPlaceBateau.setLayout(new BoxLayout(panelPlaceBateau, BoxLayout.Y_AXIS));
		panelPlaceBateau.setAlignmentX(Component.CENTER_ALIGNMENT);
		this.add(Box.createVerticalStrut(20));
		this.add(partieMoment);
		this.add(Box.createVerticalStrut(20));
		this.add(panelControl);
		creerZoneConfigBateau();
		this.add(Box.createVerticalStrut(20));
		this.add(panelPlaceBateau);

	}

	/**
     * Crée la zone permettant de configurer et de placer les bateaux.
     */
	private void creerZoneConfigBateau() {
		for (int i = 0; i < nbBateaux; i++) {
			int taille = orchestrateur.getPartie().getLongueurs()[i];
			JPanel panel = new JPanel();
			panel.setBackground(color3);
			panel.setPreferredSize(new Dimension(700, 80));
			panel.setMaximumSize(panel.getPreferredSize());
			panel.putClientProperty("FlatLaf.style", "arc: 20");
			panel.setLayout(new FlowLayout(FlowLayout.CENTER, 30, 15));
			panel.setAlignmentX(Component.CENTER_ALIGNMENT);
			ImageIcon image = new ImageIcon(getClass().getResource("/assets/SeaWarfareSet/bat-" + taille + ".png"));
			BufferedImage bufferedImage = new BufferedImage(image.getIconWidth(), image.getIconHeight(),
					BufferedImage.TYPE_INT_ARGB);
			Graphics2D g2d = bufferedImage.createGraphics();
			g2d.drawImage(image.getImage(), 0, 0, null);
			g2d.dispose();
			BufferedImage rotated = rotate(bufferedImage, 90);
			JLabel label1 = new JLabel(new ImageIcon(rotated));
			panel.add(label1);
			JLabel label2 = new JLabel("TAILLE :" + taille);
			label2.setFont(new Font("Arial", Font.BOLD, 14));
			label2.setForeground(Color.WHITE);
			panel.add(label2);
			JLabel cellule = new JLabel("CELLULE");
			cellule.setFont(new Font("Arial", Font.BOLD, 14));
			cellule.setForeground(Color.WHITE);
			panel.add(cellule);
			JTextField entrer = new JTextField();
			entrer.putClientProperty("JTextField.placeholderText", "??");
			entrer.setBackground(color2);
			entrer.setForeground(Color.WHITE);
			entrer.setPreferredSize(new Dimension(40, 30));
			entrer.setMinimumSize(entrer.getPreferredSize());
			entrer.setFont(new Font("Arial", Font.BOLD, 14));
			entrer.setMaximumSize(entrer.getPreferredSize());
			panel.add(entrer);
			String[] orientations = { "H", "V" };
			JComboBox<String> comboOrientation = new JComboBox<>(orientations);
			comboOrientation.setPreferredSize(new Dimension(50, 25));
			comboOrientation.setMinimumSize(comboOrientation.getPreferredSize());
			comboOrientation.setMaximumSize(comboOrientation.getPreferredSize());
			comboOrientation.setBackground(color3);
			comboOrientation.setForeground(Color.WHITE);
			panel.add(comboOrientation);

			JButton button = new JButton("PLACER");
			button.setFont(new Font("Arial", Font.BOLD, 12));
			button.addActionListener(new Placer(orchestrateur, taille, this, comboOrientation, entrer));
			button.setBackground(Color.ORANGE);
			button.setForeground(Color.WHITE);
			panel.add(button);
			panelPlaceBateau.add(panel);
			panelPlaceBateau.add(Box.createVerticalStrut(10));

		}
		// Boutton pour lancer le jeu
		JButton demarrer = new JButton("DEMARRER");
		demarrer.setBackground(Color.ORANGE);
		demarrer.setForeground(Color.WHITE);
		demarrer.setFocusPainted(getFocusTraversalKeysEnabled());
		demarrer.setFont(new Font("Arial", Font.BOLD, 12));
		demarrer.setPreferredSize(new Dimension(150, 35));
		demarrer.setMinimumSize(demarrer.getPreferredSize());
		demarrer.setMaximumSize(demarrer.getPreferredSize());
		demarrer.setAlignmentX(Component.CENTER_ALIGNMENT);
		demarrer.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {

				demarrerPartie();

			}
		});
		JButton aleatoire = new JButton("ALEATOIRE");
		aleatoire.setBackground(color3);
		aleatoire.setForeground(Color.WHITE);
		aleatoire.setFont(new Font("Arial", Font.BOLD, 12));
		aleatoire.setPreferredSize(new Dimension(150, 35));
		aleatoire.setMinimumSize(demarrer.getPreferredSize());
		aleatoire.setMaximumSize(demarrer.getPreferredSize());
		aleatoire.setAlignmentX(Component.CENTER_ALIGNMENT);
		aleatoire.addActionListener(new Aleatoire(orchestrateur, this));
		JButton nouvellePartie = new JButton("RECOMMENCER");
		nouvellePartie.setBackground(color3);
		nouvellePartie.setForeground(Color.WHITE);
		nouvellePartie.setFont(new Font("Arial", Font.BOLD, 12));
		nouvellePartie.setPreferredSize(new Dimension(150, 35));
		nouvellePartie.setMinimumSize(demarrer.getPreferredSize());
		nouvellePartie.setMaximumSize(demarrer.getPreferredSize());
		nouvellePartie.setAlignmentX(Component.CENTER_ALIGNMENT);
		nouvellePartie.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// Création du modèle
                int tailleGrille = 10;
                Integer[] longueurs;
                longueurs = new Integer[]{5, 4, 3, 2};
                Mer mer1 = new Mer(tailleGrille);
                Mer mer2 = new Mer(tailleGrille);
        
                // Création des joueurs et de la partie
                Humain joueur1 = new Humain(orchestrateur.getPartie().getJoueur1().getNom(), mer1);
                JoueurAleatoire joueur2 = new JoueurAleatoire("Ordinateur", mer2);
                // joueur2.setGraphiqueActif(false);
                Partie partie = new Partie(joueur1, joueur2, tailleGrille, longueurs);
        
                // Création des vues
                PanelMer panelMer1 = new PanelMer(mer1);
                PanelMer panelMer2 = new PanelMer(mer2, false);
                Orchestrateur orchestrateur = new Orchestrateur(partie);
                panelMer2.ajouterMouseListener(new MerMouseListener(panelMer2, joueur1));
                PanelJeu panelApp = new PanelJeu(orchestrateur,panelMer1,panelMer2,frame);
                frame.setContentPane(panelApp);
                frame.repaint();
                frame.revalidate();
			}
		});
		JPanel buttons = new JPanel();
		buttons.setLayout(new BoxLayout(buttons, BoxLayout.Y_AXIS));
		buttons.setAlignmentX(Component.CENTER_ALIGNMENT);
		buttons.setBackground(color);
		buttons.add(Box.createVerticalStrut(10));
		buttons.add(demarrer);
		buttons.add(Box.createVerticalStrut(20));
		buttons.add(aleatoire);
		buttons.add(Box.createVerticalStrut(20));
		buttons.add(nouvellePartie);
		panelControl.add(buttons);

	}

	/**
     * Met à jour le nombre de bateaux déjà placés.
     *
     * @param i Le nouveau nombre de bateaux placés.
     */
    public void setNbPlace(int i) {
        nbPlace = i;
    }

    /**
     * Retourne le nombre de bateaux déjà placés.
     *
     * @return Le nombre de bateaux placés.
     */
    public int getNbPlace() {
        return nbPlace;
    }

	/**
     * Vérifie si tous les bateaux ont été placés.
     *
     * @return true si tous les bateaux sont placés, false sinon.
     */
	private boolean verifierNbPlace() {
		return nbPlace == nbBateaux;
	}

	/**
     * Démarre la partie si tous les bateaux ont été placés.
     */
	public void demarrerPartie() {
		if (verifierNbPlace() && compteur == 0) {
			compteur++;
			activerPlacementBateau(false);
			panelPlaceBateau.setVisible(false);
			JOptionPane.showMessageDialog(null, "Tirez sur la grille ennemie: ", "Partie commencée",
					JOptionPane.INFORMATION_MESSAGE);
			partieMoment.setText("PARTIE EN COURS");
			panelPlaceBateau.repaint();
			panelPlaceBateau.revalidate();

			// la méthode jouer de l'orchestateur fait planter l'interface si les deux
			// restent sur le même thread
			// Utilisation d'un autre thread pour y palier
			new Thread(new Runnable() {
				@Override
				public void run() {
					orchestrateur.jouer();
					JOptionPane.showMessageDialog(null,
							"La partie est terminée ! Gagnant : " + orchestrateur.getPartie().gagnant().getNom(),
							"Fin de partie", JOptionPane.INFORMATION_MESSAGE);
					partieMoment.setText("PARTIE TERMINEE");
				}
			}).start();

		}

		else {
			if ((!verifierNbPlace()) && compteur == 0) {
				

				JOptionPane.showMessageDialog(null, "Finissez de placer vos bateaux " , "Impossible de démarrer",
						JOptionPane.ERROR_MESSAGE);
			}

			else {
				if (orchestrateur.getPartie().estFini()) {
					JOptionPane.showMessageDialog(null, "Appuyez sur recommencer", "Partie terminée",
							JOptionPane.INFORMATION_MESSAGE);
				}
			}
		}
	}
	
	/**
     * Affiche un message demandant de recommencer la partie.
     */
	public void demanderRecommencer() {
		JOptionPane.showMessageDialog(null, "Appuyer sur recommencer", "Partie déja terminée",
				JOptionPane.ERROR_MESSAGE);
	}

	/**
     * Active ou désactive la possibilité de placer les bateaux.
     *
     * @param active true pour activer, false pour désactiver.
     */
    public void activerPlacementBateau(boolean active) {
        for (Component comp : panelPlaceBateau.getComponents()) {
            if (comp instanceof JPanel) {
                JPanel panel = (JPanel) comp;
                for (Component innerComp : panel.getComponents()) {
                    if (innerComp instanceof JSpinner || innerComp instanceof JButton
                            || innerComp instanceof JComboBox) {
                        innerComp.setEnabled(active);
                    }
                }
            }
        }
    }

    /**
     * Retourne le panneau représentant la grille du joueur 1.
     *
     * @return Le panneau de la grille du joueur 1.
     */
    public PanelMer getPanelMer1() {
        return panel1;
    }

    /**
     * Retourne le panneau représentant la grille du joueur 2.
     *
     * @return Le panneau de la grille du joueur 2.
     */
    public PanelMer getPanelMer2() {
        return panel2;
    }

    /**
     * Retourne la fenêtre principale du jeu.
     *
     * @return La fenêtre principale.
     */
    public JFrame getFrame() {
        return frame;
    }

    /**
     * Retourne le panneau pour le placement des bateaux.
     *
     * @return Le panneau de placement des bateaux.
     */
    public JPanel getPanelPlaceBateau() {
        return panelPlaceBateau;
    }

	/**
     * Effectue une rotation d'une image.
     *
     * @param inputImage L'image à faire pivoter.
     * @param angle      L'angle de rotation (en degrés).
     * @return L'image pivotée.
     */
	private BufferedImage rotate(BufferedImage inputImage, int angle) {
		double rotationAngle = Math.toRadians(angle);
		int width = inputImage.getWidth();
		int height = inputImage.getHeight();
		int newWidth = (int) Math.abs(width * Math.cos(rotationAngle))
				+ (int) Math.abs(height * Math.sin(rotationAngle));
		int newHeight = (int) Math.abs(height * Math.cos(rotationAngle))
				+ (int) Math.abs(width * Math.sin(rotationAngle));
		BufferedImage outputImage = new BufferedImage(newWidth, newHeight, inputImage.getType());
		AffineTransform transform = new AffineTransform();
		transform.rotate(rotationAngle, newWidth / 2.0, newHeight / 2.0);
		transform.translate((newWidth - width) / 2.0, (newHeight - height) / 2.0);
		Graphics2D g2d = outputImage.createGraphics();
		g2d.setTransform(transform);
		g2d.drawImage(inputImage, 0, 0, null);
		g2d.dispose();
		return outputImage;
	}

}
