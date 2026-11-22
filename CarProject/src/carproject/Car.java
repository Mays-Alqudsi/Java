
package carproject;

public class Car {

private Engine engine;   
private String type;
private int year;
private String color;

    public Car() {
    }

    public Car(Engine engine, String type, int year, String color) {
        this.engine = engine;
        this.type = type;
        this.year = year;
        this.color = color;
    }

    public Engine getEngine() {
        return engine;
    }

    public void setEngine(Engine engine) {
        this.engine = engine;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    @Override
    public String toString() {
        return "Car{" + "engine=" + engine + ", type=" + type + ", year=" + year + ", color=" + color + '}';
    }

}
