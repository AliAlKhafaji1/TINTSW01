public class WeerstandCalculator {

    private static final double VOEDINGSSPANNING = 3.3;
    private static final double TOTALE_WEERSTAND = 10000.0;

    public static double berekenWeerstand(float spanning) {

        if (!Float.isFinite(spanning)
                || spanning < 0
                || spanning > 3.3f) {

            throw new IllegalArgumentException(
                "Ongeldige spanning"
            );
        }

        return Math.min(TOTALE_WEERSTAND,
            (spanning / VOEDINGSSPANNING)
            * TOTALE_WEERSTAND);
    }
}