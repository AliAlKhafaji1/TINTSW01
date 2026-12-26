/**
 * Unit tests voor de klasse DetectieMeting.
 * Controleert de constructor, getter, setter
 * en de tekstuele weergave van de detectiestatus.
 */
public class DetectieMetingTest {

    public static void main(String[] args) {

        // Test beide mogelijke detectiewaarden.
        testDetectie(true, "Gedetecteerd");
        testDetectie(false, "Niet gedetecteerd");

        // Test het wijzigen van de detectiestatus.
        testSetter();
    }

    // Controleert de constructor, getter en tekstuele meetwaarde.
    private static void testDetectie(
            boolean detectie, String verwacht) {

        // Maak een nieuw detectiemeting-object aan.
        DetectieMeting meting =
            new DetectieMeting(detectie);

        // Controleer of de getter de juiste boolean teruggeeft.
        boolean getterCorrect =
            meting.isDetectie() == detectie;

        // Controleer of getWaarde() de juiste tekst teruggeeft.
        boolean tekstCorrect =
            meting.getWaarde().equals(verwacht);

        // De test slaagt wanneer beide controles correct zijn.
        boolean geslaagd =
            getterCorrect && tekstCorrect;

        // Toon het testresultaat in de terminal.
        System.out.println(
            (geslaagd ? "PASS" : "FAIL")
            + " | Detectie: " + detectie
            + " | Resultaat: " + meting.getWaarde()
        );
    }

    // Controleert of de setter de detectiestatus kan wijzigen.
    private static void testSetter() {

        // Maak een meting aan met detectiestatus false.
        DetectieMeting meting =
            new DetectieMeting(false);

        // Wijzig de detectiestatus naar true.
        meting.setDetectie(true);

        // Controleer of de wijziging correct is verwerkt.
        boolean eersteControle =
            meting.isDetectie()
            && meting.getWaarde().equals("Gedetecteerd");

        // Wijzig de detectiestatus terug naar false.
        meting.setDetectie(false);

        // Controleer opnieuw de opgeslagen waarde en tekst.
        boolean tweedeControle =
            !meting.isDetectie()
            && meting.getWaarde().equals("Niet gedetecteerd");

        // De settertest slaagt wanneer beide wijzigingen correct zijn.
        boolean geslaagd =
            eersteControle && tweedeControle;

        // Toon het resultaat van de settertest.
        System.out.println(
            (geslaagd ? "PASS" : "FAIL")
            + " | Setter detectiestatus"
        );
    }
}