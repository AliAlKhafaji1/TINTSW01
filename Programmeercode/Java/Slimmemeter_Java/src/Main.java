import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        try {

            DatabaseManager database =
                new DatabaseManager();

            SlimmemeterServer server =
                new SlimmemeterServer(8080, database);

            server.start();

            Runtime.getRuntime().addShutdownHook(
                new Thread(server::stop)
            );

            SwingUtilities.invokeLater(() -> {

                SlimmemeterGUI gui =
                    new SlimmemeterGUI(server);

                gui.setVisible(true);
            });

        } catch (Exception e) {

            System.err.println(
                "Applicatie starten mislukt: "
                + e.getMessage()
            );

            e.printStackTrace();
        }
    }
}