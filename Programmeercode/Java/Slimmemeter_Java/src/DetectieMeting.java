import java.time.LocalDateTime;

public class DetectieMeting extends Meting {

    private boolean detectie;

    public DetectieMeting(boolean detectie) {
        super();
        this.detectie = detectie;
    }

    public DetectieMeting(
            LocalDateTime tijdstip,
            boolean detectie) {

        super(tijdstip);
        this.detectie = detectie;
    }

    public boolean isDetectie() {
        return detectie;
    }

    public void setDetectie(boolean detectie) {
        this.detectie = detectie;
    }

    @Override
    public String getWaarde() {

        return detectie
            ? "Gedetecteerd"
            : "Niet gedetecteerd";
    }
}