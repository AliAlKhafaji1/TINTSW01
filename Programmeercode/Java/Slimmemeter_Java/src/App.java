
public class App {
    public static void main(String[] args) {

        float[] metingen = {
            0.000f,
            0.865f,
            1.581f,
            2.742f,
            3.300f
        };

        System.out.println("Slimmemeterkast");
        System.out.println("----------------");

        for (int i = 0; i < metingen.length; i++) {

            float spanning = metingen[i];

            System.out.printf(
                "Meting %d: %.3f V%n",
                i + 1, spanning
            );

            if (spanning >= 0 && spanning <= 3.3f) {
                System.out.println("Geldige spanning");
            } else {
                System.out.println("Ongeldige spanning");
            }
        }
    }
}
