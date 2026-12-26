import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Beheert de SQLite-database van de Slimmemeter-applicatie.
 * Verzorgt het aanmaken van de database, het opslaan
 * van metingen en het ophalen van de meetgeschiedenis.
 */
public class DatabaseManager {

    // JDBC-verbindingsadres van het SQLite-databasebestand.
    private static final String DATABASE_URL =
        "jdbc:sqlite:slimmemeter.db";

    // Constructor initialiseert de database.
    public DatabaseManager() throws SQLException {
        initialiseerDatabase();
    }

    // Maakt een verbinding met de SQLite-database.
    private Connection verbind() throws SQLException {
        return DriverManager.getConnection(DATABASE_URL);
    }

    // Maakt de tabel metingen aan als deze nog niet bestaat.
    private void initialiseerDatabase()
            throws SQLException {

        // Definieer de tabelstructuur en de benodigde gegevenstypen.
        String sql = """
            CREATE TABLE IF NOT EXISTS metingen (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                tijdstip TEXT NOT NULL,
                spanning REAL NOT NULL,
                weerstand REAL NOT NULL,
                detectie INTEGER NOT NULL
            )
            """;

        // Try-with-resources sluit de verbinding en het statement
        // automatisch na gebruik.
        try (Connection verbinding = verbind();
             Statement statement =
                 verbinding.createStatement()) {

            // Voer de SQL-opdracht uit.
            statement.execute(sql);

            System.out.println(
                "SQLite-database gereed!"
            );
        }
    }

    // Slaat een spanningsmeting en detectiemeting samen op.
    public void slaMetingOp(
            SpanningsMeting spanning,
            DetectieMeting detectie)
            throws SQLException {

        // Gebruik parameters voor het veilig invoegen van meetgegevens.
        String sql = """
            INSERT INTO metingen
            (tijdstip, spanning, weerstand, detectie)
            VALUES (?, ?, ?, ?)
            """;

        try (Connection verbinding = verbind();
             PreparedStatement statement =
                 verbinding.prepareStatement(sql)) {

            // Sla het tijdstip van de spanningsmeting op als tekst.
            statement.setString(
                1, spanning.getTijdstip().toString()
            );

            // Sla de gemeten spanning in volt op.
            statement.setFloat(
                2, spanning.getSpanning()
            );

            // Sla de berekende weerstand in ohm op.
            statement.setDouble(
                3, spanning.getWeerstand()
            );

            // Zet de boolean om naar een geheel getal.
            // 1 betekent gedetecteerd, 0 betekent niet gedetecteerd.
            statement.setInt(
                4, detectie.isDetectie() ? 1 : 0
            );

            // Voer de INSERT-opdracht uit.
            statement.executeUpdate();

            System.out.println(
                "Meting opgeslagen in SQLite!"
            );
        }
    }

    // Haalt alle opgeslagen metingen uit de database op.
    public List<Meting> haalMetingenOp()
            throws SQLException {

        // Lijst waarin verschillende soorten metingen worden verzameld.
        List<Meting> metingen = new ArrayList<>();

        // Haal de meetgegevens op in volgorde van invoegen.
        String sql = """
            SELECT tijdstip, spanning, weerstand, detectie
            FROM metingen
            ORDER BY id ASC
            """;

        try (Connection verbinding = verbind();
             PreparedStatement statement =
                 verbinding.prepareStatement(sql);
             ResultSet resultaat =
                 statement.executeQuery()) {

            // Verwerk iedere opgeslagen rij uit de database.
            while (resultaat.next()) {

                // Converteer het opgeslagen tijdstip naar LocalDateTime.
                LocalDateTime tijdstip =
                    LocalDateTime.parse(
                        resultaat.getString("tijdstip")
                    );

                // Lees de opgeslagen spanning en weerstand uit.
                float spanning =
                    resultaat.getFloat("spanning");

                double weerstand =
                    resultaat.getDouble("weerstand");

                // Converteer de opgeslagen detectiewaarde naar boolean.
                boolean detectie =
                    resultaat.getInt("detectie") == 1;

                // Herstel de oorspronkelijke spanningsmeting.
                metingen.add(
                    new SpanningsMeting(
                        tijdstip,
                        spanning,
                        weerstand
                    )
                );

                // Herstel de detectiemeting met hetzelfde tijdstip.
                metingen.add(
                    new DetectieMeting(
                        tijdstip,
                        detectie
                    )
                );
            }
        }

        // Toon hoeveel meetobjecten uit SQLite zijn opgehaald.
        System.out.println(
            metingen.size()
            + " meetwaarden opgehaald uit SQLite!"
        );

        // Geef de herstelde meetgeschiedenis terug aan de server.
        return metingen;
    }
}