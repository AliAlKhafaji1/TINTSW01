import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;
import java.util.List;

public class PostHandler extends RequestHandler {

    private final List<Meting> metingen;
    private final DatabaseManager database;

    public PostHandler(
            List<Meting> metingen,
            DatabaseManager database) {

        this.metingen = metingen;
        this.database = database;
    }

    @Override
    public void handle(HttpExchange exchange)
            throws IOException {

        if (!exchange.getRequestMethod().equals("POST")) {

            exchange.getResponseHeaders().set(
                "Allow", "POST"
            );

            verstuurAntwoord(exchange, 405,
                "Methode niet toegestaan");
            return;
        }

        try {

            byte[] inhoud;

            try (var input = exchange.getRequestBody()) {
                inhoud = input.readNBytes(1025);
            }

            if (inhoud.length > 1024) {
                verstuurAntwoord(exchange, 413,
                    "Verzoek te groot");
                return;
            }

            String gegevens = new String(
                inhoud, StandardCharsets.UTF_8
            ).trim();

            String[] waarden = gegevens.split(";", -1);

            if (waarden.length != 2) {
                throw new IllegalArgumentException();
            }

            float spanning = Float.parseFloat(
                waarden[0].trim()
            );

            String detectieTekst = waarden[1].trim();

            if (!detectieTekst.equals("true")
                    && !detectieTekst.equals("false")) {

                throw new IllegalArgumentException();
            }

            boolean detectie = Boolean.parseBoolean(
                detectieTekst
            );

            SpanningsMeting spanningsMeting =
                new SpanningsMeting(spanning);

            DetectieMeting detectieMeting =
                new DetectieMeting(detectie);

            // Meetgegevens permanent opslaan.
            database.slaMetingOp(
                spanningsMeting,
                detectieMeting
            );

            // Dashboard en meetgeschiedenis bijwerken.
            synchronized (metingen) {

                metingen.add(spanningsMeting);
                metingen.add(detectieMeting);
            }

            System.out.println(
                spanningsMeting.getWaarde()
            );

            System.out.println(
                detectieMeting.getWaarde()
            );

            verstuurAntwoord(exchange, 200,
                "Meting ontvangen en opgeslagen");

        } catch (IllegalArgumentException e) {

            verstuurAntwoord(exchange, 400,
                "Ongeldige meetgegevens");

        } catch (SQLException e) {

            System.err.println(
                "Databasefout: " + e.getMessage()
            );

            verstuurAntwoord(exchange, 500,
                "Opslaan in database mislukt");
        }
    }
}