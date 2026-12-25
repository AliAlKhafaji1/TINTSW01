import java.time.LocalDateTime;

public abstract class Meting {

    private final LocalDateTime tijdstip;

    public Meting() {
        this(LocalDateTime.now());
    }

    public Meting(LocalDateTime tijdstip) {
        this.tijdstip = tijdstip;
    }

    public LocalDateTime getTijdstip() {
        return tijdstip;
    }

    public abstract String getWaarde();
}