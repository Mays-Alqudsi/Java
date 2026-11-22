package carproject;


public class CarTest {
    public static void main(String[] args) {
        Engine e1 = new Engine(4, 1800, 260);
        Car c1 = new Car();
        c1.setType("Mercedes/E-class");
        c1.setColor("Black");
        c1.setYear(2010);
        c1.setEngine(e1);
        System.out.println(c1);
        
        Engine e2 = new Engine(6, 300, 473);
        Car c2 = new Car(e2, "BMW/M4", 2023, "Blue");
        System.out.println(c2);
        
        Engine e3 = new Engine(8, 6200, 717);
        Car c3 = new Car(e3, "Dodge/Charger", 2021,"Gray");
        System.out.println(c3);
    }
}
