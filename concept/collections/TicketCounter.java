package concept.collections;

import java.util.LinkedList;
import java.util.Queue;

public class TicketCounter {
    private final Queue<String> line;
    public TicketCounter(){
        line = new LinkedList<>();
    }

    public void join(String name){
        line.offer(name);
    }
    
    public String serveNext(){
        return line.poll();
    }

    public String peek(){
        return line.peek();
    }

    public int waiting(){
        return line.size();
    }
}
