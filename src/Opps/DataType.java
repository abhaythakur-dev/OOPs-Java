package Opps;

public class DataType {
    public static class Car{
        String name;
        int seats;
        double length;
        double engineCapacity;
        double price;
    }

    public static void main(String[] args) {
       Car c1 = new Car();
       c1.name = "BMW M4";
       c1.seats = 2;
       c1.length = 4.7;
       c1.engineCapacity = 2.0;
       c1.price = 1.3;

         System.out.println( c1.name+" "+c1.seats+" "+c1.length+" "+c1.engineCapacity+" "+c1.price);

    }
}
