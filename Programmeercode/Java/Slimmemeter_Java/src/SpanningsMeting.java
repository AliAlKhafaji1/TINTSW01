import java.time.LocalDateTime;

/**
 * Vertegenwoordigt een spanningsmeting met de bijbehorende weerstand.
 * Erft het tijdstip en de abstracte methode van de klasse Meting.
 */
public class SpanningsMeting extends Meting {

    // Private attributen voor encapsulatie.
    private float spanning;
    private double weerstand;

    // Constructor voor een nieuwe spanningsmeting.
    public SpanningsMeting(float spanning) {
        super();
        setSpanning(spanning);
    }

    // Constructor voor het herstellen van een opgeslagen meting.
    public SpanningsMeting(
            LocalDateTime tijdstip,
            float spanning,
            double weerstand) {

        super(tijdstip);
        setSpanning(spanning);

        // Herstel de eerder opgeslagen weerstandswaarde.
        this.weerstand = weerstand;
    }

    // Geeft de gemeten spanning in volt terug.
    public float getSpanning() {
        return spanning;
    }

    // Wijzigt de spanning en berekent de bijbehorende weerstand.
    public void setSpanning(float spanning) {

        // Controleer of de spanning geldig is en binnen 0 tot 3,3 V ligt.
        if (!Float.isFinite(spanning)
                || spanning < 0
                || spanning > 3.3f) {

            throw new IllegalArgumentException(
                "Ongeldige spanning"
            );
        }

        // Sla de gevalideerde spanning op.
        this.spanning = spanning;

        // Bereken de weerstand op basis van de spanning.
        this.weerstand =
            WeerstandCalculator.berekenWeerstand(spanning);
    }

    // Geeft de berekende of opgeslagen weerstand in ohm terug.
    public double getWeerstand() {
        return weerstand;
    }

    // Overschrijft de abstracte methode uit Meting.
    // Geeft de spanning en weerstand als geformatteerde tekst terug.
    @Override
    public String getWaarde() {

        return String.format(
            "%.3f V | %.2f Ohm",
            spanning,
            getWeerstand()
        );
    }
}