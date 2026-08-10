class Cricketer {

    // Static variable (shared by all objects)
    static String country = "NZ";

    // Instance variables
    String name;
    int runs;
    double avg;

    // Instance method
    void print() {
        System.out.println(name + " " + runs + " " + avg);
    }

    // Static method
    static void greet() {
        System.out.println("I believe only Virat Kohli");
    }
}

public class FinalAndStatic {

    public static void main(String[] args) {

        Cricketer c1 = new Cricketer();
        Cricketer c2 = new Cricketer();

        // Static variable
        Cricketer.country = "India";

        // Object 1
        c1.name = "Virat Kohli";
        c1.runs = 14000;
        c1.avg = 58.18;

        // Object 2
        c2.name = "Rohit Sharma";
        c2.runs = 11000;
        c2.avg = 49.12;

        System.out.println("Country : " + Cricketer.country);
        System.out.println();

        System.out.println("Name\t\tRuns\t Average ");
        System.out.println("--------------------------------");

        c1.print();
        c2.print();

        System.out.println();
        Cricketer.greet();
    }
}