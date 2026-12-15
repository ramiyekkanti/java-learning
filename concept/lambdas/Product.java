package concept.lambdas;

public class Product {
    private final String name;
    private final int price;
    private final int rating;

    public Product(String name, int price, int rating){
        this.name = name;
        this.price = price;
        this.rating = rating;
    }

    @Override
    public String toString(){
        return name + " price=" + price + " rating=" + rating;
    }

    public int getPrice(){
        return price;
    }

    public int getRating(){
        return rating;
    }    
    
    public String getName(){
        return name;
    }
}
