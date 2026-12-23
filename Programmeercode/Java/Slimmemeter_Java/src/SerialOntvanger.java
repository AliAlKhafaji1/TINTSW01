import com.fazecast.jSerialComm.SerialPort;

public class SerialOntvanger {

    public static void main(String[] args) {

        SerialPort poort = SerialPort.getCommPort("COM5");

        poort.setBaudRate(115200);

        if (poort.openPort()) {

            System.out.println("Verbinding met ESP32 geslaagd!");

            poort.closePort();

            System.out.println("Verbinding gesloten.");

        } else {

            System.out.println("Verbinding mislukt!");

        }
    }
}