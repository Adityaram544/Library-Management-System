package model;

import java.util.List;
import java.util.ArrayList;

public class Member extends Person{

    private List<Book> borrowedBooks;

    public Member(){
        borrowedBooks = new ArrayList<>();
    }

    public Member(int id, String name, String phone, String email) {
        super(id, name, phone, email);
        borrowedBooks = new ArrayList<>();
    }

    public List<Book> getBorrowedBooks(){
        return borrowedBooks;
    }

    public void setBorrowedBooks(List<Book> borrowedBooks){
        this.borrowedBooks=borrowedBooks;
    }

    @Override
    public String toString() {
        return super.toString() + "\nBorrowed Books : " + borrowedBooks.size();
    }
}
