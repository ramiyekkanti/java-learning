package concept.equality;

import java.util.Objects;

public class Book {
    private final String isbn;
    private final String title;
    private final double price;

    public Book(String isbn, String title, double price){
        this.isbn = Objects.requireNonNull(isbn);
        this.title = title;
        this.price = price;
    }

    @Override
    public boolean equals(Object obj){
        if(this == obj) return true;
        else if(obj == null || this.getClass() != obj.getClass())
            return false;

        Book other = (Book) obj;
        return Objects.equals(this.isbn, other.isbn);
    }

    @Override
    public int hashCode(){
        return Objects.hash(isbn);
    }

    @Override
    public String toString(){
        return "Book: [" + isbn + ", " + title + ", " + price + "]";
    }
}
