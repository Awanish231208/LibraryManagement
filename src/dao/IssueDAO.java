package dao;

import db.DBConnection;
import model.IssueBook;

import java.sql.*;
import java.util.ArrayList;

public class IssueDAO {

    // Issue Book
    public boolean issueBook(IssueBook issueBook) {

        Connection con = null;

        try {

            con = DBConnection.getConnection();
            con.setAutoCommit(false);

            // Check Quantity
            String checkSql = "SELECT quantity FROM books WHERE book_id=?";
            PreparedStatement checkPs = con.prepareStatement(checkSql);
            checkPs.setInt(1, issueBook.getBookId());

            ResultSet rs = checkPs.executeQuery();

            if (!rs.next()) {
                System.out.println("Book not found.");
                return false;
            }

            int quantity = rs.getInt("quantity");

            if (quantity <= 0) {
                System.out.println("Book Out of Stock.");
                return false;
            }

            // Insert Issue Record
            String issueSql =
                    "INSERT INTO issued_books(book_id,student_id,issue_date,return_date,status) VALUES(?,?,?,?,?)";

            PreparedStatement issuePs = con.prepareStatement(issueSql);

            issuePs.setInt(1, issueBook.getBookId());
            issuePs.setInt(2, issueBook.getStudentId());
            issuePs.setDate(3, issueBook.getIssueDate());
            issuePs.setDate(4, issueBook.getReturnDate());
            issuePs.setString(5, "Issued");

            issuePs.executeUpdate();

            // Reduce Quantity
            String updateSql =
                    "UPDATE books SET quantity=quantity-1 WHERE book_id=?";

            PreparedStatement updatePs = con.prepareStatement(updateSql);

            updatePs.setInt(1, issueBook.getBookId());

            updatePs.executeUpdate();

            con.commit();

            return true;

        } catch (Exception e) {

            try {
                if (con != null)
                    con.rollback();
            } catch (Exception ex) {
                ex.printStackTrace();
            }

            e.printStackTrace();
        }

        return false;
    }

    // Return Book
    public boolean returnBook(int issueId) {

        Connection con = null;

        try {

            con = DBConnection.getConnection();
            con.setAutoCommit(false);

            // Find Book ID
            String findSql =
                    "SELECT book_id FROM issued_books WHERE issue_id=?";

            PreparedStatement ps1 =
                    con.prepareStatement(findSql);

            ps1.setInt(1, issueId);

            ResultSet rs = ps1.executeQuery();

            if (!rs.next()) {
                return false;
            }

            int bookId = rs.getInt("book_id");

            // Update Status
            String sql =
                    "UPDATE issued_books SET status='Returned' WHERE issue_id=?";

            PreparedStatement ps2 =
                    con.prepareStatement(sql);

            ps2.setInt(1, issueId);

            ps2.executeUpdate();

            // Increase Quantity
            String update =
                    "UPDATE books SET quantity=quantity+1 WHERE book_id=?";

            PreparedStatement ps3 =
                    con.prepareStatement(update);

            ps3.setInt(1, bookId);

            ps3.executeUpdate();

            con.commit();

            return true;

        } catch (Exception e) {

            try {
                if (con != null)
                    con.rollback();
            } catch (Exception ex) {
                ex.printStackTrace();
            }

            e.printStackTrace();
        }

        return false;
    }

    // View Issued Books
    public ArrayList<IssueBook> getIssuedBooks() {

        ArrayList<IssueBook> list =
                new ArrayList<>();

        String sql = "SELECT * FROM issued_books";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps =
                     con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                IssueBook issue =
                        new IssueBook();

                issue.setIssueId(rs.getInt("issue_id"));
                issue.setBookId(rs.getInt("book_id"));
                issue.setStudentId(rs.getInt("student_id"));
                issue.setIssueDate(rs.getDate("issue_date"));
                issue.setReturnDate(rs.getDate("return_date"));
                issue.setStatus(rs.getString("status"));

                list.add(issue);

            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return list;
    }

}