package concept.lambdas2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class LambdaPractice2 {
    public static void main(String[] args){
        List<Task> tasks = new ArrayList<>(List.of(
            new Task("Write report", 3, 5),
            new Task("Fix bug", 5, 1),
            new Task("Email client", 2, 1),
            new Task("Plan trip", 1, 10),
            new Task("Review code", 5, 3),
            new Task("Pay bill", 4, 1)
        ));
        
        // Order 1: fewest days left first; ties: higher priority first
        tasks.sort(Comparator.comparingInt(Task::getDaysLeft)
        .thenComparing(Comparator.comparingInt(Task::getPriority).reversed()));
        tasks.forEach(task -> System.out.println(task));
        System.out.println("---");

        // Order 2: title A to Z, ignoring letter case
        tasks.sort(Comparator.comparing(task -> task.getTitle(), (a, b) -> a.compareToIgnoreCase(b)));
        tasks.forEach(task -> System.out.println(task));
        System.out.println("---");
        
        // Order 3: highest priority first; ties: title A to Z
        tasks.sort(Comparator.comparingInt((Task task) -> task.getPriority()).reversed()
        .thenComparing(task -> task.getTitle()));
        tasks.forEach(task -> System.out.println(task));
        System.out.println("---");


        // Exercise 2: Filtering anything
        List<Task> newTasks = new ArrayList<>(List.of(
            new Task("Write report", 3, 5),
            new Task("Fix bug", 5, 1),
            new Task("Email client", 2, 1),
            new Task("Plan trip", 1, 10),
            new Task("Review code", 5, 3),
            new Task("Pay bill", 4, 1)
        ));
        Predicate<Task> urgent = task -> task.getDaysLeft() <= 2;
        Predicate<Task> important = task -> task.getPriority() >= 4;
        System.out.println(mapAll(filter(newTasks, urgent), Task::getTitle));
        System.out.println(mapAll(filter(newTasks, important), Task::getTitle));
        System.out.println(mapAll(filter(newTasks, urgent.and(important)), Task::getTitle));
        System.out.println(mapAll(filter(newTasks, urgent.or(important)), Task::getTitle));
        System.out.println(mapAll(filter(newTasks, urgent.negate()), Task::getTitle));
        System.out.println(filter(List.of("go", "java", "sql", "kotlin"), s -> s.length() > 3));
        System.out.println("---");

        // Exercise 3: Transforming anything
        System.out.println(mapAll(newTasks, Task::getTitle));
        System.out.println(mapAll(newTasks, Task::getDaysLeft));
        System.out.println(mapAll(List.of("go", "java", "kotlin"), String::length));
        System.out.println(mapAll(List.of("3", "1", "2"), Integer::parseInt));
        System.out.println(newTasks.size());
        System.out.println("---");

        // Exercise 4: Validators
        Validator notBlank = text -> !text.isBlank();
        Validator hasDigit = text -> {
            for(int i = 0; i < text.length(); i++){
                if(Character.isDigit(text.charAt(i))){
                    return true;
                }
            }
            return false;
        };
        Validator strong = notBlank.and(minLength(8)).and(hasDigit);
        System.out.println(strong.isValid("abc12345"));
        System.out.println(strong.isValid("abcdefgh"));
        System.out.println(strong.isValid("a1"));
        System.out.println(strong.isValid("   "));
        System.out.println(minLength(3).isValid("abc"));
        
        // Exercise 5: Collections with lambdas
        collectionsRound2();

        // Exercise 6: Four kinds of method reference
        refsRound2();

        // Exercise 7: Behavior that remembers
        Supplier<Integer> c1 = makeCounter();
        Supplier<Integer> c2 = makeCounter();
        System.out.println(c1.get());
        System.out.println(c1.get());
        System.out.println(c1.get());
        System.out.println(c2.get());
        Function<Integer, Integer> triple = makeMultiplier(3);
        System.out.println(triple.apply(5));
        System.out.println(triple.andThen(n -> n + 1).apply(5));

        // Exercise 8: Retrying flaky work
        int[] calls = {0};
        String result = retry(3, () -> {
            calls[0]++;
            if (calls[0] < 3) {
                throw new RuntimeException("flaky");
            }
            return "ok";
        });
        System.out.println(result);
        System.out.println("Calls: " + calls[0]);
        try {
            retry(2, () -> {
                throw new RuntimeException("always");
            });
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }

    }
    
    // Helper Methods
    public static <T> T retry(int attempts, Supplier<T> action){
        for(int i = 0; i < attempts; i++){
            try{
                return action.get();
            }catch(RuntimeException e){
                // Intentionally ignored because we want to retry the action.
            }
        }    
        throw new IllegalStateException("Failed after " + attempts + " attempts");
    }

    public static Function<Integer, Integer> makeMultiplier(int factor){
        return (input) -> {
            return input * factor;
        };
    }

    public static Supplier<Integer> makeCounter(){
        int[] count = {1};
        
        return () -> {
            Integer val = count[0];
            count[0]++;
            return val;
        };
    }


    public static void refsRound2(){
        StringBuilder sb = new StringBuilder();
        List.of("a", "b", "c").forEach(sb::append);
        System.out.println(sb);

        List<String> names = new ArrayList<>(List.of("Meena", "Ravi", "Asha", "Kiran"));
        names.sort(Comparator.comparingInt(String::length)
        .thenComparing(Comparator.naturalOrder()));
        System.out.println(names);

        Function<String, StringBuilder> func = StringBuilder::new;
        StringBuilder builder = func.apply("hello");
        Supplier<StringBuilder> reversed = builder::reverse;
        System.out.println(reversed.get());

        List<String> numbers = List.of("10", "20", "30");
        List<Integer> nums = mapAll(numbers, Integer::parseInt);
        
        AtomicInteger total = new AtomicInteger(0);

        nums.forEach(total::addAndGet);
        System.out.println("Total: " + total);

    }

    public static void collectionsRound2(){
        List<Integer> scores = new ArrayList<>(List.of(35, 72, 90, 40, 98, 55));
        scores.removeIf(score -> score < 40);
        System.out.println(scores);

        scores.replaceAll(score -> {
            if(score + 5 <= 100){
                score = score + 5;
            }else{
                score = 100;
            }
            return score;
        });
        System.out.println(scores);

        scores.sort(Comparator.comparingInt((Integer score) -> score).reversed());
        System.out.println(scores);

        scores.forEach(score -> System.out.println("Score: " + score));

        String sentence = "the cat and the dog and the bird";
        Map<String, Integer> map = new LinkedHashMap<>();
        Arrays.asList(sentence.split(" ")).forEach(word -> {
            map.merge(word, 1, (oldCount, newCount) -> oldCount + newCount);
        });
        System.out.println(map);

        Map<Character, List<String>> nameMap = new TreeMap<>();
        List.of("Asha", "Ravi", "Anil", "Meena", "Mohan", "Kiran")
        .forEach(name -> {
            nameMap.computeIfAbsent(name.charAt(0), key -> new ArrayList<>()).add(name);
        });
        System.out.println(nameMap);
    }

    public static Validator minLength(int n){
        Validator condition = text -> text.length() >= n;
        return condition;
    }

    public static <T> List<T> filter(List<T> list, Predicate<T> rule){
        List<T> newFilteredList = new ArrayList<>();

        list.forEach(element -> {
            if(rule.test(element)){
                newFilteredList.add(element);
            }
        });

        return newFilteredList;
    }

    public static <T, R> List<R> mapAll(List<T> list, Function<T, R> rule){
        List<R> newTransformedList = new ArrayList<>();
        
        list.forEach(element -> {
            newTransformedList.add(rule.apply(element));
        });
        return newTransformedList;
    }
}
