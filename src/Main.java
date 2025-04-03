import java.awt.*;
import java.io.IOException;
import javax.swing.*;
import com.formdev.flatlaf.themes.FlatMacLightLaf;
import vue.*;
public class Main {
    
    public static void main(String[] args) throws IOException {
        FlatMacLightLaf.setup();
        JFrame frame = new JFrame();
        frame.setTitle("Bataille Navale");
        frame.setSize(1500, 800);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // frame.setPreferredSize(new Dimension(1280,820));
        frame.setMinimumSize(frame.getPreferredSize());
        frame.setMaximumSize(frame.getPreferredSize());
        frame.setLocationRelativeTo(null);
       // frame.setLayout(new FlowLayout());
       frame.setLayout(new BorderLayout());
        PanelApp panelApp = new PanelApp(frame);
        frame.add(panelApp,BorderLayout.CENTER);
        // Affichage de la frame
        frame.setVisible(true);
    }
}
