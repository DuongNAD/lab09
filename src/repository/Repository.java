package repository;

import java.util.ArrayList;
import java.util.List;
import model.Author;
import model.Book;

public class Repository {
    private final List<Book> bookList = new ArrayList<>();
    private final List<Author> authorList = new ArrayList<>();

    public Repository() {
        seedAuthors();
        seedBooks();
    }

    private void seedAuthors() {
        authorList.add(new Author("A001", "Nguyen Nhat Anh"));
        authorList.add(new Author("A002", "To Hoai"));
        authorList.add(new Author("A003", "Nam Cao"));
        authorList.add(new Author("A004", "J.K. Rowling"));
        authorList.add(new Author("A005", "Haruki Murakami"));
        authorList.add(new Author("A006", "Dan Brown"));
        authorList.add(new Author("A007", "Paulo Coelho"));
        authorList.add(new Author("A008", "Stephen King"));
        authorList.add(new Author("A009", "Agatha Christie"));
        authorList.add(new Author("A010", "Ernest Hemingway"));
    }

    private void seedBooks() {
        bookList.add(new Book("B001", "Cho Toi Xin Mot Ve Di Tuoi Tho", 75.5, "A001"));
        bookList.add(new Book("B002", "Mat Biec", 88.0, "A001"));
        bookList.add(new Book("B003", "De Men Phieu Luu Ky", 65.0, "A002"));
        bookList.add(new Book("B004", "Chi Pheo", 55.0, "A003"));
        bookList.add(new Book("B005", "Harry Potter and the Philosopher's Stone", 150.0, "A004"));
        bookList.add(new Book("B006", "Norwegian Wood", 120.0, "A005"));
        bookList.add(new Book("B007", "The Da Vinci Code", 135.0, "A006"));
        bookList.add(new Book("B008", "The Alchemist", 95.0, "A007"));
        bookList.add(new Book("B009", "The Shining", 110.0, "A008"));
        bookList.add(new Book("B010", "Murder on the Orient Express", 105.0, "A009"));
    }

    public List<Book> getAllBooks() {
        return bookList;
    }

    public List<Author> getAllAuthors() {
        return authorList;
    }

    public Book findBookByIsbn(String isbn) {
        for (Book book : bookList) {
            if (book.getIsbn().equalsIgnoreCase(isbn.trim())) {
                return book;
            }
        }
        return null;
    }

    public Author findAuthorById(String authorID) {
        for (Author author : authorList) {
            if (author.getAuthorID().equalsIgnoreCase(authorID.trim())) {
                return author;
            }
        }
        return null;
    }

    public Author findAuthorByName(String name) {
        for (Author author : authorList) {
            if (author.getName().equalsIgnoreCase(name.trim())) {
                return author;
            }
        }
        return null;
    }

    public boolean hasBookOfAuthor(String authorID) {
        for (Book book : bookList) {
            if (book.getAuthorID().equalsIgnoreCase(authorID)) {
                return true;
            }
        }
        return false;
    }

    public void addBook(Book book) {
        bookList.add(book);
    }

    public void deleteBook(Book book) {
        bookList.remove(book);
    }

    public void deleteAuthor(Author author) {
        authorList.remove(author);
    }

    public int countBooks() {
        return bookList.size();
    }

    public int countAuthors() {
        return authorList.size();
    }
}
