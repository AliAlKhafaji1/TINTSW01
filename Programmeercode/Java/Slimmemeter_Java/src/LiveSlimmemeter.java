import javax.swing.*;
import java.awt.*;
import com.fazecast.jSerialComm.SerialPort;
import java.util.Scanner;

public class LiveSlimmemeter {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            JFrame venster = new JFrame("Slimmemeterkast");

            venster.setSize(500, 300);
            venster.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            venster.setLayout(new BorderLayout());

            JLabel titel = new JLabel(
                "Actuele spanning",
                SwingConstants.CENTER
            );

            JLabel spanningLabel = new JLabel(
                "0.000 V",
                SwingConstants.CENTER
            );

            spanningLabel.setFont(
                new Font("Arial", Font.BOLD, 48)
            );

            spanningLabel.setForeground(Color.GREEN.darker());

            JLabel statusLabel = new JLabel(
                "Wachten op ESP32...",
                SwingConstants.CENTER
            );

            venster.add(titel, BorderLayout.NORTH);
            venster.add(spanningLabel, BorderLayout.CENTER);
            venster.add(statusLabel, BorderLayout.SOUTH);

            venster.setLocationRelativeTo(null);
            venster.setVisible(true);

            Thread meetThread = new Thread(() -> {

                SerialPort poort = SerialPort.getCommPort("COM5");

                poort.setBaudRate(115200);

                poort.setComPortTimeouts(
                    SerialPort.TIMEOUT_READ_SEMI_BLOCKING,
                    5000,
                    0
                );

                if (!poort.openPort()) {
                    SwingUtilities.invokeLater(() ->
                        statusLabel.setText("Verbinding mislukt!")
                    );
                    return;
                }

                SwingUtilities.invokeLater(() ->
                    statusLabel.setText("ESP32 verbonden!")
                );

            
                try (Scanner scanner = new Scanner(poort.getInputStream())) {

    while (scanner.hasNextLine()) {

        String regel = scanner.nextLine();

        if (regel.startsWith("Spanning:")) {

            String waarde = regel
                .replace("Spanning:", "")
                .replace("V", "")
                .trim();

            try {

                float spanning = Float.parseFloat(waarde);

                SwingUtilities.invokeLater(() -> {
    spanningLabel.setText(
        String.format("%.3f V", spanning)
    );
});

            } catch (NumberFormatException e) {

                System.out.println("Ongeldige meetwaarde");

            }
        }
    }

} finally {

    poort.closePort();
    System.out.println("Verbinding gesloten.");

}

            });

            meetThread.setDaemon(true);
            meetThread.start();

        });
    }
}