// [FILENAME]: Database.java
package com.seth.squid.dao;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

public final class Database {
    private static final Path DB_DIR = Path.of("data");
    private static final String URL  = "jdbc:sqlite:data/squid.db";

    private static final List<String> DEFAULT_TAGS =
        List.of("academic", "anecdote", "coding", "ecclesiastical", "rant");

    private static final String CREATE_TAGS =
        """
        CREATE TABLE IF NOT EXISTS tags (
            id   INTEGER PRIMARY KEY AUTOINCREMENT,
            name TEXT NOT NULL UNIQUE COLLATE NOCASE
        )
        """;

    private static final String CREATE_PROJECTS =
        """
        CREATE TABLE IF NOT EXISTS projects (
            id           INTEGER PRIMARY KEY AUTOINCREMENT,
            name         TEXT NOT NULL UNIQUE COLLATE NOCASE,
            created_date TEXT NOT NULL,
            created_time TEXT NOT NULL
        )
        """;

    private static final String CREATE_LOGS =
    """
    CREATE TABLE IF NOT EXISTS logs (
        id           INTEGER PRIMARY KEY AUTOINCREMENT,
        content      TEXT NOT NULL,
        tag_id       INTEGER REFERENCES tags(id),
        project_id   INTEGER REFERENCES projects(id),
        created_date TEXT NOT NULL,
        created_time TEXT NOT NULL,
        check        ((tag_id IS NULL) != (project_id IS NULL))
    )
    """;

    // empty constructor
    private Database() {}


    // a new connection per operation;
    // SQLite is local = cheap
    public static Connection connect() throws SQLException {
        Connection conn = DriverManager.getConnection(URL);
        try (Statement st = conn.createStatement()) {
            st.execute("PRAGMA foreign_keys = ON");
        }
        return conn;
    }


    public static void init() {
        try {
            Files.createDirectories(DB_DIR);
            try (Connection conn = connect(); Statement st = conn.createStatement()) {
                st.execute(CREATE_TAGS);
                st.execute(CREATE_PROJECTS);
                st.execute(CREATE_LOGS);
                seedTags(conn);
            }
        } catch (IOException | SQLException e) {
            throw new IllegalStateException("Could not initialize the database: " + e.getMessage(), e);
        }
    }

    private static void seedTags(Connection conn) throws SQLException {
        String sql = "INSERT OR IGNORE INTO tags (name) VALUES (?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            for (String tag : DEFAULT_TAGS) {
                ps.setString(1, tag);
                ps.addBatch();
            }
            ps.executeBatch();
        }
    }
}
