package concept.lambdas;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class Notifier {
    private List<Consumer<String>> listeners = new ArrayList<>();
    public void subscribe(Consumer<String> listener){
        listeners.add(listener);
    }
    public int count(){
        return listeners.size();
    }
    public void send(String message){
        listeners.forEach(listener -> {
            listener.accept(message);
        });
    }
}
