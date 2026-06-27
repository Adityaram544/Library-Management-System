package dao;

import model.Book;
import model.BookStatus;
import model.Category;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDAO {

    // -------------------- ADD BOOK --------------------

    public boolean addBook(Book book) {

        String sql = "INSERT INTO books VALUES(?,?,?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, book.getId());
            ps.setString(2, book.getTitle());
            ps.setString(3, book.getAuthor());
            ps.setString(4, book.getIsbn());
            ps.setString(5, book.getCategory().name());
            ps.setString(6, book.getStatus().name());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return false;

    }

    // -------------------- UPDATE BOOK --------------------

    public boolean updateBook(Book book) {

        String sql =
                "UPDATE books SET title=?,author=?,isbn=?,category=?,status=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setString(3, book.getIsbn());
            ps.setString(4, book.getCategory().name());
            ps.setString(5, book.getStatus().name());
            ps.setInt(6, book.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return false;

    }

    // -------------------- DELETE BOOK --------------------

    public boolean deleteBook(int id) {

        String sql = "DELETE FROM books WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return false;

    }

    // -------------------- GET BOOK BY ID --------------------

    public Book getBookById(int id) {

        String sql = "SELECT * FROM books WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return extractBook(rs);

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return null;

    }

    // -------------------- GET ALL BOOKS --------------------

    public List<Book> getAllBooks() {

        List<Book> books = new ArrayList<>();

        String sql = "SELECT * FROM books";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                books.add(extractBook(rs));

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return books;

    }

    // -------------------- SEARCH TITLE --------------------

    public List<Book> searchByTitle(String title) {

        List<Book> books = new ArrayList<>();

        String sql =
                "SELECT * FROM books WHERE title LIKE ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + title + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                books.add(extractBook(rs));

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return books;

    }

    // -------------------- SEARCH AUTHOR --------------------

    public List<Book> searchByAuthor(String author) {

        List<Book> books = new ArrayList<>();

        String sql =
                "SELECT * FROM books WHERE author LIKE ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + author + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                books.add(extractBook(rs));

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return books;

    }

    // -------------------- SEARCH CATEGORY --------------------

    public List<Book> searchByCategory(Category category) {

        List<Book> books = new ArrayList<>();

        String sql =
                "SELECT * FROM books WHERE category=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, category.name());

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                books.add(extractBook(rs));

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return books;

    }

    // -------------------- UPDATE STATUS --------------------

    public boolean updateBookStatus(Connection con,
                                    int id, BookStatus status) throws SQLException {


        String sql =
                "UPDATE books SET status=? WHERE id=?";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status.name());
            ps.setInt(2, id);

            return ps.executeUpdate() > 0;

        }

    }

    // -------------------- CHECK BOOK --------------------

    public boolean isBookExists(int id) {

        String sql =
                "SELECT id FROM books WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return false;

    }

    // -------------------- CHECK ISBN --------------------

    public boolean isISBNExists(String isbn) {

        String sql =
                "SELECT isbn FROM books WHERE isbn=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, isbn);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return false;

    }

    // -------------------- RESULTSET TO OBJECT --------------------

    private Book extractBook(ResultSet rs)
            throws SQLException {

        return new Book(

                rs.getInt("id"),

                rs.getString("title"),

                rs.getString("author"),

                rs.getString("isbn"),

                Category.valueOf(rs.getString("category")),

                BookStatus.valueOf(rs.getString("status"))

        );

    }

}