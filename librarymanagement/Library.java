package com.liberarymanagement;


import java.util.ArrayList;
import java.util.List;

public class Library {
    private List<Book> books;
    private List<User> users;

    public Library() {
        books = new ArrayList<>();
        users = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added: " + book.getTitle());
    }

    public void addUser(User user) {
        users.add(user);
        System.out.println("User added: " + user.getName());
    }

    public void issueBook(int bookId, int userId) {
        Book book = findBook(bookId);
        User user = findUser(userId);

        if (book == null) {
            System.out.println("Book not found!");
            return;
        }

        if (user == null) {
            System.out.println("User not found!");
            return;
        }

        if (book.isIssued()) {
            System.out.println("Sorry, this book is already issued.");
        } else {
            book.issueBook();
            System.out.println("Book '" + book.getTitle() + "' issued to " + user.getName());
        }
    }

    public void returnBook(int bookId) {
        Book book = findBook(bookId);

        if (book == null) {
            System.out.println("Book not found!");
            return;
        }

        if (!book.isIssued()) {
            System.out.println("Book is not currently issued.");
        } else {
            book.returnBook();
            System.out.println("Book '" + book.getTitle() + "' returned successfully.");
        }
    }

    public void showAllBooks() {
        System.out.println("\nList of Books:");
        for (Book b : books) {
            System.out.println(b);
        }
    }

    private Book findBook(int id) {
        for (Book b : books) {
            if (b.getId() == id) return b;
        }
        return null;
    }

    private User findUser(int id) {
        for (User u : users) {
            if (u.getUserId() == id) return u;
        }
        return null;
    }
}
