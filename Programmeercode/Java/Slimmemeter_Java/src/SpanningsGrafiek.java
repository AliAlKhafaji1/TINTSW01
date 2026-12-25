import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class SpanningsGrafiek extends JPanel {

    private final List<Float> spanningen =
        new ArrayList<>();

    public SpanningsGrafiek() {

        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(700, 300));
    }

    public void vernieuwGrafiek(List<Meting> metingen) {

        spanningen.clear();

        for (Meting meting : metingen) {

            if (meting instanceof SpanningsMeting spanning) {

                spanningen.add(spanning.getSpanning());
            }
        }

        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();

        try {

            g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
            );

            int links = 65;
            int rechts = 25;
            int boven = 40;
            int onder = 45;

            int breedte = getWidth() - links - rechts;
            int hoogte = getHeight() - boven - onder;

            if (breedte <= 0 || hoogte <= 0) {
                return;
            }

            g2.setColor(Color.BLACK);
            g2.setFont(new Font("Arial", Font.BOLD, 16));

            g2.drawString("Spanningsverloop (V)", links, 23);

            g2.setFont(new Font("Arial", Font.PLAIN, 12));

            // Horizontale rasterlijnen en spanningsas.
            for (int i = 0; i <= 6; i++) {

                float waarde = i * 0.55f;

                int y = boven + hoogte
                    - Math.round(waarde / 3.3f * hoogte);

                g2.setColor(new Color(220, 220, 220));

                g2.drawLine(
                    links, y, links + breedte, y
                );

                g2.setColor(Color.DARK_GRAY);

                g2.drawString(
                    String.format("%.2f V", waarde),
                    10, y + 4
                );
            }

            // Assen tekenen.
            g2.setColor(Color.BLACK);

            g2.drawLine(
                links, boven, links, boven + hoogte
            );

            g2.drawLine(
                links, boven + hoogte,
                links + breedte, boven + hoogte
            );

            g2.drawString(
                "Meetnummer",
                links + breedte / 2 - 35,
                getHeight() - 10
            );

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

            int vorigeX = 0;
            int vorigeY = 0;

            for (int i = 0; i < aantal; i++) {

                float spanning = spanningen.get(begin + i);

                int x = aantal == 1
                    ? links + breedte / 2
                    : links + Math.round(
                        (float) i / (aantal - 1) * breedte
                    );

                int y = boven + hoogte
                    - Math.round(spanning / 3.3f * hoogte);

                g2.setColor(new Color(0, 130, 80));
                g2.setStroke(new BasicStroke(2.5f));

                if (i > 0) {

                    g2.drawLine(
                        vorigeX, vorigeY, x, y
                    );
                }

                g2.fillOval(x - 4, y - 4, 8, 8);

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

                vorigeX = x;
                vorigeY = y;
            }

        } finally {
            g2.dispose();
        }
    }
}