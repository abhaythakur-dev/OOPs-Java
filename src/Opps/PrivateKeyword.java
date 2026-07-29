package Opps;
class Students{
    String name;  // Null
    private int rno = 75;
    double cgpa;

    private void print(){
        System.out.println(name+" "+cgpa+" "+rno);
    }
    public void p(){
        print();
    }
}
public class PrivateKeyword {
    public static void main(String [] args) {
        Students s1 = new Students();
        s1.name = ("abhay");
        s1.cgpa = 8.7;
        s1.p();
        Students s2 = new Students();
        s2.p();

    }
}
