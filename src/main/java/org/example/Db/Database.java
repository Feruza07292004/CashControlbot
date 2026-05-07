package org.example.Db;

import java.sql.*;

public class Database {

    private Connection conn;

    public Database() {
        try {
            conn = DriverManager.getConnection("jdbc:sqlite:finance.db");
            createTables();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    private void createTables() {
        try (Statement stmt = conn.createStatement()) {

            stmt.execute("""
                CREATE TABLE IF NOT EXISTS users (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    telegram_id INTEGER UNIQUE,
                    salary INTEGER
                )
            """);

            stmt.execute("""
                CREATE TABLE IF NOT EXISTS expenses (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    user_id INTEGER,
                    amount INTEGER,
                    category TEXT,
                    date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
                )
            """);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public void addUser(long telegramId) {
        String sql = "INSERT OR IGNORE INTO users (telegram_id) VALUES (?)";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setLong(1, telegramId);
            pstmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public void setSalary(long telegramId, int salary) {
        String sql = "UPDATE users SET salary=? WHERE telegram_id=?";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, salary);
            pstmt.setLong(2, telegramId);
            pstmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void addExpense(long userId, int amount, String category) {
        String sql = "INSERT INTO expenses (user_id, amount, category) VALUES (?, ?, ?)";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setLong(1, userId);
            pstmt.setInt(2, amount);
            pstmt.setString(3, category);
            pstmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public int getTotalExpense(long userId) {
        String sql = "SELECT SUM(amount) FROM expenses WHERE user_id=?";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setLong(1, userId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }


    public int getSalary(long telegramId) {
        String sql = "SELECT salary FROM users WHERE telegram_id=?";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setLong(1, telegramId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return rs.getInt("salary");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }
}