package concept.collections;

import java.util.Objects;

public class Product {
    private final String code;
    private final String name;
    
    public Product(String code, String name){
        this.code = code;
        this.name = name;
    }

    @Override
    public boolean equals(Object obj){
        if(this == obj) return true;
        else if(obj == null || this.getClass() != obj.getClass()) return false;
        
        Product other = (Product) obj;
        return Objects.equals(this.code, other.code);
    }
    @Override
    public int hashCode(){
        return Objects.hash(code);
    }
}
