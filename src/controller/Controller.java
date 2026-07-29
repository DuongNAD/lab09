package controller;

import dto.RequestDTO;
import dto.ResponseDTO;
import java.util.List;
import message.Message;
import model.Book;
import service.Service;
import view.View;

public class Controller {
    private final View view = new View();
    private final Service service = new Service();

    public void run() {
        while (true) {
            switch (view.displayMainMenu()) {
                case 1:
                    showBookList();
                    break;
                case 2:
                    addBook();
                    break;
                case 3:
                    updateBook();
                    break;
                case 4:
                    deleteBook();
                    break;
                case 5:
                    searchBook();
                    break;
                case 6:
                    deleteAuthor();
                    break;
                case 7:
                    storeData();
                    break;
                case 8:
                    quit();
                    return;
                default:
                    view.displayMessage(Message.ERR_INVALID_CHOICE);
            }
        }
    }

    private void showBookList() {
        List<Book> bookList = service.getBookList();
        if (bookList.isEmpty()) {
            view.displayMessage(Message.ERR_LIST_EMPTY);
            return;
        }
        view.displayBookList(bookList, service.getAuthorNames());
    }

    private void addBook() {
        String isbn = inputIsbn();
        String title = inputTitle();
        String price = inputPrice();

        view.displayAuthorList(service.getAuthorList());
        String authorID = inputAuthorId();

        ResponseDTO response = service.addBook(new RequestDTO(isbn, title, price, authorID));
        view.displayMessage(response.getMessage());
    }

    private void updateBook() {
        String isbn = view.input(Message.PROMPT_ISBN);
        Book book = service.findBookByIsbn(isbn);
        if (book == null) {
            view.displayMessage(Message.ERR_BOOK_NOT_FOUND);
            return;
        }
        view.displayBookDetail(book, service.getAuthorName(book.getAuthorID()));

        String title = view.input(Message.PROMPT_NEW_TITLE);

        String price = view.input(Message.PROMPT_NEW_PRICE);
        if (!price.isEmpty() && service.validatePrice(price) != null) {
            view.displayMessage(Message.ERR_PRICE_KEEP_OLD);
            price = "";
        }

        view.displayAuthorList(service.getAuthorList());
        String authorID = view.input(Message.PROMPT_NEW_AUTHOR_ID);
        if (!authorID.isEmpty() && service.validateAuthorId(authorID) != null) {
            view.displayMessage(Message.ERR_AUTHOR_ID_KEEP_OLD);
            authorID = "";
        }

        ResponseDTO response = service.updateBook(new RequestDTO(isbn, title, price, authorID));
        view.displayMessage(response.getMessage());
    }

    private void deleteBook() {
        String isbn = view.input(Message.PROMPT_ISBN);
        Book book = service.findBookByIsbn(isbn);
        if (book == null) {
            view.displayMessage(Message.ERR_BOOK_NOT_FOUND);
            return;
        }
        view.displayBookDetail(book, service.getAuthorName(book.getAuthorID()));
        if (!view.confirm(Message.CONFIRM_DELETE_BOOK)) {
            view.displayMessage(Message.MSG_DELETE_CANCELLED);
            return;
        }
        view.displayMessage(service.deleteBook(isbn).getMessage());
    }

    private void searchBook() {
        while (true) {
            switch (view.displaySearchMenu()) {
                case 1:
                    showSearchResult(service.searchByBookName(
                            view.input(Message.PROMPT_BOOK_NAME_SEARCH)));
                    break;
                case 2:
                    showSearchResult(service.searchByAuthorName(
                            view.input(Message.PROMPT_AUTHOR_NAME_SEARCH)));
                    break;
                case 3:
                    return;
                default:
                    view.displayMessage(Message.ERR_INVALID_CHOICE);
            }
        }
    }

    private void showSearchResult(List<Book> result) {
        if (result.isEmpty()) {
            view.displayMessage(Message.ERR_NO_RESULT);
            return;
        }
        view.displayBookList(result, service.getAuthorNames());
    }

    private void deleteAuthor() {
        view.displayAuthorList(service.getAuthorList());
        String name = view.input(Message.PROMPT_AUTHOR_NAME_DELETE);

        String error = service.checkAuthorDeletable(name);
        if (error != null) {
            view.displayMessage(error);
            return;
        }
        if (!view.confirm(Message.CONFIRM_DELETE_AUTHOR)) {
            view.displayMessage(Message.MSG_DELETE_CANCELLED);
            return;
        }
        view.displayMessage(service.deleteAuthor(name).getMessage());
    }

    private void storeData() {
        view.displayMessage(service.storeData().getMessage());
    }

    private void quit() {
        view.displayMessage(Message.MSG_EXITING);
    }

    private String inputIsbn() {
        while (true) {
            String value = view.input(Message.PROMPT_ISBN);
            String error = service.validateNewIsbn(value);
            if (error == null) {
                return value;
            }
            view.displayMessage(error);
        }
    }

    private String inputTitle() {
        while (true) {
            String value = view.input(Message.PROMPT_TITLE);
            String error = service.validateTitle(value);
            if (error == null) {
                return value;
            }
            view.displayMessage(error);
        }
    }

    private String inputPrice() {
        while (true) {
            String value = view.input(Message.PROMPT_PRICE);
            String error = service.validatePrice(value);
            if (error == null) {
                return value;
            }
            view.displayMessage(error);
        }
    }

    private String inputAuthorId() {
        while (true) {
            String value = view.input(Message.PROMPT_AUTHOR_ID);
            String error = service.validateAuthorId(value);
            if (error == null) {
                return value;
            }
            view.displayMessage(error);
        }
    }
}
