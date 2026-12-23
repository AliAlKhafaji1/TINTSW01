import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import java.awt.Font;
import java.awt.Color;

public class GUITest {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            JFrame venster = new JFrame("Slimmemeterkast");

            venster.setSize(500, 300);

            venster.setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
            );

            JLabel spanningLabel = new JLabel(
                "2.468 V",
                SwingConstants.CENTER
            );

            spanningLabel.setFont(
                new Font("Arial", Font.BOLD, 48)
            );

            spanningLabel.setForeground(
                new Color(0, 128, 0)
            );

            venster.add(spanningLabel);

            venster.setLocationRelativeTo(null);

            venster.setVisible(true);
        });
    }
}