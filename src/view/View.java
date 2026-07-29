package view;

import java.util.List;
import java.util.Map;
import java.util.Scanner;
import message.Message;
import model.Author;
import model.Book;

public class View {
    private final Scanner scanner = new Scanner(System.in);

    public int displayMainMenu() {
        System.out.println();
        System.out.println(Message.MENU_TITLE);
        System.out.println(Message.MENU_SHOW_LIST);
        System.out.println(Message.MENU_ADD_BOOK);
        System.out.println(Message.MENU_UPDATE_BOOK);
        System.out.println(Message.MENU_DELETE_BOOK);
        System.out.println(Message.MENU_SEARCH_BOOK);
        System.out.println(Message.MENU_DELETE_AUTHOR);
        System.out.println(Message.MENU_STORE_DATA);
        System.out.println(Message.MENU_QUIT);
        return readChoice();
    }

    public int displaySearchMenu() {
        System.out.println();
        System.out.println(Message.SUB_MENU_TITLE);
        System.out.println(Message.SUB_MENU_BY_BOOK_NAME);
        System.out.println(Message.SUB_MENU_BY_AUTHOR_NAME);
        System.out.println(Message.SUB_MENU_BACK);
        return readChoice();
    }

    private int readChoice() {
        System.out.print(Message.PROMPT_CHOICE);
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public String input(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    public boolean confirm(String prompt) {
        while (true) {
            System.out.print(prompt);
            String answer = scanner.nextLine().trim();
            if (answer.equalsIgnoreCase("Y")) {
                return true;
            }
            if (answer.equalsIgnoreCase("N")) {
                return false;
            }
            System.out.println(Message.PROMPT_YES_NO);
        }
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }

    public void displayBookList(List<Book> bookList, Map<String, String> authorNames) {
        System.out.println(Message.HEADER_BOOK_LIST);
        for (Book book : bookList) {
            System.out.println(book.getIsbn() + " | " + book.getTitle() + " | " + book.getPrice()
                    + " | " + book.getAuthorID() + " | "
                    + authorNames.getOrDefault(book.getAuthorID(), Message.UNKNOWN_AUTHOR));
        }
    }

    public void displayBookDetail(Book book, String authorName) {
        System.out.println(Message.HEADER_BOOK_DETAIL);
        System.out.println("  ISBN     : " + book.getIsbn());
        System.out.println("  Title    : " + book.getTitle());
        System.out.println("  Price    : " + book.getPrice());
        System.out.println("  AuthorID : " + book.getAuthorID() + " - " + authorName);
    }

    public void displayAuthorList(List<Author> authorList) {
        System.out.println(Message.HEADER_AUTHOR_LIST);
        for (Author author : authorList) {
            System.out.println("  " + author.getAuthorID() + " - " + author.getName());
        }
    }
}
