/**
 * Unit tests voor de klasse SpanningsMeting.
 * Controleert of geldige spanningen worden opgeslagen
 * en ongeldige spanningen worden geweigerd.
 */
public class SpanningsMetingTest {

    public static void main(String[] args) {

        // Test een normale spanning en beide grenswaarden.
        testGeldigeSpanning(1.65f);
        testGeldigeSpanning(0.0f);
        testGeldigeSpanning(3.3f);

        // Test spanningen buiten het toegestane bereik.
        testOngeldigeSpanning(-1.0f);
        testOngeldigeSpanning(4.0f);

        // Test speciale ongeldige float-waarden.
        testOngeldigeSpanning(Float.NaN);
        testOngeldigeSpanning(Float.POSITIVE_INFINITY);
    }

    // Controleert of een geldige spanning correct wordt opgeslagen.
    private static void testGeldigeSpanning(float spanning) {

        try {

            // Maak een nieuw spanningsmeting-object aan.
            SpanningsMeting meting =
                new SpanningsMeting(spanning);

            // Vergelijk de opgeslagen spanning met de ingevoerde spanning.
            boolean geslaagd =
                meting.getSpanning() == spanning;

            // Toon het resultaat van de test.
            System.out.println(
                (geslaagd ? "PASS" : "FAIL")
                + " | Geldige spanning: " + spanning
            );

        } catch (IllegalArgumentException e) {

            // De test mislukt wanneer een geldige spanning wordt geweigerd.
            System.out.println(
                "FAIL | Geldige spanning geweigerd: " + spanning
            );
        }
    }

    // Controleert of ongeldige spanningen worden geweigerd.
    private static void testOngeldigeSpanning(float spanning) {

        try {

            // Probeer een object met een ongeldige spanning aan te maken.
            new SpanningsMeting(spanning);

            // De test mislukt wanneer het object wordt aangemaakt.
            System.out.println(
                "FAIL | Ongeldige spanning geaccepteerd: "
                + spanning
            );

        } catch (IllegalArgumentException e) {

            // De test slaagt wanneer de constructor een exception geeft.
            System.out.println(
                "PASS | Ongeldige spanning geweigerd: "
                + spanning
            );
        }
    }
}