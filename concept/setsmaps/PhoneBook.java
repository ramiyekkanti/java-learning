package concept.setsmaps;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PhoneBook {
    private final Map<String, String> contacts;
    public PhoneBook(){
        contacts = new HashMap<>();
    }

    public String put(String name, String pnumber){
        return contacts.put(name, pnumber);
    }

    public String find(String name){
        return contacts.getOrDefault(name, "Not found");
    }

    public boolean remove(String name){
        String pnumber = contacts.remove(name);
        return pnumber != null;
    }

    public int size(){
        return contacts.size();
    }

    public List<String> namesSorted(){
        List<String> names = new ArrayList<>(contacts.keySet());
        Collections.sort(names);
        return names;
    }

}
