import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

/**
 * Abstracte basisklasse voor HTTP-requesthandlers.
 * Bevat een gemeenschappelijke methode voor het versturen
 * van HTTP-antwoorden naar de client.
 */
public abstract class RequestHandler implements HttpHandler {

    // Gedeelde methode voor het versturen van HTTP-antwoorden.
    // Kan worden gebruikt door GetHandler en PostHandler.
    protected void verstuurAntwoord(
            HttpExchange exchange,
            int statusCode,
            String antwoord) throws IOException {

        // Zet de antwoordtekst om naar bytes met UTF-8-codering.
        byte[] gegevens = antwoord.getBytes(
            StandardCharsets.UTF_8
        );

        // Geef aan dat het antwoord uit gewone tekst bestaat.
        exchange.getResponseHeaders().set(
            "Content-Type",
            "text/plain; charset=UTF-8"
        );

        // Verstuur de HTTP-statuscode en de lengte van het antwoord.
        exchange.sendResponseHeaders(
            statusCode, gegevens.length
        );

        // Verstuur de gegevens naar de client.
        // Try-with-resources sluit de uitvoerstroom automatisch.
        try (var output = exchange.getResponseBody()) {
            output.write(gegevens);
        }
    }
}