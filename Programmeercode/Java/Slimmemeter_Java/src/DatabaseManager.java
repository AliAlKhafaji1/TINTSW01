import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class DatabaseManager {

    private static final String DATABASE_URL =
        "jdbc:sqlite:slimmemeter.db";

    public DatabaseManager() throws SQLException {
        initialiseerDatabase();
    }

    private Connection verbind() throws SQLException {
        return DriverManager.getConnection(DATABASE_URL);
    }

    private void initialiseerDatabase()
            throws SQLException {

        String sql = """
            CREATE TABLE IF NOT EXISTS metingen (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                tijdstip TEXT NOT NULL,
                spanning REAL NOT NULL,
                weerstand REAL NOT NULL,
                detectie INTEGER NOT NULL
            )
            """;

        try (Connection verbinding = verbind();
             Statement statement =
                 verbinding.createStatement()) {

            statement.execute(sql);

            System.out.println(
                "SQLite-database gereed!"
            );
        }
    }

    public void slaMetingOp(
            SpanningsMeting spanning,
            DetectieMeting detectie)
            throws SQLException {

        String sql = """
            INSERT INTO metingen
            (tijdstip, spanning, weerstand, detectie)
            VALUES (?, ?, ?, ?)
            """;

        try (Connection verbinding = verbind();
             PreparedStatement statement =
                 verbinding.prepareStatement(sql)) {

            statement.setString(
                1, spanning.getTijdstip().toString()
            );

            statement.setFloat(
                2, spanning.getSpanning()
            );

            statement.setDouble(
                3, spanning.getWeerstand()
            );

            statement.setInt(
                4, detectie.isDetectie() ? 1 : 0
            );

            statement.executeUpdate();

            System.out.println(
                "Meting opgeslagen in SQLite!"
            );
        }
    }

    // Alle opgeslagen metingen ophalen.
    public List<Meting> haalMetingenOp()
            throws SQLException {

        List<Meting> metingen = new ArrayList<>();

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

            while (resultaat.next()) {

                LocalDateTime tijdstip =
                    LocalDateTime.parse(
                        resultaat.getString("tijdstip")
                    );

                float spanning =
                    resultaat.getFloat("spanning");

                double weerstand =
                    resultaat.getDouble("weerstand");

                boolean detectie =
                    resultaat.getInt("detectie") == 1;

                metingen.add(
                    new SpanningsMeting(
                        tijdstip,
                        spanning,
                        weerstand
                    )
                );

                metingen.add(
                    new DetectieMeting(
                        tijdstip,
                        detectie
                    )
                );
            }
        }

        System.out.println(
            metingen.size()
            + " meetwaarden opgehaald uit SQLite!"
        );

        return metingen;
    }
}