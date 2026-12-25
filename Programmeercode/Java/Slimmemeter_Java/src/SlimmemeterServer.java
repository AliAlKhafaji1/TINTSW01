import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SlimmemeterServer {

    private final HttpServer server;

    private final List<Meting> metingen =
        Collections.synchronizedList(
            new ArrayList<>()
        );

    public SlimmemeterServer(
            int poort,
            DatabaseManager database)
            throws IOException, SQLException {

        // Opgeslagen meetgeschiedenis terugladen.
        metingen.addAll(
            database.haalMetingenOp()
        );

        server = HttpServer.create(
            new InetSocketAddress("127.0.0.1", poort), 0
        );

        server.createContext(
            "/metingen",
            new GetHandler(metingen)
        );

        server.createContext(
            "/ontvangen",
            new PostHandler(metingen, database)
        );
    }

    public void start() {

        server.start();

        System.out.println(
            "Slimmemeter-server gestart!"
        );

        System.out.println(
            "http://localhost:"
            + server.getAddress().getPort()
        );
    }

    public void stop() {
        server.stop(0);
    }

    public List<Meting> getMetingen() {

        synchronized (metingen) {
            return new ArrayList<>(metingen);
        }
    }
}