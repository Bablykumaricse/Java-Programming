package OOPs.Encapsulation;

class Student {

    private String name;
    private int marks;

    public void setName(String n) {
        name = n;
    }

    public String getName() {
        return name;
    }

    public void setMarks(int m) {

        if (m >= 0 && m <= 100) {
            marks = m;
        } else {
            System.out.println("Invalid marks");
        }
    }

    public int getMarks() {
        return marks;
    }
}


public class EncapsulationExample {

    public static void main(String[] args) {

        Student s = new Student();

        s.setName("Rahul");
        s.setMarks(90);

        System.out.println(s.getName());
        System.out.println(s.getMarks());

        s.setMarks(150);
    }
}
