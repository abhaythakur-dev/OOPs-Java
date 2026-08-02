package Opps;

import java.sql.Struct;

import java.sql.Struct;



public class Constructor {
    public static class Car {

        int price; // 0
        String name;  // null


        Car(){  // Default Constructor

        }

           // This Keyword use

        Car(int price, String name) {
            this.price = price;
            this.name = name;


        }

        Car( String s, int x) {
            price = x;
            name = s;


        }

        void print(){
            System.out.println(price+" "+name+" ");
        }
    }

    public static void main(String[]args) {
        Car c1 = new Car(12000000,"BMW");
        c1.print();
        Car c2 = new Car("Ferrari",11000000);
        c2.print();
        Car c3 = new Car();
        c3.name = "HOnda City";
    }
}
