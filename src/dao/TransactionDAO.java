package dao;

import model.Book;
import model.Member;
import model.Transaction;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransactionDAO {

    private final BookDAO bookDAO = new BookDAO();
    private final MemberDAO memberDAO = new MemberDAO();

    // ---------------- ISSUE BOOK ----------------

    public boolean issueBook(Connection con,
                             Transaction transaction)
            throws SQLException {

        String sql =
                "INSERT INTO transactions(transaction_id, book_id, member_id, issue_date, due_date, return_date, status) VALUES(?,?,?,?,?,?,?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, transaction.getTransactionId());
            ps.setInt(2, transaction.getBook().getId());
            ps.setInt(3, transaction.getMember().getId());
            ps.setDate(4, Date.valueOf(transaction.getIssueDate()));
            ps.setDate(5, Date.valueOf(transaction.getDueDate()));
            ps.setNull(6, Types.DATE);
            ps.setString(7, "ISSUED");

            return ps.executeUpdate() > 0;
        }
    }

    // ---------------- RETURN BOOK ----------------

    public boolean returnBook(Connection con,
                              int transactionId)
            throws SQLException {

        String sql =
                "UPDATE transactions SET return_date=?, status='RETURNED' WHERE transaction_id=?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDate(1, Date.valueOf(java.time.LocalDate.now()));
            ps.setInt(2, transactionId);

            return ps.executeUpdate() > 0;
        }
    }

    // ---------------- GET TRANSACTION BY ID ----------------

    public Transaction getTransactionById(int id) {

        String sql =
                "SELECT * FROM transactions WHERE transaction_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return extractTransaction(rs);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    // ---------------- GET ALL TRANSACTIONS ----------------

    public List<Transaction> getAllTransactions() {

        List<Transaction> list = new ArrayList<>();

        String sql = "SELECT * FROM transactions";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(extractTransaction(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // ---------------- ISSUED BOOKS ----------------

    public List<Transaction> getIssuedBooks() {

        List<Transaction> list = new ArrayList<>();

        String sql =
                "SELECT * FROM transactions WHERE status='ISSUED'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(extractTransaction(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // ---------------- MEMBER HISTORY ----------------

    public List<Transaction> getMemberHistory(int memberId) {

        List<Transaction> list = new ArrayList<>();

        String sql =
                "SELECT * FROM transactions WHERE member_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, memberId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(extractTransaction(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // ---------------- BOOK HISTORY ----------------

    public List<Transaction> getBookHistory(int bookId) {

        List<Transaction> list = new ArrayList<>();

        String sql =
                "SELECT * FROM transactions WHERE book_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, bookId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(extractTransaction(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // ---------------- CHECK BOOK ISSUED ----------------

    public boolean isBookIssued(int bookId) {

        String sql =
                "SELECT transaction_id FROM transactions WHERE book_id=? AND status='ISSUED'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, bookId);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // ---------------- RESULTSET TO OBJECT ----------------

    private Transaction extractTransaction(ResultSet rs)
            throws SQLException {

        Book book =
                bookDAO.getBookById(rs.getInt("book_id"));

        Member member =
                memberDAO.getMemberById(rs.getInt("member_id"));

        Transaction transaction = new Transaction(
                rs.getInt("transaction_id"),
                book,
                member,
                rs.getDate("issue_date").toLocalDate(),
                rs.getDate("due_date").toLocalDate()
        );

        Date returnDate = rs.getDate("return_date");

        if (returnDate != null) {
            transaction.setReturnDate(returnDate.toLocalDate());
        }

        return transaction;
    }



}