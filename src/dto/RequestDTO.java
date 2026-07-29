package dto;

public class RequestDTO {
    private final String isbn;
    private final String title;
    private final String price;
    private final String authorID;

    public RequestDTO(String isbn, String title, String price, String authorID) {
        this.isbn = isbn;
        this.title = title;
        this.price = price;
        this.authorID = authorID;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public String getPrice() {
        return price;
    }

    public String getAuthorID() {
        return authorID;
    }
}
