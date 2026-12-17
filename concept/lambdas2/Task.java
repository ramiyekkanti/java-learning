package concept.lambdas2;

public class Task {
    private final String title;
    private final int priority;
    private final int daysLeft;

    public Task(String title, int priority, int daysLeft){
        this.title = title;
        this.priority = priority;
        this.daysLeft = daysLeft;
    }

    public String getTitle() { return title;}
    public int getPriority() { return priority;}
    public int getDaysLeft() { return daysLeft;}


    @Override
    public String toString(){
        return "[P" + priority + "] " + title + " (" + daysLeft + "d)";
    }
}
