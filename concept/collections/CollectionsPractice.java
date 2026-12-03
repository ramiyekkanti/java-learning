package concept.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

public class CollectionsPractice {
    public static void main(String[] args){
        // Todo List Class
        TodoList t = new TodoList();
        System.out.println(t.add("Buy milk"));
        System.out.println(t.add("  buy MILK "));
        System.out.println(t.add("   "));
        System.out.println(t.add("Study Java"));
        System.out.println(t.getTasks());
        System.out.println(t.remove("Call mom"));
        System.out.println(t.remove("buy milk"));
        System.out.println(t.size());

        try{
            t.getTasks().add("Hack");
        }catch(UnsupportedOperationException e){
            System.out.println("Read-only");
        }

        removeDemo();

        List<Integer> data = new ArrayList<>(List.of(3, -1, -2, 5, -4, 6));
        removeNegatives(data);
        System.out.println(data);
        System.out.println(crashDemo());

        // Student Class
        List<Student> roster = new ArrayList<>();
        roster.add(new Student("Asha", 72));
        roster.add(new Student("Ravi", 85));
        roster.add(new Student("Meena", 72));
        roster.add(new Student("Kiran", 90));
        roster.sort(new ByMarksDescending());

        for(Student s : roster){
            System.out.println(s);
        }
        System.out.println("---");
        roster.sort(new ByName());
        for (Student s : roster) {
            System.out.println(s);
        }

        listKinds();

        // Product Class
        List<Product> products = new ArrayList<>();
        products.add(new Product("P1", "Pen"));
        products.add(new Product("P2", "Book"));
        products.add(new Product("P3", "Bag"));
        System.out.println(products.contains(new Product("P2", "anything")));
        System.out.println(products.indexOf(new Product("P3", "x")));
        System.out.println(products.remove(new Product("P1", "x")));
        System.out.println(products.size());
        System.out.println(products.contains(new Product("P1", "Pen")));

        // Ticket Counter Class
        TicketCounter c = new TicketCounter();
        c.join("Asha");
        c.join("Ravi");
        c.join("Meena");
        System.out.println(c.peek());
        System.out.println(c.serveNext());
        System.out.println(c.waiting());
        System.out.println(c.serveNext());
        System.out.println(c.serveNext());
        System.out.println(c.serveNext());
        System.out.println(c.peek());
        System.out.println(c.waiting());
    }
    
    // Helper Methods
    public static void removeDemo(){
        List<Integer> numbers = new ArrayList<>(List.of(10, 20, 30, 40));
        numbers.remove(1);
        System.out.println(numbers);

        numbers.remove(Integer.valueOf(40));
        System.out.println(numbers);

        List<Integer> list2 = new ArrayList<>(List.of(1, 2, 3));
        list2.remove(Integer.valueOf(1));
        System.out.println(list2);
    }

    public static void removeNegatives(List<Integer> list){
        Iterator<Integer> it = list.iterator();
        while(it.hasNext()){
            Integer n = it.next();
            if(n < 0){
                it.remove();
            }
        }
    }
    
    public static String crashDemo(){
        List<Integer> data = new ArrayList<>(List.of(1, -2, -3, 4));

        try{
            for(Integer num : data){
                if(num < 0){
                    data.remove(num);
                }
            }
        }catch(ConcurrentModificationException e){
            return e.getClass().getSimpleName();
        }
        return "No exception";
    }

    public static void listKinds(){
        // Experiment 1
        List<Integer> list1 = List.of(1, 2, 3);
        try{
            list1.add(4);
        }catch(UnsupportedOperationException e){
            System.out.println(e.getClass().getSimpleName());
        }

        // Experiment 2
        List<Integer> list2 = Arrays.asList(1, 2, 3);
        list2.set(0, 9);
        System.out.println(list2);

        // Experiment 3
        try{
            list2.add(4);
        }catch(UnsupportedOperationException e){
            System.out.println(e.getClass().getSimpleName());
        }

        // Experiment 4
        List<Integer> list3 = new ArrayList<>(List.of(1, 2, 3));
        list3.add(4);
        System.out.println(list3);
    }
}
