import com.fazecast.jSerialComm.SerialPort;
import java.util.Scanner;

public class LiveMetingTest {

    public static void main(String[] args) {

        SerialPort poort = SerialPort.getCommPort("COM5");

        poort.setBaudRate(115200);

        poort.setComPortTimeouts(
            SerialPort.TIMEOUT_READ_SEMI_BLOCKING,
            5000,
            0
        );

        if (!poort.openPort()) {
            System.out.println("Verbinding mislukt!");
            return;
        }

        System.out.println("ESP32 verbonden!");

        try (Scanner scanner = new Scanner(poort.getInputStream())) {

            for (int i = 0; i < 10 && scanner.hasNextLine(); i++) {

                String regel = scanner.nextLine();

                System.out.println(regel);
            }

        } finally {
            poort.closePort();
            System.out.println("Verbinding gesloten.");
        }
    }
}