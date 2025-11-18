package org.example.model;

import java.sql.Date;

public class Transaction {

    private int id;
    private int bookId;
    private String studentName;
    private Date issueDate;
    private Date returnDate;
    private String status; // "ISSUED" or "RETURNED"

    // Constructor used when creating a new issue (no id, no returnDate yet)
    public Transaction(int bookId, String studentName, Date issueDate, String status) {
        this.bookId = bookId;
        this.studentName = studentName;
        this.issueDate = issueDate;
        this.status = status;
    }

    // Full constructor used when reading rows from DB (has id, maybe returnDate)
    public Transaction(int id, int bookId, String studentName, Date issueDate, Date returnDate, String status) {
        this.id = id;
        this.bookId = bookId;
        this.studentName = studentName;
        this.issueDate = issueDate;
        this.returnDate = returnDate;
        this.status = status;
    }

    // Getters
    public int getId() { return id; }
    public int getBookId() { return bookId; }
    public String getStudentName() { return studentName; }
    public Date getIssueDate() { return issueDate; }
    public Date getReturnDate() { return returnDate; }
    public String getStatus() { return status; }

    // (optional) setters if needed
    public void setReturnDate(Date returnDate) { this.returnDate = returnDate; }
    public void setStatus(String status) { this.status = status; }
}
