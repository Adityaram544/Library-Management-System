package interfaces;

import model.Book;
import model.Category;

import java.util.List;

public interface Searchable {

    List<Book> searchByTitle(String title);

    List<Book> searchByAuthor(String author);

    List<Book> searchByCategory(Category category);

    Book searchById(int id);

}