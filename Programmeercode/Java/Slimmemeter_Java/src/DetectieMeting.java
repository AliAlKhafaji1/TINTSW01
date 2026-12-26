import java.time.LocalDateTime;

/**
 * Vertegenwoordigt een detectiemeting van de IR-sensor.
 * Erft het tijdstip en de abstracte methode van de klasse Meting.
 */
public class DetectieMeting extends Meting {

    // Privaat attribuut voor encapsulatie.
    // True betekent gedetecteerd, false betekent niet gedetecteerd.
    private boolean detectie;

    // Constructor voor een nieuwe detectiemeting.
    public DetectieMeting(boolean detectie) {
        super();
        this.detectie = detectie;
    }

    // Constructor voor het herstellen van een opgeslagen detectiemeting.
    public DetectieMeting(
            LocalDateTime tijdstip,
            boolean detectie) {

        super(tijdstip);
        this.detectie = detectie;
    }

    // Getter: geeft de huidige detectiestatus terug.
    public boolean isDetectie() {
        return detectie;
    }

    // Setter: wijzigt de detectiestatus.
    public void setDetectie(boolean detectie) {
        this.detectie = detectie;
    }

    // Overschrijft de abstracte methode uit Meting.
    // Zet de boolean om naar leesbare tekst voor de gebruiker.
    @Override
    public String getWaarde() {

        return detectie
            ? "Gedetecteerd"
            : "Niet gedetecteerd";
    }
}