import com.fazecast.jSerialComm.SerialPort;
import java.util.Scanner;

public class LiveFloatTest {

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

            while (scanner.hasNextLine()) {

                String regel = scanner.nextLine();

                if (regel.startsWith("Spanning:")) {

                    String waarde = regel
                        .replace("Spanning:", "")
                        .replace("V", "")
                        .trim();

                    try {

                        float spanning = Float.parseFloat(waarde);

                        System.out.println(
                            "Gemeten spanning: " + spanning + " V"
                        );

                    } catch (NumberFormatException e) {

                        System.out.println("Ongeldige meetwaarde");

                    }
                }
            }

        } finally {

            poort.closePort();
            System.out.println("Verbinding gesloten.");

        }
    }
}