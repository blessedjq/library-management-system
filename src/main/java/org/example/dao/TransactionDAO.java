package org.example.dao;

import org.example.model.Transaction;
import org.example.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransactionDAO {

    Connection con = DBConnection.getConnection();

    // Issue Book
    public boolean issueBook(Transaction t) {
        String query = "INSERT INTO transactions(book_id, student_name, issue_date, status) VALUES (?, ?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, t.getBookId());
            ps.setString(2, t.getStudentName());
            ps.setDate(3, t.getIssueDate());
            ps.setString(4, "ISSUED");
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Return Book
    public boolean returnBook(int transactionId, int bookId) {
        try {
            // Check if the transaction exists and is ISSUED
            String checkSql = "SELECT status FROM transactions WHERE id = ? AND book_id = ?";
            PreparedStatement checkPs = con.prepareStatement(checkSql);
            checkPs.setInt(1, transactionId);
            checkPs.setInt(2, bookId);

            ResultSet rs = checkPs.executeQuery();

            if (!rs.next()) {
                System.out.println("Invalid Transaction ID or Book ID!");
                return false;
            }

            String status = rs.getString("status");

            if (!status.equals("ISSUED")) {
                System.out.println("Book already returned! Cannot return again.");
                return false;
            }

            // Now perform return
            String query = "UPDATE transactions SET return_date = ?, status = ? WHERE id = ?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setDate(1, new Date(System.currentTimeMillis()));
            ps.setString(2, "RETURNED");
            ps.setInt(3, transactionId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }


    // Get currently issued (not yet returned) transactions
    public List<Transaction> getIssuedBooks() {
        List<Transaction> list = new ArrayList<>();

        String sql = "SELECT id, book_id, student_name, issue_date, return_date, status FROM transactions WHERE status = 'ISSUED'";

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                int bookId = rs.getInt("book_id");
                String studentName = rs.getString("student_name");
                Date issueDate = rs.getDate("issue_date");
                Date returnDate = rs.getDate("return_date"); // may be null
                String status = rs.getString("status");

                Transaction t = new Transaction(id, bookId, studentName, issueDate, returnDate, status);
                list.add(t);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
