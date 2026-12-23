import javax.swing.*;
import java.awt.*;
import com.fazecast.jSerialComm.SerialPort;
import java.util.Scanner;

public class SerieleGUIOefening {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            JFrame venster = new JFrame("Seriele GUI oefening");
            venster.setSize(500, 300);
            venster.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            venster.setLayout(new BorderLayout());

            JLabel gegevens = new JLabel(
                "Wachten op gegevens...",
                SwingConstants.CENTER
            );

            gegevens.setFont(new Font("Arial", Font.BOLD, 20));

            venster.add(gegevens, BorderLayout.CENTER);
            venster.setLocationRelativeTo(null);
            venster.setVisible(true);

            Thread ontvangstThread = new Thread(() -> {

                SerialPort poort = SerialPort.getCommPort("COM5");

                poort.setBaudRate(115200);

                poort.setComPortTimeouts(
                    SerialPort.TIMEOUT_READ_SEMI_BLOCKING,
                    5000,
                    0
                );

                if (!poort.openPort()) {
                    SwingUtilities.invokeLater(() ->
                        gegevens.setText("Verbinding mislukt!")
                    );
                    return;
                }

                try (Scanner scanner =
                         new Scanner(poort.getInputStream())) {

                    while (scanner.hasNextLine()) {

                        String regel = scanner.nextLine();

                        SwingUtilities.invokeLater(() ->
                            gegevens.setText(regel)
                        );
                    }

                } finally {

                    poort.closePort();

                    SwingUtilities.invokeLater(() ->
                        gegevens.setText("Verbinding gesloten")
                    );
                }
            });

            ontvangstThread.setDaemon(true);
            ontvangstThread.start();
        });
    }
}