
package com.smartbuilding.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    public static Connection getConnection() throws SQLException {

        String url = PropertyUtil.getProperty("db.url");
        String username = PropertyUtil.getProperty("db.username");
        String password = PropertyUtil.getProperty("db.password");

        return DriverManager.getConnection(url, username, password);
    }
}
