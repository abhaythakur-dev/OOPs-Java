package Opps;
class Cricketer {

    static String country = "NZ";
    String name;
    int runs;
    double avg;

    void print() {
        System.out.println(name + " " + runs + " " + avg);
    }

    static void greet() {
        System.out.println("I believe only Jassi Bhaii");
    }
}

public class FinalAndStatic {

    public static void main(String[] args) {

        Cricketer c1 = new Cricketer();
        Cricketer c2 = new Cricketer();

        c1.country = "India";

        System.out.println(Cricketer.country);
        c2.greet();
    }
}