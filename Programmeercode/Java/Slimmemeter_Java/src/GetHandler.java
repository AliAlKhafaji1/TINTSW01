import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;
import java.util.List;

public class GetHandler extends RequestHandler {

    private final List<Meting> metingen;

    public GetHandler(List<Meting> metingen) {
        this.metingen = metingen;
    }

    @Override
    public void handle(HttpExchange exchange)
            throws IOException {

        if (!exchange.getRequestMethod().equals("GET")) {
            verstuurAntwoord(exchange, 405,
                "Methode niet toegestaan");
            return;
        }

        StringBuilder antwoord = new StringBuilder();

        synchronized (metingen) {
            for (Meting meting : metingen) {
                antwoord.append(meting.getTijdstip())
                        .append(" | ")
                        .append(meting.getWaarde())
                        .append("\n");
            }
        }

        verstuurAntwoord(exchange, 200,
            antwoord.toString());
    }
}