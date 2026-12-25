import javax.swing.*;
import java.awt.*;
import java.util.List;

public class SlimmemeterGUI extends JFrame {

    private final SlimmemeterServer server;

    private final JLabel spanningLabel;
    private final JLabel detectieLabel;
    private final JLabel statusLabel;

    private final JTextArea geschiedenis;
    private final SpanningsGrafiek grafiek;
    private final Timer timer;

    public SlimmemeterGUI(SlimmemeterServer server) {

        this.server = server;

        setTitle("Slimmemeterkast");
        setSize(900, 750);
        setMinimumSize(new Dimension(650, 550));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel titel = new JLabel(
            "Slimmemeter dashboard",
            SwingConstants.CENTER
        );

        titel.setFont(
            new Font("Arial", Font.BOLD, 24)
        );

        spanningLabel = new JLabel(
            "-- V", SwingConstants.CENTER
        );

        spanningLabel.setFont(
            new Font("Arial", Font.BOLD, 48)
        );

        spanningLabel.setForeground(
            Color.GREEN.darker()
        );

        detectieLabel = new JLabel(
            "Detectie: onbekend",
            SwingConstants.CENTER
        );

        detectieLabel.setFont(
            new Font("Arial", Font.BOLD, 20)
        );

        JPanel meetPaneel = new JPanel(
            new GridLayout(3, 1)
        );

        meetPaneel.add(titel);
        meetPaneel.add(spanningLabel);
        meetPaneel.add(detectieLabel);

        // Meetgeschiedenis.
        geschiedenis = new JTextArea();
        geschiedenis.setEditable(false);

        geschiedenis.setFont(
            new Font("Monospaced", Font.PLAIN, 12)
        );

        JScrollPane geschiedenisPaneel =
            new JScrollPane(geschiedenis);

        geschiedenisPaneel.setBorder(
            BorderFactory.createTitledBorder(
                "Meetgeschiedenis"
            )
        );

        // Spanningsgrafiek.
        grafiek = new SpanningsGrafiek();

        JSplitPane middenPaneel = new JSplitPane(
            JSplitPane.VERTICAL_SPLIT,
            grafiek,
            geschiedenisPaneel
        );

        middenPaneel.setResizeWeight(0.65);

        statusLabel = new JLabel(
            "Server actief - wachten op meetgegevens",
            SwingConstants.CENTER
        );

        add(meetPaneel, BorderLayout.NORTH);
        add(middenPaneel, BorderLayout.CENTER);
        add(statusLabel, BorderLayout.SOUTH);

        // Opgeslagen meetgegevens direct tonen.
        vernieuwMetingen();

        // Dashboard iedere seconde vernieuwen.
        timer = new Timer(
            1000, e -> vernieuwMetingen()
        );

        timer.start();
    }

    private void vernieuwMetingen() {

        List<Meting> metingen = server.getMetingen();

        StringBuilder tekst = new StringBuilder();

        for (Meting meting : metingen) {

            if (meting instanceof SpanningsMeting spanning) {

                spanningLabel.setText(
                    String.format(
                        "%.3f V",
                        spanning.getSpanning()
                    )
                );

            } else if (
                meting instanceof DetectieMeting detectie
            ) {

                detectieLabel.setText(
                    "Detectie: " + detectie.getWaarde()
                );
            }

            tekst.append(meting.getTijdstip())
                 .append(" | ")
                 .append(meting.getWaarde())
                 .append("\n");
        }

        geschiedenis.setText(tekst.toString());

        // Grafiek automatisch bijwerken.
        grafiek.vernieuwGrafiek(metingen);

        if (!metingen.isEmpty()) {

            statusLabel.setText(
                "Server actief | Meetwaarden: "
                + metingen.size()
            );
        }
    }
}