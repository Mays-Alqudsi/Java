
package javastars;

import java.util.Scanner;


public class triangleOfStars {
    public static void main(String[] args) {
      Scanner in=new Scanner(System.in);
      
        System.out.print("Enter the numbers of rows : ");
        int n=in.nextInt();
        for (int i = 0; i < n+1 ; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print("* ");
            }
            System.out.println ("");
        }
       
    }
    
}
