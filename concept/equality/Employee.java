package concept.equality;

public class Employee implements Comparable<Employee> {
    private final String name;
    private final int salary;

    public Employee(String name, int salary){
        this.name = name;
        this.salary = salary;
    }

    @Override
    public String toString(){
        return name + " (" + salary + ")";
    }

    @Override
    public int compareTo(Employee e) {
        int result = Integer.compare(this.salary, e.salary);
        if(result == 0) return this.name.compareTo(e.name);
        return result;
    }
}
