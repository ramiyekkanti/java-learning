package concept.collections;

public class Student {
    private final String name;
    private final int marks;

    public Student(String name, int marks){
        this.name = name;
        this.marks = marks;
    }
    
    @Override
    public String toString(){
        return name + " (" + marks + ")";
    }

    public int getMarks(){
        return marks;
    }

    public String getName(){
        return name;
    }
}
