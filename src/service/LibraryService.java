package service;

import dao.BookDAO;
import dao.MemberDAO;
import dao.TransactionDAO;
import dao.DBConnection;

import exception.BookNotFoundException;
import exception.MemberNotFoundException;
import exception.BookAlreadyIssuedException;

import interfaces.Searchable;

import model.Book;
import model.Category;
import model.Member;
import model.Transaction;
import model.BookStatus;

import java.util.List;
import util.IdGenerator;

import java.sql.Connection;
import java.time.LocalDate;

public class LibraryService implements Searchable {

    private BookDAO bookDAO;
    private MemberDAO memberDAO;
    private TransactionDAO transactionDAO;

    private FineCalculator fineCalculator;
    private Notification notification;

    public LibraryService() {

        bookDAO = new BookDAO();
        memberDAO = new MemberDAO();
        transactionDAO = new TransactionDAO();

        fineCalculator = new FineCalculator();
        notification = new Notification();

    }

    // ==================================================
    // BOOK OPERATIONS
    // ==================================================

    public List<Book> getAllBooks() {

        return bookDAO.getAllBooks();

    }

    public Book getBookById(int id)
            throws BookNotFoundException {

        Book book = bookDAO.getBookById(id);

        if (book == null) {

            throw new BookNotFoundException(
                    "Book not found."
            );

        }

        return book;

    }

    // ==================================================
    // MEMBER OPERATIONS
    // ==================================================

    public List<Member> getAllMembers() {

        return memberDAO.getAllMembers();

    }

    public Member getMemberById(int id)
            throws MemberNotFoundException {

        Member member = memberDAO.getMemberById(id);

        if (member == null) {

            throw new MemberNotFoundException(
                    "Member not found."
            );

        }

        return member;

    }

    // ==================================================
    // TRANSACTIONS
    // ==================================================

    public List<Transaction> getAllTransactions() {

        return transactionDAO.getAllTransactions();

    }

    // ==================================================
    // SEARCH OPERATIONS
    // ==================================================

    @Override
    public List<Book> searchByTitle(String title) {

        return bookDAO.searchByTitle(title);

    }

    @Override
    public List<Book> searchByAuthor(String author) {

        return bookDAO.searchByAuthor(author);

    }

    @Override
    public List<Book> searchByCategory(Category category) {

        return bookDAO.searchByCategory(category);

    }

    @Override
    public Book searchById(int id) {

        return bookDAO.getBookById(id);

    }

    public void addBook(Book book) {

        if (bookDAO.isISBNExists(book.getIsbn())) {

            System.out.println("Book already exists.");

            return;
        }

        boolean added = bookDAO.addBook(book);

        if (added) {

            System.out.println("Book Added Successfully.");

        } else {

            System.out.println("Unable to add book.");

        }

    }

    public void removeBook(int bookId)
            throws BookNotFoundException {

        if (!bookDAO.isBookExists(bookId)) {

            throw new BookNotFoundException(
                    "Book not found."
            );

        }

        boolean deleted = bookDAO.deleteBook(bookId);

        if (deleted) {

            System.out.println("Book Deleted Successfully.");

        } else {

            System.out.println("Unable to delete book.");

        }

    }

    public void updateBook(Book book)
            throws BookNotFoundException {

        if (!bookDAO.isBookExists(book.getId())) {

            throw new BookNotFoundException(
                    "Book not found."
            );

        }

        boolean updated = bookDAO.updateBook(book);

        if (updated) {

            System.out.println("Book Updated Successfully.");

        } else {

            System.out.println("Unable to update book.");

        }

    }

    public void registerMember(Member member) {

        if (memberDAO.isEmailExists(member.getEmail())) {

            System.out.println("Email already registered.");

            return;

        }

        boolean added = memberDAO.addMember(member);

        if (added) {

            System.out.println("Member Registered Successfully.");

        } else {

            System.out.println("Unable to register member.");

        }

    }

    public void deleteMember(int id)
            throws MemberNotFoundException {

        if (!memberDAO.isMemberExists(id)) {

            throw new MemberNotFoundException(
                    "Member not found."
            );

        }

        boolean deleted = memberDAO.deleteMember(id);

        if (deleted) {

            System.out.println("Member Deleted Successfully.");

        } else {

            System.out.println("Unable to delete member.");

        }

    }

    public void updateMember(Member member)
            throws MemberNotFoundException {

        if (!memberDAO.isMemberExists(member.getId())) {

            throw new MemberNotFoundException(
                    "Member not found."
            );

        }

        boolean updated = memberDAO.updateMember(member);

        if (updated) {

            System.out.println("Member Updated Successfully.");

        } else {

            System.out.println("Unable to update member.");

        }

    }

    public void displayBooks() {

        List<Book> books = bookDAO.getAllBooks();

        if (books.isEmpty()) {

            System.out.println("No books available.");

            return;

        }

        for (Book book : books) {

            System.out.println(book);

            System.out.println("--------------------------------");

        }

    }

    public void displayMembers() {

        List<Member> members =
                memberDAO.getAllMembers();

        if (members.isEmpty()) {

            System.out.println("No members found.");

            return;

        }

        for (Member member : members) {

            System.out.println(member);

            System.out.println("--------------------------------");

        }

    }

    public void displayTransactions() {

        List<Transaction> list =
                transactionDAO.getAllTransactions();

        if (list.isEmpty()) {

            System.out.println("No transactions.");

            return;

        }

        for (Transaction transaction : list) {

            System.out.println(transaction);

            System.out.println("--------------------------------");

        }

    }

    public void issueBook(int bookId, int memberId) throws Exception {

        Book book = getBookById(bookId);

        Member member = getMemberById(memberId);

        if (book.getStatus() == BookStatus.ISSUED) {
            throw new BookAlreadyIssuedException("Book already issued.");
        }

        Connection con = DBConnection.getConnection();

        try {

            con.setAutoCommit(false);

            Transaction transaction = new Transaction(
                    IdGenerator.generateTransactionId(),
                    book,
                    member,
                    LocalDate.now(),
                    LocalDate.now().plusDays(15)
            );

            transactionDAO.issueBook(con, transaction);

            bookDAO.updateBookStatus(con,
                    bookId,
                    BookStatus.ISSUED);

            con.commit();

            notification.sendIssueNotification(
                    member.getName(),
                    book.getTitle()
            );

        } catch (Exception e) {

            con.rollback();
            throw e;

        } finally {

            con.setAutoCommit(true);
            con.close();

        }

    }

    public void returnBook(int transactionId)
            throws Exception {

        Transaction transaction =
                transactionDAO.getTransactionById(transactionId);

        if (transaction == null) {

            System.out.println("Transaction not found.");
            return;

        }

        Connection con = DBConnection.getConnection();

        try {

            con.setAutoCommit(false);

            transactionDAO.returnBook(con, transactionId);

            bookDAO.updateBookStatus(
                    con,
                    transaction.getBook().getId(),
                    BookStatus.AVAILABLE
            );

            con.commit();

            double fine =
                    fineCalculator.calculateFine(
                            transaction.getDueDate(),
                            LocalDate.now()
                    );

            notification.sendReturnNotification(
                    transaction.getMember().getName(),
                    transaction.getBook().getTitle(),
                    fine
            );

        } catch (Exception e) {

            con.rollback();
            throw e;

        } finally {

            con.setAutoCommit(true);
            con.close();

        }

    }

}