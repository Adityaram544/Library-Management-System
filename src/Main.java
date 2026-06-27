import model.Book;
import model.BookStatus;
import model.Category;
import model.Member;
import service.LibraryService;

import java.sql.SQLOutput;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        LibraryService library = new LibraryService();

        while (true) {

            System.out.println("\n====================================");
            System.out.println("      LIBRARY MANAGEMENT SYSTEM");
            System.out.println("====================================");
            System.out.println("1.  Add Book");
            System.out.println("2.  View All Books");
            System.out.println("3.  Update Book");
            System.out.println("4.  Delete Book");
            System.out.println("5.  Register Member");
            System.out.println("6.  View Members");
            System.out.println("7.  Update Member");
            System.out.println("8.  Delete Member");
            System.out.println("9.  Search Book by Title");
            System.out.println("10. Search Book by Author");
            System.out.println("11. Search Book by Category");
            System.out.println("12. Issue Book");
            System.out.println("13. Return Book");
            System.out.println("14. View Transactions");
            System.out.println("15. Exit");

            System.out.print("\nEnter Choice : ");

            int choice = sc.nextInt();
            sc.nextLine();

            try {

                switch (choice) {

                    case 1:

                        System.out.print("Book ID : ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Title : ");
                        String title = sc.nextLine();

                        System.out.print("Author : ");
                        String author = sc.nextLine();

                        System.out.print("ISBN : ");
                        String isbn = sc.nextLine();

                        System.out.println("Available Categories:");

                        for (Category c : Category.values()) {
                            System.out.println(c);
                        }

                        System.out.print("Category : ");
                        Category category =
                                Category.valueOf(sc.nextLine().toUpperCase());

                        Book book = new Book(
                                id,
                                title,
                                author,
                                isbn,
                                category,
                                BookStatus.AVAILABLE
                        );

                        library.addBook(book);

                        break;

                    case 2:

                        library.displayBooks();

                        break;

                    case 3:

                        System.out.print("Book ID : ");
                        int updateId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("New Title : ");
                        String newTitle = sc.nextLine();

                        System.out.print("New Author : ");
                        String newAuthor = sc.nextLine();

                        System.out.print("New ISBN : ");
                        String newIsbn = sc.nextLine();

                        System.out.println("Categories:");

                        for (Category c : Category.values()) {
                            System.out.println(c);
                        }

                        System.out.print("Category : ");
                        Category newCategory =
                                Category.valueOf(sc.nextLine().toUpperCase());

                        Book updateBook = new Book(
                                updateId,
                                newTitle,
                                newAuthor,
                                newIsbn,
                                newCategory,
                                BookStatus.AVAILABLE
                        );

                        library.updateBook(updateBook);

                        break;

                    case 4:

                        System.out.print("Book ID : ");
                        int deleteBook = sc.nextInt();

                        library.removeBook(deleteBook);

                        break;

                    case 5:

                        System.out.print("Member ID : ");
                        int memberId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Name : ");
                        String name = sc.nextLine();

                        System.out.print("Phone : ");
                        String phone = sc.nextLine();

                        System.out.print("Email : ");
                        String email = sc.nextLine();

                        Member member =
                                new Member(
                                        memberId,
                                        name,
                                        phone,
                                        email
                                );

                        library.registerMember(member);

                        break;

                    case 6:

                        library.displayMembers();

                        break;

                    case 7:

                        System.out.print("Member ID : ");
                        int updateMemberId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Name : ");
                        String updateName = sc.nextLine();

                        System.out.print("Phone : ");
                        String updatePhone = sc.nextLine();

                        System.out.print("Email : ");
                        String updateEmail = sc.nextLine();

                        Member updateMember =
                                new Member(
                                        updateMemberId,
                                        updateName,
                                        updatePhone,
                                        updateEmail
                                );

                        library.updateMember(updateMember);

                        break;

                    case 8:

                        System.out.print("Member ID : ");
                        int deleteMember = sc.nextInt();

                        library.deleteMember(deleteMember);

                        break;

                    case 9:

                        System.out.print("Enter Title : ");

                        String searchTitle = sc.nextLine();

                        library.searchByTitle(searchTitle)
                                .forEach(System.out::println);

                        break;

                    case 10:

                        System.out.print("Enter Author : ");

                        String searchAuthor = sc.nextLine();

                        library.searchByAuthor(searchAuthor)
                                .forEach(System.out::println);

                        break;

                    case 11:

                        System.out.println("Categories:");

                        for (Category c : Category.values()) {
                            System.out.println(c);
                        }

                        System.out.print("Category : ");

                        Category searchCategory =
                                Category.valueOf(sc.nextLine().toUpperCase());

                        library.searchByCategory(searchCategory)
                                .forEach(System.out::println);

                        break;


                    case 12:

                        System.out.print("Enter Book ID : ");
                        int bookId = sc.nextInt();

                        System.out.print("Enter Member ID : ");
                        memberId = sc.nextInt();

                        library.issueBook(bookId, memberId);

                        break;

                    case 13:

                        System.out.print("Enter Transaction ID : ");
                        int transactionId = sc.nextInt();

                        library.returnBook(transactionId);

                        break;

                    case 14:

                        library.displayTransactions();

                        break;

                    case 15:

                        System.out.println("Thank You for using Library Management System.");
                        System.exit(0);

                        break;

                    default:

                        System.out.println("Invalid Choice.");

                }

            } catch (Exception e) {

                System.out.println("\nError : " + e.getMessage());

            }

        }

    }

}