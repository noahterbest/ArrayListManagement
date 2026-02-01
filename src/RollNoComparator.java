import java.util.Comparator;

//Sortsd student by their rol numbers
public class RollNoComparator implements Comparator<Student> {
    @Override
    public int compare(Student s1, Student s2) {
        //compare the roll numbers of the two students
        return Integer.compare(s1.getRollno(), s2.getRollno());
    }

}
