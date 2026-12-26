import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Grafisch onderdeel voor het visualiseren van spanningsmetingen.
 * Toont maximaal de laatste 100 spanningsmetingen in een lijngrafiek
 * met een spanningsbereik van 0 tot 3,3 volt.
 */
public class SpanningsGrafiek extends JPanel {

    // Lijst waarin de spanningswaarden worden bijgehouden.
    private final List<Float> spanningen =
        new ArrayList<>();

    // Constructor configureert de achtergrond en voorkeursafmetingen.
    public SpanningsGrafiek() {

        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(700, 300));
    }

    // Vernieuwt de grafiek met de beschikbare meetgegevens.
    public void vernieuwGrafiek(List<Meting> metingen) {

        // Verwijder de eerder geladen spanningswaarden.
        spanningen.clear();

        // Selecteer uitsluitend spanningsmetingen uit de meetlijst.
        for (Meting meting : metingen) {

            if (meting instanceof SpanningsMeting spanning) {

                spanningen.add(spanning.getSpanning());
            }
        }

        // Vraag Swing om de grafiek opnieuw te tekenen.
        repaint();
    }

    // Tekent de grafiek, assen, rasterlijnen en meetpunten.
    @Override
    protected void paintComponent(Graphics g) {

        // Laat Swing eerst de achtergrond tekenen.
        super.paintComponent(g);

        // Maak een kopie van de grafische context.
        Graphics2D g2 = (Graphics2D) g.create();

        try {

            // Gebruik antialiasing voor vloeiende lijnen en meetpunten.
            g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
            );

            // Definieer de marges rondom het grafiekgebied.
            int links = 65;
            int rechts = 25;
            int boven = 40;
            int onder = 45;

            // Bereken de beschikbare ruimte voor de grafiek.
            int breedte = getWidth() - links - rechts;
            int hoogte = getHeight() - boven - onder;

            // Stop met tekenen als er onvoldoende ruimte beschikbaar is.
            if (breedte <= 0 || hoogte <= 0) {
                return;
            }

            // Configureer en teken de titel van de grafiek.
            g2.setColor(Color.BLACK);
            g2.setFont(new Font("Arial", Font.BOLD, 16));

            g2.drawString("Spanningsverloop (V)", links, 23);

            g2.setFont(new Font("Arial", Font.PLAIN, 12));

            // Teken horizontale rasterlijnen van 0 tot 3,3 volt.
            // Iedere rasterlijn vertegenwoordigt een stap van 0,55 volt.
            for (int i = 0; i <= 6; i++) {

                float waarde = i * 0.55f;

                // Converteer de spanningswaarde naar een verticale pixelpositie.
                int y = boven + hoogte
                    - Math.round(waarde / 3.3f * hoogte);

                g2.setColor(new Color(220, 220, 220));

                g2.drawLine(
                    links, y, links + breedte, y
                );

                // Toon de spanningswaarde naast de rasterlijn.
                g2.setColor(Color.DARK_GRAY);

                g2.drawString(
                    String.format("%.2f V", waarde),
                    10, y + 4
                );
            }

            // Teken de verticale spanningsas en horizontale meetnummeras.
            g2.setColor(Color.BLACK);

            g2.drawLine(
                links, boven, links, boven + hoogte
            );

            g2.drawLine(
                links, boven + hoogte,
                links + breedte, boven + hoogte
            );

            // Plaats het bijschrift onder de horizontale as.
            g2.drawString(
                "Meetnummer",
                links + breedte / 2 - 35,
                getHeight() - 10
            );

            // Toon een melding wanneer nog geen meetgegevens beschikbaar zijn.
            if (spanningen.isEmpty()) {

                g2.drawString(
                    "Wachten op meetgegevens...",
                    links + 20,
                    boven + hoogte / 2
                );

                return;
            }

            // Toon maximaal de laatste 100 spanningsmetingen.
            int begin = Math.max(0, spanningen.size() - 100);
            int aantal = spanningen.size() - begin;

            // Bewaar de positie van het vorige meetpunt.
            int vorigeX = 0;
            int vorigeY = 0;

            // Doorloop alle spanningsmetingen die worden weergegeven.
            for (int i = 0; i < aantal; i++) {

                float spanning = spanningen.get(begin + i);

                // Verdeel de meetpunten gelijkmatig over de horizontale as.
                // Plaats een enkele meting in het midden van de grafiek.
                int x = aantal == 1
                    ? links + breedte / 2
                    : links + Math.round(
                        (float) i / (aantal - 1) * breedte
                    );

                // Schaal de spanning naar de verticale pixelpositie.
                int y = boven + hoogte
                    - Math.round(spanning / 3.3f * hoogte);

                // Stel de kleur en lijndikte van de grafiek in.
                g2.setColor(new Color(0, 130, 80));
                g2.setStroke(new BasicStroke(2.5f));

                // Verbind het huidige meetpunt met het vorige meetpunt.
                if (i > 0) {

                    g2.drawLine(
                        vorigeX, vorigeY, x, y
                    );
                }

                // Teken een cirkel op de positie van het meetpunt.
                g2.fillOval(x - 4, y - 4, 8, 8);

                // Toon alle meetnummers bij maximaal tien metingen.
                // Toon anders alleen het eerste en laatste meetnummer
                // om overlappende tekst te voorkomen.
                if (aantal <= 10
                        || i == 0
                        || i == aantal - 1) {

                    g2.setColor(Color.DARK_GRAY);

                    g2.drawString(
                        String.valueOf(begin + i + 1),
                        x - 4,
                        boven + hoogte + 17
                    );
                }

                // Bewaar de huidige positie voor de volgende verbindingslijn.
                vorigeX = x;
                vorigeY = y;
            }

        } finally {

            // Geef de grafische context altijd vrij, ook bij vroegtijdig stoppen.
            g2.dispose();
        }
    }
}