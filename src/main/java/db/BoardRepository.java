package db;

import model.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Saves and loads boards in a local SQLite database. Two tables: boards
 * (name and size) and vehicles (one row per vehicle, linked by board_id).
 */
public class BoardRepository {
    private final String url;

    /**
     * Opens (and creates if needed) the database file.
     *
     * @param dbPath path of the SQLite file
     */
    public BoardRepository(String dbPath) {
        this.url = "jdbc:sqlite:" + dbPath;
        init();
    }

    /**
     * Opens a new connection to the database.
     *
     * @return an open connection
     * @throws SQLException if the connection fails
     */
    private Connection connect() throws SQLException {
        return DriverManager.getConnection(url);
    }

    /** Creates the tables if they do not exist yet. */
    private void init() {
        try (Connection c = connect(); Statement s = c.createStatement()) {
            s.execute("CREATE TABLE IF NOT EXISTS boards ("
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + "name TEXT UNIQUE NOT NULL, "
                    + "num_rows INT NOT NULL, num_cols INT NOT NULL)");
            s.execute("CREATE TABLE IF NOT EXISTS vehicles ("
                    + "board_id INT NOT NULL, vehicle_id TEXT NOT NULL, "
                    + "row_idx INT, col_idx INT, length INT, "
                    + "orientation TEXT, is_hero INT, owner TEXT)");
        } catch (SQLException e) {
            throw new RuntimeException("DB init failed: " + e.getMessage(), e);
        }
    }

    /**
     * Saves a board under a name, replacing any board with the same name.
     * Everything is written in one transaction.
     *
     * @param name  the name to save under
     * @param board the board to save
     * @throws SQLException if the database operation fails
     */
    public void save(String name, Board board) throws SQLException {
        try (Connection c = connect()) {
            c.setAutoCommit(false);
            try {
                delete(c, name);

                int boardId;
                try (PreparedStatement ps = c.prepareStatement(
                        "INSERT INTO boards(name, num_rows, num_cols) VALUES (?,?,?)",
                        Statement.RETURN_GENERATED_KEYS)) {
                    ps.setString(1, name);
                    ps.setInt(2, board.getRows());
                    ps.setInt(3, board.getCols());
                    ps.executeUpdate();
                    try (ResultSet keys = ps.getGeneratedKeys()) {
                        keys.next();
                        boardId = keys.getInt(1);
                    }
                }

                try (PreparedStatement ps = c.prepareStatement(
                        "INSERT INTO vehicles VALUES (?,?,?,?,?,?,?,?)")) {
                    for (Vehicle v : board.getVehicles()) {
                        ps.setInt(1, boardId);
                        ps.setString(2, v.getId());
                        ps.setInt(3, v.getRow());
                        ps.setInt(4, v.getCol());
                        ps.setInt(5, v.getLength());
                        ps.setString(6, v.getOrientation().name());
                        ps.setInt(7, v.isHero() ? 1 : 0);
                        ps.setString(8, v.getOwner());
                        ps.addBatch();
                    }
                    ps.executeBatch();
                }
                c.commit();
            } catch (SQLException e) {
                c.rollback();
                throw e;
            }
        }
    }

    /**
     * Loads a saved board by name.
     *
     * @param name the name it was saved under
     * @return the rebuilt board
     * @throws SQLException             if the database operation fails
     * @throws IllegalArgumentException if no board has that name
     */
    public Board load(String name) throws SQLException {
        try (Connection c = connect()) {
            int boardId, rows, cols;
            try (PreparedStatement ps = c.prepareStatement(
                    "SELECT id, num_rows, num_cols FROM boards WHERE name = ?")) {
                ps.setString(1, name);
                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) throw new IllegalArgumentException("No board named '" + name + "'");
                    boardId = rs.getInt(1);
                    rows = rs.getInt(2);
                    cols = rs.getInt(3);
                }
            }

            Board board = new Board(rows, cols);
            try (PreparedStatement ps = c.prepareStatement(
                    "SELECT vehicle_id, row_idx, col_idx, length, orientation, is_hero, owner "
                            + "FROM vehicles WHERE board_id = ?")) {
                ps.setInt(1, boardId);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        board.addVehicle(new Vehicle(
                                rs.getString(1), rs.getInt(2), rs.getInt(3), rs.getInt(4),
                                Orientation.valueOf(rs.getString(5)),
                                rs.getInt(6) == 1, rs.getString(7)));
                    }
                }
            }
            return board;
        }
    }

    /**
     * Lists the names of all saved boards.
     *
     * @return the board names in alphabetical order
     * @throws SQLException if the database operation fails
     */
    public List<String> list() throws SQLException {
        List<String> names = new ArrayList<>();
        try (Connection c = connect(); Statement s = c.createStatement();
             ResultSet rs = s.executeQuery("SELECT name FROM boards ORDER BY name")) {
            while (rs.next()) names.add(rs.getString(1));
        }
        return names;
    }

    /**
     * Deletes a saved board and its vehicles, using the caller's connection.
     *
     * @param c    the open connection (part of the caller's transaction)
     * @param name the name of the board to delete
     * @throws SQLException if the database operation fails
     */
    private void delete(Connection c, String name) throws SQLException {
        try (PreparedStatement ps = c.prepareStatement(
                "DELETE FROM vehicles WHERE board_id IN (SELECT id FROM boards WHERE name = ?)")) {
            ps.setString(1, name);
            ps.executeUpdate();
        }
        try (PreparedStatement ps = c.prepareStatement("DELETE FROM boards WHERE name = ?")) {
            ps.setString(1, name);
            ps.executeUpdate();
        }
    }
}