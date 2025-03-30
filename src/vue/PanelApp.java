package vue;
import java.awt.*;
import java.io.IOException;
import com.formdev.flatlaf.themes.*;
import controller.Commencez;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class PanelApp extends JPanel {
    private ImageIcon imageShip;
    private ImageIcon fuseeIcon1;
    private ImageIcon fuseeIcon2;
    private String cheminImage = "/assets/shipstyled.jpeg";   
    private JButton buttonCommencer;
    private Color color = new Color(10,44,63,255);
    public PanelApp(JFrame frame) throws IOException{
        FlatMacLightLaf.setup();
        setLayout(new BorderLayout());
        setBackground(color);
        setBorder(new EmptyBorder(10,30,30,20));
        imageShip = new ImageIcon(this.getClass().getResource(cheminImage));
        JLabel label = new JLabel(imageShip);
        label.setAlignmentX(Component.CENTER_ALIGNMENT); 
        //Définition du style du boutton commencer
        buttonCommencer = new JButton("COMMENCER LE JEU");  
        buttonCommencer.setFont(new Font("Arial", Font.BOLD, 21));
        buttonCommencer.setForeground(Color.WHITE);
        buttonCommencer.setBackground(Color.ORANGE);
        buttonCommencer.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2, true));
        buttonCommencer.setAlignmentX(Component.CENTER_ALIGNMENT); 
        buttonCommencer.setFocusPainted(false);
        buttonCommencer.addActionListener(new Commencez(frame));
        buttonCommencer.setPreferredSize(new Dimension(450, 85)); 

        //Empêche le redimension du boutton commencer
        buttonCommencer.setMaximumSize(buttonCommencer.getPreferredSize()); 
        buttonCommencer.setMinimumSize(buttonCommencer.getPreferredSize());

        //animation du button commencer
        Timer buttonTimer = new Timer(500, e -> {
            if(buttonCommencer.getText().equals("COMMENCER LE JEU")){
                buttonCommencer.setText(""); // vide pour clignoter
            }
            else{
                buttonCommencer.setText("COMMENCER LE JEU");
            }
            if (isJOptionPaneVisible()) {
                buttonCommencer.setText("COMMENCER LE JEU");
                ((Timer) e.getSource()).stop();
            }
        });
        buttonTimer.start();

        JPanel centeredPanel = new JPanel(new GridBagLayout());
        centeredPanel.setOpaque(false);
        JPanel containPanel = new JPanel();
        containPanel.setLayout(new BoxLayout(containPanel, BoxLayout.Y_AXIS));
        containPanel.setOpaque(false);
        JLabel title = new JLabel("BATAILLE NAVALE");
        title.setFont(new Font("Georgia", Font.BOLD, 36));
        title.setForeground(Color.WHITE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT); 
        title.setBorder(BorderFactory.createEmptyBorder(50, 0, 30, 0));
        containPanel.add(title);
        containPanel.add(Box.createVerticalStrut(20)); 
        containPanel.add(label);
        containPanel.add(Box.createVerticalStrut(60));
        containPanel.add(buttonCommencer);
        centeredPanel.add(containPanel);
        this.add(centeredPanel, BorderLayout.CENTER);

            
    }


    //Vérifier l'apparition d'un JOptionPane et ainsi stopper l'animation du bouttonCommencer
    private static boolean isJOptionPaneVisible() {
        for (Window w : Window.getWindows()) {
            if (w instanceof JDialog) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void addNotify() {
        super.addNotify();
    }
    
    }
    
