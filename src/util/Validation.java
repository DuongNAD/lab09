package util;

public class Validation {
    public static boolean isNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }

    public static boolean isValidIsbn(String isbn) {
        return isNotEmpty(isbn);
    }

    public static boolean isValidTitle(String title) {
        return isNotEmpty(title);
    }

    public static boolean isValidPrice(String price) {
        if (!isNotEmpty(price)) {
            return false;
        }
        try {
            return Double.parseDouble(price.trim()) > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static boolean isValidAuthorIdFormat(String authorID) {
        return isNotEmpty(authorID);
    }
}
