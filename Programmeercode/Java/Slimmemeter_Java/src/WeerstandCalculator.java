/**
 * Hulpprogramma voor het berekenen van de weerstand
 * op basis van de gemeten spanning van een lineaire potentiometer.
 */
public class WeerstandCalculator {

    // Constante voedingsspanning in volt.
    private static final double VOEDINGSSPANNING = 3.3;

    // Nominale totale weerstand van de potentiometer in ohm (10 kOhm).
    private static final double TOTALE_WEERSTAND = 10000.0;

    // Berekent de weerstand tussen de loper en GND in ohm.
    public static double berekenWeerstand(float spanning) {

        // Controleer of de spanning geldig is en binnen 0 tot 3,3 V ligt.
        if (!Float.isFinite(spanning)
                || spanning < 0
                || spanning > 3.3f) {

            throw new IllegalArgumentException(
                "Ongeldige spanning"
            );
        }

        // Bereken de weerstand met de formule:
        // R = (gemeten spanning / voedingsspanning) * totale weerstand.
        // Math.min voorkomt dat het resultaat boven 10000 ohm uitkomt.
        return Math.min(TOTALE_WEERSTAND,
            (spanning / VOEDINGSSPANNING)
            * TOTALE_WEERSTAND);
    }
}