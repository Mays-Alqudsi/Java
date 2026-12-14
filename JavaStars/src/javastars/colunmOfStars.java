
package javastars;

import java.util.Scanner;


public class colunmOfStars {
    public static void main(String[] args) {
        Scanner in= new Scanner(System.in);
        System.out.print("Enter numbers of stars : ");
        int n= in.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.println("*");
        }
    }
    
}
