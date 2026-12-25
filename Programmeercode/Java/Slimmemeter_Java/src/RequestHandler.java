import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public abstract class RequestHandler implements HttpHandler {

    protected void verstuurAntwoord(
            HttpExchange exchange,
            int statusCode,
            String antwoord) throws IOException {

        byte[] gegevens = antwoord.getBytes(
            StandardCharsets.UTF_8
        );

        exchange.getResponseHeaders().set(
            "Content-Type",
            "text/plain; charset=UTF-8"
        );

        exchange.sendResponseHeaders(
            statusCode, gegevens.length
        );

        try (var output = exchange.getResponseBody()) {
            output.write(gegevens);
        }
    }
}