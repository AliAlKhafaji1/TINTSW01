import java.time.LocalDateTime;

/**
 * Abstracte basisklasse voor alle soorten metingen.
 * Iedere meting bevat een tijdstip en een meetwaarde.
 */
public abstract class Meting {

    // Het tijdstip van de meting kan niet worden gewijzigd.
    private final LocalDateTime tijdstip;

    // Constructor voor een nieuwe meting met het huidige tijdstip.
    public Meting() {
        this(LocalDateTime.now());
    }

    // Constructor voor een meting met een bestaand tijdstip.
    // Wordt gebruikt bij het ophalen van opgeslagen metingen.
    public Meting(LocalDateTime tijdstip) {
        this.tijdstip = tijdstip;
    }

    // Geeft het tijdstip van de meting terug.
    public LocalDateTime getTijdstip() {
        return tijdstip;
    }

    // Abstracte methode die door iedere subklasse wordt geïmplementeerd.
    // Hiermee wordt polymorfisme toegepast.
    public abstract String getWaarde();
}