/**
 * Unit tests voor de weerstandsberekening.
 * Controleert geldige en ongeldige spanningswaarden.
 */
public class WeerstandCalculatorTest {

    public static void main(String[] args) {

        // Test geldige spanningen met de verwachte weerstand.
        testWeerstand(0.0f, 0.0);
        testWeerstand(0.825f, 2500.0);
        testWeerstand(1.65f, 5000.0);
        testWeerstand(2.475f, 7500.0);
        testWeerstand(3.3f, 10000.0);

        // Test of ongeldige spanningen worden geweigerd.
        testOngeldigeSpanning(-1.0f);
        testOngeldigeSpanning(4.0f);
    }

    // Vergelijkt de berekende weerstand met de verwachte weerstand.
    private static void testWeerstand(
            float spanning, double verwacht) {

        // Voer de weerstandsberekening uit.
        double resultaat =
            WeerstandCalculator.berekenWeerstand(spanning);

        // Sta een kleine afrondingsafwijking van minder dan 0,01 ohm toe.
        boolean geslaagd =
            Math.abs(resultaat - verwacht) < 0.01;

        // Toon PASS of FAIL met de verwachte en berekende waarde.
        System.out.printf(
            "%s | %.3f V | Verwacht: %.2f Ohm | Resultaat: %.2f Ohm%n",
            geslaagd ? "PASS" : "FAIL",
            spanning,
            verwacht,
            resultaat
        );
    }

    // Controleert of een ongeldige spanning een exception veroorzaakt.
    private static void testOngeldigeSpanning(float spanning) {

        try {

            // Probeer een ongeldige spanning te verwerken.
            WeerstandCalculator.berekenWeerstand(spanning);

            // De test mislukt wanneer de spanning wordt geaccepteerd.
            System.out.println(
                "FAIL | Ongeldige spanning: " + spanning
            );

        } catch (IllegalArgumentException e) {

            // De test slaagt wanneer de spanning wordt geweigerd.
            System.out.println(
                "PASS | Ongeldige spanning geweigerd: " + spanning
            );
        }
    }
}