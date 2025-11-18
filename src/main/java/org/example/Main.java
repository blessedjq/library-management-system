package org.example;

import org.example.dao.BookDAO;
import org.example.dao.TransactionDAO;
import org.example.model.Book;
import org.example.model.Transaction;

import java.sql.Date;
import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BookDAO bookDAO = new BookDAO();
        TransactionDAO transDAO = new TransactionDAO();

        while (true) {

            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. View Issued Books");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();

                    System.out.print("Enter Quantity: ");
                    int qty = sc.nextInt();

                    Book b = new Book(title, author, qty);
                    if (bookDAO.addBook(b))
                        System.out.println("Book added!");
                    else
                        System.out.println("Error adding book!");

                    break;

                case 2:
                    List<Book> books = bookDAO.getBooks();

                    System.out.println("\n--- BOOK LIST ---");
                    for (Book bk : books) {
                        System.out.println(bk.getId() + " | " + bk.getTitle() + " | "
                                + bk.getAuthor() + " | Qty: " + bk.getQuantity());
                    }
                    break;

                case 3:
                    System.out.print("Enter Book ID to Issue: ");
                    int bookId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String sname = sc.nextLine();

                    Transaction t = new Transaction(bookId, sname,
                            new Date(System.currentTimeMillis()), "ISSUED");

                    if (transDAO.issueBook(t)) {
                        try {
                            bookDAO.reduceQuantity(bookId);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        System.out.println("Book Issued!");
                    } else {
                        System.out.println("Issue failed!");
                    }
                    break;

                case 4:
                    System.out.print("Enter Transaction ID to Return Book: ");
                    int tid = sc.nextInt();

                    System.out.print("Enter Book ID: ");
                    int bid = sc.nextInt();

                    if (transDAO.returnBook(tid, bid)) {

                        try {
                            bookDAO.increaseQuantity(bid);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        System.out.println("Book Returned!");
                    } else {
                        System.out.println("Return failed!");
                    }
                    break;

                case 5:
                    List<Transaction> issued = transDAO.getIssuedBooks();
                    System.out.println("\n--- ISSUED BOOKS ---");
                    for (Transaction tr : issued) {
                        System.out.println("Txn ID: " + tr.getId() +
                                " | Book ID: " + tr.getBookId() +
                                " | Student: " + tr.getStudentName() +
                                " | Date: " + tr.getIssueDate());
                    }
                    break;

                case 6:
                    System.out.println("Goodbye!");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
