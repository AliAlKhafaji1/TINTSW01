import javax.swing.*;
import java.awt.Font;
import java.awt.Color;

public class DynamischeGUITest {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            JFrame venster = new JFrame("Slimmemeterkast");

            venster.setSize(500, 300);

            venster.setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
            );

            JLabel spanningLabel = new JLabel(
                "0.000 V",
                SwingConstants.CENTER
            );

            spanningLabel.setFont(
                new Font("Arial", Font.BOLD, 48)
            );

            spanningLabel.setForeground(Color.GREEN.darker());

            venster.add(spanningLabel);

            Timer timer = new Timer(1000, e -> {

                float spanning = (float) (Math.random() * 3.3);

                spanningLabel.setText(
                    String.format("%.3f V", spanning)
                );
            });

            timer.start();

            venster.setLocationRelativeTo(null);
            venster.setVisible(true);
        });
    }
}