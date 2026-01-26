package jm.task.core.jdbc.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Util {
    private static final String URL = "jdbc:mysql://localhost:3306/";
    private static final String USERSDB_URL = URL + "usersdb";
    private static final String USER = "root";
    private static final String PASSWORD = "12345678";
    
    public static Connection getUserdbConnection() throws SQLException {
        return DriverManager.getConnection(USERSDB_URL, USER, PASSWORD);
    }
}
