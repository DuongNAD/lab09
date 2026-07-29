package message;

public class Message {
    public static final String MENU_TITLE = "====== HKT BOOK STORE MANAGEMENT ======";
    public static final String MENU_SHOW_LIST = "1. Show the book list";
    public static final String MENU_ADD_BOOK = "2. Add new book";
    public static final String MENU_UPDATE_BOOK = "3. Update book";
    public static final String MENU_DELETE_BOOK = "4. Delete book";
    public static final String MENU_SEARCH_BOOK = "5. Search book";
    public static final String MENU_DELETE_AUTHOR = "6. Delete author";
    public static final String MENU_STORE_DATA = "7. Store data";
    public static final String MENU_QUIT = "8. Others - Quit";
    public static final String PROMPT_CHOICE = "Please choose one option: ";

    public static final String SUB_MENU_TITLE = "------ SEARCH BOOK ------";
    public static final String SUB_MENU_BY_BOOK_NAME = "1. Search by book name";
    public static final String SUB_MENU_BY_AUTHOR_NAME = "2. Search by author name";
    public static final String SUB_MENU_BACK = "3. Back to main menu";

    public static final String PROMPT_ISBN = "Enter ISBN: ";
    public static final String PROMPT_TITLE = "Enter title: ";
    public static final String PROMPT_PRICE = "Enter price: ";
    public static final String PROMPT_AUTHOR_ID = "Enter authorID: ";
    public static final String PROMPT_NEW_TITLE = "Enter new title (blank to keep): ";
    public static final String PROMPT_NEW_PRICE = "Enter new price (blank to keep): ";
    public static final String PROMPT_NEW_AUTHOR_ID = "Enter new authorID (blank to keep): ";
    public static final String PROMPT_BOOK_NAME_SEARCH = "Enter book name to search: ";
    public static final String PROMPT_AUTHOR_NAME_SEARCH = "Enter author name to search: ";
    public static final String PROMPT_AUTHOR_NAME_DELETE = "Enter author name to delete: ";
    public static final String CONFIRM_DELETE_BOOK = "Are you sure to delete this book? (Y/N): ";
    public static final String CONFIRM_DELETE_AUTHOR = "Are you sure to delete this author? (Y/N): ";
    public static final String PROMPT_YES_NO = "Please enter Y or N.";

    public static final String HEADER_BOOK_LIST = "ISBN | Title | Price | AuthorID | Author name";
    public static final String HEADER_AUTHOR_LIST = "Available authors:";
    public static final String HEADER_BOOK_DETAIL = "Current book information:";
    public static final String UNKNOWN_AUTHOR = "Unknown";

    public static final String ERR_INVALID_CHOICE = "Invalid choice. Please try again.";
    public static final String ERR_ISBN_INVALID = "ISBN cannot be empty.";
    public static final String ERR_ISBN_EXIST = "This ISBN already exists in the store.";
    public static final String ERR_TITLE_EMPTY = "Title cannot be empty.";
    public static final String ERR_PRICE_INVALID = "Price must be a positive number.";
    public static final String ERR_PRICE_KEEP_OLD = "Invalid price, keeping old price.";
    public static final String ERR_AUTHOR_ID_INVALID = "AuthorID cannot be empty.";
    public static final String ERR_AUTHOR_ID_NOT_EXIST = "This authorID does not exist.";
    public static final String ERR_AUTHOR_ID_KEEP_OLD =
            "This authorID does not exist, keeping old author.";
    public static final String ERR_BOOK_NOT_FOUND = "Book not found.";
    public static final String ERR_AUTHOR_NOT_FOUND = "Author not found.";
    public static final String ERR_AUTHOR_HAS_BOOK =
            "This author has a book in the store, you cannot delete this author";
    public static final String ERR_NO_RESULT = "No book found.";
    public static final String ERR_LIST_EMPTY = "The book list is empty.";

    public static final String MSG_ADD_SUCCESS = "Add new book successfully!";
    public static final String MSG_UPDATE_SUCCESS = "Update book successfully!";
    public static final String MSG_DELETE_SUCCESS = "Delete book successfully!";
    public static final String MSG_DELETE_AUTHOR_SUCCESS = "Delete author successfully!";
    public static final String MSG_DELETE_CANCELLED = "Delete cancelled.";
    public static final String MSG_STORE_SUCCESS = "Store data successfully!";
    public static final String MSG_EXITING = "Exiting program. Goodbye!";
}
