import javax.swing.SwingUtilities;

/**
 * Startpunt van de Slimmemeter-applicatie.
 * Initialiseert de database, HTTP-server en grafische interface.
 */
public class Main {

    public static void main(String[] args) {

        try {

            // Initialiseer de SQLite-database.
            DatabaseManager database =
                new DatabaseManager();

            // Maak de HTTP-server aan op poort 8080.
            SlimmemeterServer server =
                new SlimmemeterServer(8080, database);

            // Start de HTTP-server.
            server.start();

            // Stop de server netjes wanneer de applicatie afsluit.
            Runtime.getRuntime().addShutdownHook(
                new Thread(server::stop)
            );

            // Start de grafische interface op de Swing-thread.
            SwingUtilities.invokeLater(() -> {

                // Maak het dashboard aan met toegang tot de server.
                SlimmemeterGUI gui =
                    new SlimmemeterGUI(server);

                // Maak het dashboard zichtbaar.
                gui.setVisible(true);
            });

        } catch (Exception e) {

            // Toon een foutmelding als het opstarten mislukt.
            System.err.println(
                "Applicatie starten mislukt: "
                + e.getMessage()
            );

            // Toon technische foutinformatie voor foutopsporing.
            e.printStackTrace();
        }
    }
}

//open het problems-paneel met Ctrl + Shift + M