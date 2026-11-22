
package carproject;


public class Engine {

private int cylinder;
private int capacity;
private int hp;

    public Engine() {
    }

    public Engine(int cylinder, int capacity, int hp) {
        this.cylinder = cylinder;
        this.capacity = capacity;
        this.hp = hp;
    }

    public int getCylinder() {
        return cylinder;
    }

    public void setCylinder(int cylinder) {
        this.cylinder = cylinder;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    @Override
    public String toString() {
        return "Engine{" + "cylinder=" + cylinder + ", capacity=" + capacity + ", hp=" + hp + '}';
    }


    
}
