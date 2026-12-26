import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * Grafische gebruikersinterface van de Slimmemeter-applicatie.
 * Toont de actuele spanning, detectiestatus, spanningsgrafiek
 * en meetgeschiedenis.
 */
public class SlimmemeterGUI extends JFrame {

    // Referentie naar de server voor het ophalen van meetgegevens.
    private final SlimmemeterServer server;

    // Labels voor de actuele meetwaarden en serverstatus.
    private final JLabel spanningLabel;
    private final JLabel detectieLabel;
    private final JLabel statusLabel;

    // Onderdelen voor de meetgeschiedenis en visualisatie.
    private final JTextArea geschiedenis;
    private final SpanningsGrafiek grafiek;

    // Timer voor het automatisch vernieuwen van het dashboard.
    private final Timer timer;

    // Constructor initialiseert de grafische gebruikersinterface.
    public SlimmemeterGUI(SlimmemeterServer server) {

        this.server = server;

        // Configureer het hoofdvenster.
        setTitle("Slimmemeterkast");
        setSize(900, 750);
        setMinimumSize(new Dimension(650, 550));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Maak de titel van het dashboard aan.
        JLabel titel = new JLabel(
            "Slimmemeter dashboard",
            SwingConstants.CENTER
        );

        titel.setFont(
            new Font("Arial", Font.BOLD, 24)
        );

        // Label voor het weergeven van de actuele spanning.
        spanningLabel = new JLabel(
            "-- V", SwingConstants.CENTER
        );

        spanningLabel.setFont(
            new Font("Arial", Font.BOLD, 48)
        );

        spanningLabel.setForeground(
            Color.GREEN.darker()
        );

        // Label voor het weergeven van de detectiestatus.
        detectieLabel = new JLabel(
            "Detectie: onbekend",
            SwingConstants.CENTER
        );

        detectieLabel.setFont(
            new Font("Arial", Font.BOLD, 20)
        );

        // Plaats de titel en meetwaarden onder elkaar.
        JPanel meetPaneel = new JPanel(
            new GridLayout(3, 1)
        );

        meetPaneel.add(titel);
        meetPaneel.add(spanningLabel);
        meetPaneel.add(detectieLabel);

        // Maak een niet-bewerkbaar tekstveld voor de meetgeschiedenis.
        geschiedenis = new JTextArea();
        geschiedenis.setEditable(false);

        geschiedenis.setFont(
            new Font("Monospaced", Font.PLAIN, 12)
        );

        // Voeg een scrollpaneel toe voor langere meetgeschiedenissen.
        JScrollPane geschiedenisPaneel =
            new JScrollPane(geschiedenis);

        geschiedenisPaneel.setBorder(
            BorderFactory.createTitledBorder(
                "Meetgeschiedenis"
            )
        );

        // Maak het grafiekonderdeel aan voor het spanningsverloop.
        grafiek = new SpanningsGrafiek();

        // Verdeel het middenpaneel tussen de grafiek en meetgeschiedenis.
        JSplitPane middenPaneel = new JSplitPane(
            JSplitPane.VERTICAL_SPLIT,
            grafiek,
            geschiedenisPaneel
        );

        // Verdeel extra ruimte bij het vergroten van het venster.
        middenPaneel.setResizeWeight(0.65);

        // Label voor de serverstatus en het aantal meetwaarden.
        statusLabel = new JLabel(
            "Server actief - wachten op meetgegevens",
            SwingConstants.CENTER
        );

        // Plaats de onderdelen in het hoofdvenster.
        add(meetPaneel, BorderLayout.NORTH);
        add(middenPaneel, BorderLayout.CENTER);
        add(statusLabel, BorderLayout.SOUTH);

        // Toon de beschikbare meetgegevens direct bij het opstarten.
        vernieuwMetingen();

        // Vernieuw het dashboard iedere seconde met een Swing Timer.
        timer = new Timer(
            1000, e -> vernieuwMetingen()
        );

        timer.start();
    }

    // Haalt de beschikbare meetgegevens op en vernieuwt het dashboard.
    private void vernieuwMetingen() {

        // Vraag een kopie van de meetlijst op bij de server.
        List<Meting> metingen = server.getMetingen();

        // Bouw de tekst voor de meetgeschiedenis op.
        StringBuilder tekst = new StringBuilder();

        // Doorloop alle beschikbare meetobjecten.
        for (Meting meting : metingen) {

            // Herken een spanningsmeting en vernieuw het spanningslabel.
            if (meting instanceof SpanningsMeting spanning) {

                spanningLabel.setText(
                    String.format(
                        "%.3f V",
                        spanning.getSpanning()
                    )
                );

            // Herken een detectiemeting en vernieuw het detectielabel.
            } else if (
                meting instanceof DetectieMeting detectie
            ) {

                detectieLabel.setText(
                    "Detectie: " + detectie.getWaarde()
                );
            }

            // Voeg het tijdstip en de meetwaarde toe aan de geschiedenis.
            // Polymorfisme zorgt voor de juiste tekst per type meting.
            tekst.append(meting.getTijdstip())
                 .append(" | ")
                 .append(meting.getWaarde())
                 .append("\n");
        }

        // Toon de volledige meetgeschiedenis in het tekstveld.
        geschiedenis.setText(tekst.toString());

        // Werk de spanningsgrafiek automatisch bij.
        grafiek.vernieuwGrafiek(metingen);

        // Toon het aantal beschikbare meetobjecten in de statusbalk.
        if (!metingen.isEmpty()) {

            statusLabel.setText(
                "Server actief | Meetwaarden: "
                + metingen.size()
            );
        }
    }
}