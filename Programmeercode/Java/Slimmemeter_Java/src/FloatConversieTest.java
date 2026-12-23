public class FloatConversieTest {

    public static void main(String[] args) {

        String regel = "Spanning: 2.468 V";

        if (regel.startsWith("Spanning:")) {

            String waarde = regel
                .replace("Spanning:", "")
                .replace("V", "")
                .trim();

            float spanning = Float.parseFloat(waarde);

            System.out.println("Originele tekst: " + regel);

            System.out.println("Float: " + spanning);

            System.out.println("Verdubbeld: " + (spanning * 2));
        }
    }
}