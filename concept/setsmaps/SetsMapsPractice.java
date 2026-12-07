package concept.setsmaps;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;


public class SetsMapsPractice{
    public static void main(String[] args){
        Set<String> java = new HashSet<>(Set.of("Asha", "Ravi", "Meena", "Kiran"));
        Set<String> python = new HashSet<>(Set.of("Ravi", "Kiran", "Anil"));
        System.out.println(both(java, python));
        System.out.println(either(java, python));
        System.out.println(onlyFirst(java, python));
        System.out.println(java.size());

        // Phone Book Class
        PhoneBook b = new PhoneBook();
        System.out.println(b.put("Ravi", "222"));
        System.out.println(b.put("Asha", "111"));
        System.out.println(b.put("Meena", "333"));
        System.out.println(b.put("Asha", "999"));
        System.out.println(b.find("Asha"));
        System.out.println(b.find("Zed"));
        System.out.println(b.namesSorted());
        System.out.println(b.remove("Ravi"));
        System.out.println(b.remove("Ravi"));
        System.out.println(b.size());

        // Log levels
        List<String> levels = List.of("INFO", "ERROR", "INFO", "WARN", "INFO", "ERROR");
        System.out.println(countInOrder(levels));
        System.out.println(countSorted(levels));
        System.out.println(countInOrder(new ArrayList<>()));

        // Employee Class
        List<Employee> staff = List.of(
            new Employee("Asha", "Eng"),
            new Employee("Ravi", "HR"),
            new Employee("Meena", "Eng"),
            new Employee("Kiran", "Ops"),
            new Employee("Anil", "HR")
        );
        System.out.println(groupByDepartment(staff));

        // Inventory Class
        Inventory inv = new Inventory();
        inv.add("pen", 10);
        inv.add("pen", 5);
        inv.add("book", 2);
        System.out.println(inv.quantity("pen"));
        System.out.println(inv.quantity("ruler"));
        System.out.println(inv.remove("pen", 20));
        System.out.println(inv.remove("pen", 15));
        System.out.println(inv.quantity("pen"));
        System.out.println(inv.distinctItems());
        System.out.println(inv.remove("ruler", 1));
        try{
            inv.add("pen", 0);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        // Coordinate Class
        Map<Coordinate, String> places = new HashMap<>();
        places.put(new Coordinate(1, 2), "Home");
        places.put(new Coordinate(3, 4), "Office");
        System.out.println(places.get(new Coordinate(1, 2)));
        System.out.println(places.get(new Coordinate(9, 9)));
        System.out.println(places.containsKey(new Coordinate(3, 4)));
        Set<Coordinate> visited = new HashSet<>();
        System.out.println(visited.add(new Coordinate(1, 2)));
        System.out.println(visited.add(new Coordinate(1, 2)));
        System.out.println(visited.size());

        iterationDemo();
    }

    // Helper Methods
    public static void iterationDemo(){
        Map<String, Integer> map = new TreeMap<>();
        map.put("a", 1);
        map.put("b", 2);
        map.put("c", 3);
        map.put("d", 0);

        System.out.println(map.keySet());
        System.out.println(map.values());

        for(Map.Entry<String, Integer> entry : map.entrySet()){
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        int sum = 0;
        for(int val : map.values()){
            sum += val;
        }
        System.out.println("Sum: " + sum);

        Iterator<Map.Entry<String, Integer>> it = map.entrySet().iterator();
        
        while(it.hasNext()){
            Map.Entry<String, Integer> entry = it.next();
            if(entry.getValue() < 2){
                it.remove();
            }
        }
        System.out.println(map);

        System.out.println(map.getOrDefault("z", -1));
        System.out.println(map.containsKey("b"));
        System.out.println(map.containsValue(3));
    }

    public static Map<String, Integer> countSorted(List<String> levels){
        Map<String, Integer> map = new TreeMap<>();

        for(String level : levels){
            map.put(level, map.getOrDefault(level, 0) + 1);
        }
        return map;
    }

    public static Map<String, Integer> countInOrder(List<String> levels){
        Map<String, Integer> map = new LinkedHashMap<>();
        
        for(String level : levels){
            map.put(level, map.getOrDefault(level, 0) + 1);
        }
        return map;
    }

    public static Set<String> both(Set<String> a, Set<String> b){
        Set<String> orderedSet = new TreeSet<>(a);
        orderedSet.retainAll(b);
        return orderedSet;
    }

    public static Set<String> either(Set<String> a, Set<String> b){
        Set<String> orderedSet = new TreeSet<>(a);
        orderedSet.addAll(b);
        return orderedSet;
    }

    public static Set<String> onlyFirst(Set<String> a, Set<String> b){
        Set<String> orderedSet = new TreeSet<>(a);
        orderedSet.removeAll(b);
        return orderedSet;
    }

    public static Map<String, List<String>> groupByDepartment(List<Employee> staff){
        Map<String, List<String>> map = new TreeMap<>();
        for(Employee e : staff){
            List<String> list = map.get(e.getDepartment());

            if(list == null){
                list = new ArrayList<>(); 
                map.put(e.getDepartment(), list);
            }
            list.add(e.getName());
        }
        return map;
    }
}