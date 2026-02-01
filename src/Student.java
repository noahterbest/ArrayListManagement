public class Student {
    private int rollno;
    private String name;
    private String address;

    //constructor!
    public Student(int rollno, String name, String address) {
        this.rollno = rollno;
        this.name = name;
        this.address = address;
    }

    //Getters
    public int getRollno() {
        return rollno;
    }
    public String getName() {
        return name;
    }
    public String getAddress() {
        return address;
    }

    //setters
    public void setRollno(int rollno) {
        this.rollno = rollno;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setAddress(String address) {
        this.address = address;
    }

    //toString method
    @Override
    public String toString() {
        return "Student{" +
                "rollno=" + rollno +
                ", name='" + name + '\'' +
                ", address='" + address + '\'' +
                '}';
    }


}
