package mays.alqudsi.pkg202510741;


public class CarParkTest {
    public static void main(String[] args) {
   
        CarPark[] CP = new CarPark[3];
        CP[0] = new CarPark("A", 1.0); 
        CP[1] = new CarPark("B", 2.5); 
        CP[2] = new CarPark("C", 4.5);

        printTotalPrice(CP);
    } 
    public static void printTotalPrice(CarPark[] arr) {
        double total = 0;
        for (int i = 0; i < arr.length; i++) {
            total += arr[i].CalculateFees(); 
        }
        System.out.println("Total Price for all CarParks = " + total + " JD");
    }
}
