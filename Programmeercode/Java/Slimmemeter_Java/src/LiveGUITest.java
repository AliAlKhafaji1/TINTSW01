import javax.swing.*;
import java.awt.*;

public class LiveGUITest {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            JFrame venster = new JFrame("Slimmemeterkast");

            venster.setSize(500, 300);
            venster.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            JLabel spanningLabel = new JLabel(
                "Wachten op meting...",
                SwingConstants.CENTER
            );

            spanningLabel.setFont(
                new Font("Arial", Font.BOLD, 40)
            );

            spanningLabel.setForeground(Color.GREEN.darker());

            venster.add(spanningLabel);
            venster.setLocationRelativeTo(null);
            venster.setVisible(true);

            Thread meetThread = new Thread(() -> {

                float[] metingen = {
                    0.865f, 1.581f, 2.468f, 3.300f
                };

                for (float spanning : metingen) {

                    SwingUtilities.invokeLater(() -> {

                        spanningLabel.setText(
                            String.format("%.3f V", spanning)
                        );

                    });

                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }
            });

            meetThread.start();

        });
    }
}