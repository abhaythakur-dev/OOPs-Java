package Opps;

class Student {

    String name;
    private int rno;
    double cgpa;

    // Setter
    public void setRno(int rno) {
        this.rno = rno;
    }

    // Getter
    public int getRno() {
        return rno;
    }
}

public class GetterSetter {

    public static void main(String[] args) {

        Student s1 = new Student();

        s1.name = "Abhay";
        s1.cgpa = 8.7;

        // Setter se value set ki
        s1.setRno(101);

        // Getter se value access ki
        System.out.println("Name : " + s1.name);
        System.out.println("CGPA : " + s1.cgpa);
        System.out.println("Roll No : " + s1.getRno());
    }
}