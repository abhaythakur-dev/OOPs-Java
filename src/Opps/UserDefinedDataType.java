package Opps;

public class UserDefinedDataType {
    public static class Student{  // khud ka data type create kar liya
        String name; // Class
        int rno;
        double cgpa;

    }
    public static void main(String[] args) {
        Student s1 = new Student();  // Declaration
        s1.name = "Abhay";  // Object
        s1.rno = 3;
        s1.cgpa = 7.5;
        System.out.println(s1.name+" "+s1.rno+" "+s1.cgpa);

        Student s2 = new Student();
        s2.name = "Arjun";  // Object
        s2.rno = 18;
        s2.cgpa = 8.5;
        System.out.println(s2.name+" "+s2.rno+" "+s2.cgpa);

        Student s3 = new Student();
        s3.name = "Harsh";  // Object
        s3.rno = 42;
        s3.cgpa = 9.5;
        System.out.println(s3.name+" "+s3.rno+" "+s3.cgpa);
    }

    public static class Polymorphism {
    }
}
