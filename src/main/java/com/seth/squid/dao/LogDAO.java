// [FILENAME]: LogDAO.java
// DAO - Data Access Object
package com.seth.squid.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.seth.squid.model.OwnerRef;

public class LogDAO {

    private static final String INSERT_TAG_LOG =
    """
        INSERT INTO logs (content, tag_id, created_date, created_time)
        VALUES           (?, (SELECT id FROM tags WHERE name = ?), ?, ?)
    """;

    private static final String INSERT_PROJECT_LOG =
    """
        INSERT INTO logs (content, project_id, created_date, created_time)
        VALUES           (?, (SELECT id FROM projects WHERE name = ?), ?, ?)
    """;


    public void insertLog(OwnerRef owner, String content, String date, String time)
        throws SQLException {
            String sql = switch(owner.kind()) {
                case TAG     -> INSERT_TAG_LOG;
                case PROJECT -> INSERT_PROJECT_LOG;
            };
            try (Connection conn = Database.connect();
                 PreparedStatement ps = conn.prepareStatement(sql)) {
                     ps.setString(1, content);
                     ps.setString(2, owner.name());
                     ps.setString(3, date);
                     ps.setString(4, time);
                     ps.executeUpdate();
            }
    }
}
