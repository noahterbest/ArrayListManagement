import java.util.ArrayList;

public class StudentManagement {
    public static void main(String[] args) {
        //Create the arraylist of students
        ArrayList<Student> students = new ArrayList<>();

        //add some students

        students.add(new Student(105, "Zaphod Beeblebrox", "42 Galaxy Way"));
        students.add(new Student(201, "Gandalf the Grey", "The Shire"));
        students.add(new Student(150, "Cthulhu", "R'lyeh"));
        students.add(new Student(300, "Dr. Strangelove", "Boulder City"));
        students.add(new Student(50, "The Great Gatsby", "West Egg"));
        students.add(new Student(225, "Sauron", "Mordor"));
        students.add(new Student(75, "Willy Wonka", "Chocolate Factory"));
        students.add(new Student(175, "Darth Vader", "Death Star"));
        students.add(new Student(350, "Sherlock Holmes", "Baker Street"));
        students.add(new Student(125, "Indiana Jones", "University of Chicago"));

        //lets print the original student list not in order
        System.out.println("Original Student List");
        System.out.println(students);

        //sort the students by roll number
        System.out.println("Sorted Student List");
        StudentSorter.SortByRollNo(students);
        System.out.println(students);

        //Sort by name
        System.out.println("Sorted Student List by Name");
        StudentSorter.SortByName(students);
        System.out.println(students);

    }

}
