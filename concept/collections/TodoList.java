package concept.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Iterator;

public class TodoList {
    private final List<String> tasks;
    public TodoList(){
        tasks = new ArrayList<>();
    }

    public boolean add(String text){
        if (text == null || text.isBlank()) return false;
        text = text.trim();
        
        for(String task : tasks){
            if(task.trim().equalsIgnoreCase(text)){
                return false;
            }
        }
        tasks.add(text);
        return true;
    }

    public boolean remove(String text){
        if (text == null || text.isBlank()) return false;
        text = text.trim();
        Iterator<String> it = tasks.iterator();
        while(it.hasNext()){
            String task = it.next();
            if(task.trim().equalsIgnoreCase(text)){
                it.remove();
                return true;
            }
        }
        return false;
    }

    public int size(){
        return tasks.size();
    }

    public List<String> getTasks(){
        return Collections.unmodifiableList(tasks);
    }
}
