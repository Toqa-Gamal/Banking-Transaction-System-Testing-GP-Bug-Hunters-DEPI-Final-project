package com.bank.db;

import com.bank.exception.BankException;
import com.bank.model.Account;
import com.bank.model.Transaction;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class DatabaseManager {
    private static final String URL = "jdbc:sqlite:bank.db";

    public DatabaseManager() {
        String accounts = "CREATE TABLE IF NOT EXISTS accounts ("
                + "account_number INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "owner TEXT NOT NULL,"
                + "balance REAL NOT NULL DEFAULT 0)";
        String transactions = "CREATE TABLE IF NOT EXISTS transactions ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "account_number INTEGER NOT NULL,"
                + "type TEXT NOT NULL,"
                + "amount REAL NOT NULL,"
                + "created_at TEXT NOT NULL,"
                + "FOREIGN KEY(account_number) REFERENCES accounts(account_number))";
        try (Connection c = connect(); Statement s = c.createStatement()) {
            s.execute(accounts);
            s.execute(transactions);
        } catch (SQLException e) {
            throw new RuntimeException("Database init failed", e);
        }
    }

    private Connection connect() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    public Account createAccount(String owner, double initialBalance) throws BankException {
        String sql = "INSERT INTO accounts(owner, balance) VALUES(?, ?)";
        try (Connection c = connect();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, owner);
            ps.setDouble(2, initialBalance);
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                keys.next();
                return new Account(keys.getInt(1), owner, initialBalance);
            }
        } catch (SQLException e) {
            throw new BankException("Failed to create account", e);
        }
    }

    // returns null if not found
    public Account findAccount(int accountNumber) throws BankException {
        String sql = "SELECT owner, balance FROM accounts WHERE account_number = ?";
        try (Connection c = connect(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, accountNumber);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Account(accountNumber, rs.getString("owner"), rs.getDouble("balance"));
                }
                return null;
            }
        } catch (SQLException e) {
            throw new BankException("Failed to read account", e);
        }
    }

    // update balance + insert transaction in ONE db transaction (all or nothing)
    public void applyTransaction(int accountNumber, String type, double amount, double newBalance)
            throws BankException {
        String updateSql = "UPDATE accounts SET balance = ? WHERE account_number = ?";
        String insertSql = "INSERT INTO transactions(account_number, type, amount, created_at) VALUES(?,?,?,?)";
        try (Connection c = connect()) {
            c.setAutoCommit(false);
            try (PreparedStatement up = c.prepareStatement(updateSql);
                 PreparedStatement in = c.prepareStatement(insertSql)) {
                up.setDouble(1, newBalance);
                up.setInt(2, accountNumber);
                up.executeUpdate();

                in.setInt(1, accountNumber);
                in.setString(2, type);
                in.setDouble(3, amount);
                in.setString(4, LocalDateTime.now().toString());
                in.executeUpdate();

                c.commit();
            } catch (SQLException e) {
                c.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new BankException("Transaction failed and was rolled back", e);
        }
    }

    public List<Transaction> getTransactions(int accountNumber) throws BankException {
        List<Transaction> list = new ArrayList<>();
        String sql = "SELECT id, type, amount, created_at FROM transactions "
                + "WHERE account_number = ? ORDER BY id";
        try (Connection c = connect(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, accountNumber);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new Transaction(rs.getInt("id"), accountNumber,
                            rs.getString("type"), rs.getDouble("amount"), rs.getString("created_at")));
                }
            }
        } catch (SQLException e) {
            throw new BankException("Failed to read transactions", e);
        }
        return list;
    }
}