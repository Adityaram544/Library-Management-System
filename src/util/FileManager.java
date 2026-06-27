package util;

import model.Book;
import model.BookStatus;
import model.Category;

import java.io.FileWriter;
import java.io.FileReader;

import java.io.IOException;
import java.io.PrintWriter;
import java.io.BufferedReader;

import java.util.ArrayList;
import java.util.List;

public class FileManager {

    private FileManager() {

    }

    public static void saveBooks(List<Book> books, String fileName) {

        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {

            for (Book book : books) {

                writer.println(
                        book.getId() + "," +
                                book.getTitle() + "," +
                                book.getAuthor() + "," +
                                book.getIsbn() + "," +
                                book.getCategory() + "," +
                                book.getStatus()
                );

            }

        } catch (IOException e) {

            System.out.println("Unable to save books.");

        }

    }


    public static List<Book> loadBooks(String fileName) {

        List<Book> books = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                Book book = new Book(
                        Integer.parseInt(data[0]),
                        data[1],
                        data[2],
                        data[3],
                        Category.valueOf(data[4]),
                        BookStatus.valueOf(data[5])
                );

                books.add(book);

            }

        } catch (IOException e) {

            System.out.println("No previous data found.");

        }

        return books;
    }

}