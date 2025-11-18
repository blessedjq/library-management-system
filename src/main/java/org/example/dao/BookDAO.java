package org.example.dao;

import org.example.model.Book;
import org.example.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDAO {

    Connection con = DBConnection.getConnection();

    // Add Book
    public boolean addBook(Book b) {
        String query = "INSERT INTO books(title, author, quantity) VALUES (?, ?, ?)";

        try {
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, b.getTitle());
            ps.setString(2, b.getAuthor());
            ps.setInt(3, b.getQuantity());
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // View Books
    public List<Book> getBooks() {
        List<Book> list = new ArrayList<>();
        String query = "SELECT * FROM books";

        try {
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new Book(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getInt("quantity")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // Reduce quantity on issue
    public void reduceQuantity(int bookId) throws Exception {
        String query = "UPDATE books SET quantity = quantity - 1 WHERE id = ?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, bookId);
        ps.executeUpdate();
    }

    // Increase quantity on return
    public void increaseQuantity(int bookId) throws Exception {
        String query = "UPDATE books SET quantity = quantity + 1 WHERE id = ?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setInt(1, bookId);
        ps.executeUpdate();
    }
}
