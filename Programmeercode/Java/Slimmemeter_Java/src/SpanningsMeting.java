import java.time.LocalDateTime;

public class SpanningsMeting extends Meting {

    private float spanning;
    private double weerstand;

    public SpanningsMeting(float spanning) {
        super();
        setSpanning(spanning);
    }

    public SpanningsMeting(
            LocalDateTime tijdstip,
            float spanning,
            double weerstand) {

        super(tijdstip);
        setSpanning(spanning);
        this.weerstand = weerstand;
    }

    public float getSpanning() {
        return spanning;
    }

    public void setSpanning(float spanning) {

        if (!Float.isFinite(spanning)
                || spanning < 0
                || spanning > 3.3f) {

            throw new IllegalArgumentException(
                "Ongeldige spanning"
            );
        }

        this.spanning = spanning;

        this.weerstand =
            WeerstandCalculator.berekenWeerstand(spanning);
    }

    public double getWeerstand() {
        return weerstand;
    }

    @Override
    public String getWaarde() {

        return String.format(
            "%.3f V | %.2f Ohm",
            spanning,
            getWeerstand()
        );
    }
}