import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;
import java.util.List;

/**
 * Verwerkt HTTP GET-verzoeken voor het ophalen van meetgegevens.
 * Erft de methode voor het versturen van antwoorden van RequestHandler.
 */
public class GetHandler extends RequestHandler {

    // Gedeelde lijst met beschikbare metingen.
    private final List<Meting> metingen;

    // Constructor ontvangt de meetgegevens van de server.
    public GetHandler(List<Meting> metingen) {
        this.metingen = metingen;
    }

    // Verwerkt een binnenkomend HTTP-verzoek.
    @Override
    public void handle(HttpExchange exchange)
            throws IOException {

        // Controleer of het verzoek de HTTP-methode GET gebruikt.
        // Andere methoden worden geweigerd met statuscode 405.
        if (!exchange.getRequestMethod().equals("GET")) {
            verstuurAntwoord(exchange, 405,
                "Methode niet toegestaan");
            return;
        }

        // Bouw de antwoordtekst met alle beschikbare metingen op.
        StringBuilder antwoord = new StringBuilder();

        // Synchronisatie voorkomt gelijktijdige wijzigingen
        // tijdens het uitlezen van de gedeelde lijst.
        synchronized (metingen) {
            for (Meting meting : metingen) {

                // Voeg het tijdstip en de meetwaarde toe.
                // getWaarde() gebruikt polymorfisme voor de verschillende metingen.
                antwoord.append(meting.getTijdstip())
                        .append(" | ")
                        .append(meting.getWaarde())
                        .append("\n");
            }
        }

        // Verstuur de meetgegevens met HTTP-statuscode 200 (OK).
        verstuurAntwoord(exchange, 200,
            antwoord.toString());
    }
}