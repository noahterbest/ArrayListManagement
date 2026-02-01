import java.util.Comparator;
import java.util.ArrayList;

public class StudentSorter {
    //sort by roll number
    public static void SortByRollNo(ArrayList<Student> students) {
        int n = students.size();

        //loop for going through each positon
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i; //starts at the first position

            //inner loop for finding actual minimum
            for (int j = i + 1; j < n; j++) {
                //if we find a smaller number, update the minindex
                if(students.get(j).getRollno() < students.get(minIndex).getRollno()){
                    minIndex = j;
                }
            }

            //Swaps the minimum with the current position
            if (minIndex != i) {
                Student temp = students.get(i);
                students.set(i, students.get(minIndex));
                students.set(minIndex, temp);
            }

        }
    }

    //Sort by name
    public static void SortByName(ArrayList<Student> students) {
        //get the number of students
        int n = students.size();

        //outerloop
        for(int i = 0; i < n - 1; i++){
            int minIndex = i;

            //innerloop
            for(int j = i + 1; j < n; j++){
                //if we find a smaller name, update the minindex
                if(students.get(j).getName().compareTo(students.get(minIndex).getName()) < 0){
                    minIndex = j;
                }
            }

            //swap the element again
            if (minIndex != i) {
                Student temp = students.get(i);
                students.set(i, students.get(minIndex));
                students.set(minIndex, temp);
            }

        }

    }



}
