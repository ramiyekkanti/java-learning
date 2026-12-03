package concept.collections;

import java.util.Comparator;

public class ByMarksDescending implements Comparator<Student>{
    @Override
    public int compare(Student s1, Student s2){
        int num = Integer.compare(s2.getMarks(), s1.getMarks());
        if(num == 0){
            return s1.getName().compareTo(s2.getName());
        }
        return num;
    }
}
