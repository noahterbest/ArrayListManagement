import java.util.Comparator;

//sorts names alphabetically
public class NameComparator implements Comparator<Student> {
    @Override
    public int compare(Student s1, Student s2) {
        //compares the student names
        return s1.getName().compareTo(s2.getName());
    }
}
