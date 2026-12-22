
package com.smartbuilding.main;

import java.sql.Connection;
import com.smartbuilding.util.DBConnection;

public class DBTest {

    public static void main(String[] args) {

        try (Connection connection = DBConnection.getConnection()) {

            if (connection != null) {
                System.out.println("Database connected successfully!");
                System.out.println("Database Name: "
                        + connection.getCatalog());
            }

        } catch (Exception e) {
            System.out.println("Database connection failed!");
            e.printStackTrace();
        }
    }
}
