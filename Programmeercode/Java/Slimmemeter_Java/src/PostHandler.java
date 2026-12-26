import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;
import java.util.List;

/**
 * Verwerkt HTTP POST-verzoeken met nieuwe meetgegevens.
 * Valideert de ontvangen gegevens, slaat deze op in SQLite
 * en werkt de gedeelde lijst met metingen bij.
 * Erft de antwoordmethode van RequestHandler.
 */
public class PostHandler extends RequestHandler {

    // Gedeelde lijst met metingen en toegang tot de database.
    private final List<Meting> metingen;
    private final DatabaseManager database;

    // Constructor ontvangt de meetlijst en databasemanager.
    public PostHandler(
            List<Meting> metingen,
            DatabaseManager database) {

        this.metingen = metingen;
        this.database = database;
    }

    // Verwerkt binnenkomende HTTP-verzoeken.
    @Override
    public void handle(HttpExchange exchange)
            throws IOException {

        // Accepteer uitsluitend HTTP POST-verzoeken.
        if (!exchange.getRequestMethod().equals("POST")) {

            // Geef aan welke HTTP-methode is toegestaan.
            exchange.getResponseHeaders().set(
                "Allow", "POST"
            );

            verstuurAntwoord(exchange, 405,
                "Methode niet toegestaan");
            return;
        }

        try {

            byte[] inhoud;

            // Lees maximaal 1025 bytes om te grote verzoeken
            // te kunnen herkennen.
            try (var input = exchange.getRequestBody()) {
                inhoud = input.readNBytes(1025);
            }

            // Weiger verzoeken die groter zijn dan 1024 bytes.
            if (inhoud.length > 1024) {
                verstuurAntwoord(exchange, 413,
                    "Verzoek te groot");
                return;
            }

            // Zet de ontvangen bytes om naar UTF-8-tekst.
            String gegevens = new String(
                inhoud, StandardCharsets.UTF_8
            ).trim();

            // Splits de spanning en detectiestatus op de puntkomma.
            String[] waarden = gegevens.split(";", -1);

            // Een geldig verzoek bevat precies twee waarden.
            if (waarden.length != 2) {
                throw new IllegalArgumentException();
            }

            // Converteer de ontvangen spanning naar een float.
            float spanning = Float.parseFloat(
                waarden[0].trim()
            );

            String detectieTekst = waarden[1].trim();

            // Controleer of de detectiestatus true of false is.
            if (!detectieTekst.equals("true")
                    && !detectieTekst.equals("false")) {

                throw new IllegalArgumentException();
            }

            // Converteer de detectiestatus naar een boolean.
            boolean detectie = Boolean.parseBoolean(
                detectieTekst
            );

            // Maak een spanningsmeting aan.
            // De bijbehorende weerstand wordt automatisch berekend.
            SpanningsMeting spanningsMeting =
                new SpanningsMeting(spanning);

            // Maak een detectiemeting aan.
            DetectieMeting detectieMeting =
                new DetectieMeting(detectie);

            // Meetgegevens permanent opslaan in SQLite.
            database.slaMetingOp(
                spanningsMeting,
                detectieMeting
            );

            // Werk de gedeelde meetlijst bij na succesvolle opslag.
            // Synchronisatie beschermt tegen gelijktijdige toegang
            // tijdens het toevoegen van beide metingen.
            synchronized (metingen) {

                metingen.add(spanningsMeting);
                metingen.add(detectieMeting);
            }

            // Toon de spanning en weerstand in de console.
            System.out.println(
                spanningsMeting.getWaarde()
            );

            // Toon de detectiestatus in de console.
            System.out.println(
                detectieMeting.getWaarde()
            );

            // Bevestig de succesvolle verwerking met statuscode 200.
            verstuurAntwoord(exchange, 200,
                "Meting ontvangen en opgeslagen");

        } catch (IllegalArgumentException e) {

            // Geef statuscode 400 terug bij ongeldige meetgegevens.
            verstuurAntwoord(exchange, 400,
                "Ongeldige meetgegevens");

        } catch (SQLException e) {

            // Toon technische informatie over de databasefout.
            System.err.println(
                "Databasefout: " + e.getMessage()
            );

            // Geef statuscode 500 terug wanneer de opslag mislukt.
            verstuurAntwoord(exchange, 500,
                "Opslaan in database mislukt");
        }
    }
}