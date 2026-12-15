package concept.lambdas;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class LambdaPractice {
    public static void main(String[] args){
        List<Product> products = new ArrayList<>(
            List.of(
                new Product("Pen", 10, 4),
                new Product("Book", 250, 5),
                new Product("Bag", 500, 3),
                new Product("Pencil", 10, 5),
                new Product("Eraser", 5, 4)
            )
        );

        products.sort(
            Comparator
            .comparingInt(Product::getPrice)
            .thenComparing(Product::getName)
        );
        products.forEach(product -> System.out.println(product));
        System.out.println("---");

        products.sort(
            Comparator
            .comparingInt(Product::getRating)
            .reversed()
            .thenComparing(Product::getName)
        );
        products.forEach(product -> System.out.println(product));

        products = new ArrayList<>(
            List.of(
                new Product("Pen", 10, 4),
                new Product("Book", 250, 5),
                new Product("Bag", 500, 3),
                new Product("Pencil", 10, 5),
                new Product("Eraser", 5, 4)
            )
        );

        Predicate<Product> cheap = product -> product.getPrice() <= 10;
        Predicate<Product> topRated = product -> product.getRating() == 5;
        System.out.println(names(select(products, cheap)));
        System.out.println(names(select(products, topRated)));
        System.out.println(names(select(products, cheap.and(topRated))));
        System.out.println(names(select(products, cheap.negate())));

        List<String> raw = List.of("  java ", "spring");
        System.out.println(transform(raw, String::toUpperCase));
        System.out.println(transform(raw, String::trim));
        Function<String, String> toUpperCase = name -> name.toUpperCase();
        Function<String, String> trim = name -> name.trim();
        Function<String, String> addHash = name -> "#" + name;
        System.out.println(transform(raw, trim.andThen(toUpperCase)));
        System.out.println(transform(raw, trim.andThen(addHash)));
        System.out.println(raw);

        System.out.println(finalPrice(1000, ruleFor("TEN")));
        System.out.println(finalPrice(1000, ruleFor("FLAT")));
        System.out.println(finalPrice(1000, ruleFor("NONE")));
        System.out.println(finalPrice(1000, ruleFor("XYZ")));
        System.out.println(finalPrice(30, ruleFor("FLAT")));

        collectionsDemo();
        methodRefs();

        Supplier<String> g1 = makeGreeter("Asha");
        Supplier<String> g2 = makeGreeter("Ravi");
        System.out.println(g1.get());
        System.out.println(g2.get());
        System.out.println(g1.get());

        countDemo();

        Notifier n = new Notifier();
        List<String> log = new ArrayList<>();
        n.subscribe(msg -> System.out.println("Email: " + msg));
        n.subscribe(msg -> System.out.println("SMS: " + msg.toUpperCase()));
        n.subscribe(log::add);
        System.out.println(n.count());
        n.send("Order placed");
        n.send("Order shipped");
        System.out.println(log);
    }

    // Helper Methods
    public static void countDemo(){
        List<String> list = List.of("a", "b", "c");
        int[] count = {0};
        list.forEach(item -> count[0]++);
        System.out.println(count[0]);
        
    }
    public static Supplier<String> makeGreeter(String name){
        Supplier<String> supply = () -> "Hello, " + name + "!"; 
        return supply;
    }

    public static void methodRefs(){
        Function<String, Integer> func1 = Integer::valueOf;
        System.out.println(func1.apply("42"));
        String text2 = "Hello, ";
        Function<String, String> func2 = text2::concat;
        System.out.println(func2.apply("Rami"));
        Function<String, String> func3 = String::toUpperCase;
        System.out.println(func3.apply("java"));
        Supplier<List<String>> supply = ArrayList::new;
        List<String> suppliedList = supply.get();
        suppliedList.add("x");
        System.out.println(suppliedList);

        List<String> changeableList = supply.get();
        changeableList.add("banana");
        changeableList.add("Apple");
        changeableList.add("cherry");
        changeableList.sort(String::compareToIgnoreCase);
        System.out.println(changeableList);

        List<String> elementList = new ArrayList<>(List.of("a", "b"));
        elementList.forEach(System.out::println);


    }

    public static void collectionsDemo(){
        List<Integer> list = new ArrayList<>(List.of(5, -3, 8, -1, 4));
        list.removeIf(n -> n < 0);
        System.out.println(list);
        list.replaceAll(n -> n * 2);
        System.out.println(list);
        list.sort(Comparator.comparingInt((Integer n) -> n).reversed());
        System.out.println(list);
        list.forEach(item -> System.out.println("Item: " + item));

        Map<String, Integer> map = new LinkedHashMap<>();
        map.merge("to", 1, (oldVal, newVal) -> oldVal + newVal);
        map.merge("be", 1, (oldVal, newVal) -> oldVal + newVal);
        map.merge("or", 1, (oldVal, newVal) -> oldVal + newVal);
        map.merge("not", 1, (oldVal, newVal) -> oldVal + newVal);
        map.merge("to", 1, (oldVal, newVal) -> oldVal + newVal);
        map.merge("be", 1, (oldVal, newVal) -> oldVal + newVal);
        System.out.println(map);

        Map<Integer, List<String>> newMap = new TreeMap<>();
        List<String> words = List.of("to", "be", "or", "not", "to", "be");
        words.forEach((word) -> {
            newMap.merge(word.length(), new ArrayList<>(List.of(word)), (oldList, newList) -> {
                oldList.addAll(newList);
                return oldList;
            });
        });
        System.out.println(newMap);
    }

    public static int finalPrice(int price, PriceRule rule){
        return rule.priceCalculator(price);
    }

    public static PriceRule ruleFor(String code){
        Map<String, PriceRule> map = new HashMap<>(
            Map.of(
                "TEN",  price -> price - (price * 10 / 100),
                "FLAT", price -> Math.max(0, price - 50), 
                "NONE", price -> price
            )
        );
        return map.getOrDefault(code, map.get("NONE"));
    }

    public static List<Product> select(List<Product> products, Predicate<Product> condition){
        List<Product> newList = new ArrayList<>();
        products.forEach(product -> {
            if(condition.test(product)){
                newList.add(product);
            }
        });
        return newList;
    }

    public static List<String> names(List<Product> list){
        List<String> nameList = new ArrayList<>();
        list.forEach(product -> nameList.add(product.getName()));
        return nameList;
    }

    public static List<String> transform(List<String> items, Function<String, String> rule){
        List<String> newList = new ArrayList<>();
        items.forEach(item -> {
            newList.add(rule.apply(item));
        });
        return newList;
    }
}

