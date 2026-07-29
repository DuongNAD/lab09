package service;

import dto.RequestDTO;
import dto.ResponseDTO;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import message.Message;
import model.Author;
import model.Book;
import repository.Repository;
import util.Validation;

public class Service {
    private final Repository repository = new Repository();

    public String validateNewIsbn(String isbn) {
        if (!Validation.isValidIsbn(isbn)) {
            return Message.ERR_ISBN_INVALID;
        }
        return repository.findBookByIsbn(isbn) == null ? null : Message.ERR_ISBN_EXIST;
    }

    public String validateTitle(String title) {
        return Validation.isValidTitle(title) ? null : Message.ERR_TITLE_EMPTY;
    }

    public String validatePrice(String price) {
        return Validation.isValidPrice(price) ? null : Message.ERR_PRICE_INVALID;
    }

    public String validateAuthorId(String authorID) {
        if (!Validation.isValidAuthorIdFormat(authorID)) {
            return Message.ERR_AUTHOR_ID_INVALID;
        }
        return repository.findAuthorById(authorID) != null
                ? null : Message.ERR_AUTHOR_ID_NOT_EXIST;
    }

    public List<Book> getBookList() {
        return repository.getAllBooks();
    }

    public List<Author> getAuthorList() {
        return repository.getAllAuthors();
    }

    public Map<String, String> getAuthorNames() {
        Map<String, String> names = new HashMap<>();
        for (Author author : repository.getAllAuthors()) {
            names.put(author.getAuthorID(), author.getName());
        }
        return names;
    }

    public String getAuthorName(String authorID) {
        Author author = repository.findAuthorById(authorID);
        return author == null ? Message.UNKNOWN_AUTHOR : author.getName();
    }

    public Book findBookByIsbn(String isbn) {
        return repository.findBookByIsbn(isbn);
    }

    public List<Book> searchByBookName(String bookName) {
        List<Book> result = new ArrayList<>();
        String keyword = bookName.trim().toLowerCase();
        for (Book book : repository.getAllBooks()) {
            if (book.getTitle().toLowerCase().contains(keyword)) {
                result.add(book);
            }
        }
        return result;
    }

    public List<Book> searchByAuthorName(String authorName) {
        List<Book> result = new ArrayList<>();
        String keyword = authorName.trim().toLowerCase();
        for (Book book : repository.getAllBooks()) {
            Author author = repository.findAuthorById(book.getAuthorID());
            if (author != null && author.getName().toLowerCase().contains(keyword)) {
                result.add(book);
            }
        }
        return result;
    }

    public ResponseDTO addBook(RequestDTO request) {
        Book book = new Book(
                request.getIsbn().trim(),
                request.getTitle().trim(),
                Double.parseDouble(request.getPrice().trim()),
                request.getAuthorID().trim().toUpperCase());
        repository.addBook(book);
        return new ResponseDTO(true, Message.MSG_ADD_SUCCESS);
    }

    public ResponseDTO updateBook(RequestDTO request) {
        Book book = repository.findBookByIsbn(request.getIsbn());
        if (book == null) {
            return new ResponseDTO(false, Message.ERR_BOOK_NOT_FOUND);
        }
        if (Validation.isNotEmpty(request.getTitle())) {
            book.setTitle(request.getTitle().trim());
        }
        if (Validation.isNotEmpty(request.getPrice())) {
            book.setPrice(Double.parseDouble(request.getPrice().trim()));
        }
        if (Validation.isNotEmpty(request.getAuthorID())) {
            book.setAuthorID(request.getAuthorID().trim().toUpperCase());
        }
        return new ResponseDTO(true, Message.MSG_UPDATE_SUCCESS);
    }

    public ResponseDTO deleteBook(String isbn) {
        Book book = repository.findBookByIsbn(isbn);
        if (book == null) {
            return new ResponseDTO(false, Message.ERR_BOOK_NOT_FOUND);
        }
        repository.deleteBook(book);
        return new ResponseDTO(true, Message.MSG_DELETE_SUCCESS);
    }

    public String checkAuthorDeletable(String authorName) {
        Author author = repository.findAuthorByName(authorName);
        if (author == null) {
            return Message.ERR_AUTHOR_NOT_FOUND;
        }
        return repository.hasBookOfAuthor(author.getAuthorID())
                ? Message.ERR_AUTHOR_HAS_BOOK : null;
    }

    public ResponseDTO deleteAuthor(String authorName) {
        String error = checkAuthorDeletable(authorName);
        if (error != null) {
            return new ResponseDTO(false, error);
        }
        repository.deleteAuthor(repository.findAuthorByName(authorName));
        return new ResponseDTO(true, Message.MSG_DELETE_AUTHOR_SUCCESS);
    }

    public ResponseDTO storeData() {
        return new ResponseDTO(true, Message.MSG_STORE_SUCCESS + " ("
                + repository.countBooks() + " book(s), "
                + repository.countAuthors() + " author(s))");
    }
}
