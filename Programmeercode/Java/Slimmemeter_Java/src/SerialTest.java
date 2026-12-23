import com.fazecast.jSerialComm.SerialPort;

public class SerialTest {

    public static void main(String[] args) {

        SerialPort[] poorten = SerialPort.getCommPorts();

        System.out.println("Beschikbare seriele poorten:");

        for (SerialPort poort : poorten) {
            System.out.println(poort.getSystemPortName());
        }
    }
}