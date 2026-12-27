import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Beheert de HTTP-server van de Slimmemeter-applicatie.
 * Registreert de requesthandlers en beheert de meetgeschiedenis.
 */
public class SlimmemeterServer {

    // HTTP-server voor het ontvangen en aanbieden van meetgegevens.
    private final HttpServer server;

    // Gesynchroniseerde lijst voor veilige toegang vanuit meerdere threads.
    private final List<Meting> metingen =
        Collections.synchronizedList(
            new ArrayList<>()
        );

    // Constructor initialiseert de server en de meetgeschiedenis.
    public SlimmemeterServer(
            int poort,
            DatabaseManager database)
            throws IOException, SQLException {

        // Laad de eerder opgeslagen meetgegevens uit SQLite.
        metingen.addAll(
            database.haalMetingenOp()
        );

        // Maak de HTTP-server bereikbaar via het lokale netwerk.
        server = HttpServer.create(
            new InetSocketAddress("192.168.2.7", poort),
            0
        );

        // Endpoint voor het ophalen van meetgegevens.
        server.createContext(
            "/metingen",
            new GetHandler(metingen)
        );

        // Endpoint voor het ontvangen van nieuwe metingen.
        server.createContext(
            "/ontvangen",
            new PostHandler(metingen, database)
        );
    }

    // Start de HTTP-server.
    public void start() {

        server.start();

        System.out.println(
            "Slimmemeter-server gestart!"
        );

        // Toon het actuele serveradres en poortnummer.
        System.out.println(
            "http://"
            + server.getAddress().getHostString()
            + ":"
            + server.getAddress().getPort()
        );
    }

    // Stop de HTTP-server zonder wachttijd.
    public void stop() {
        server.stop(0);
    }

    // Geeft een veilige kopie van de meetlijst terug.
    public List<Meting> getMetingen() {

        synchronized (metingen) {
            return new ArrayList<>(metingen);
        }
    }
}