
package javastars;

import java.util.Scanner;


public class lineOfStars {

   
    public static void main(String[] args) {
    //This program print line of stars
    Scanner in=new Scanner(System.in);
        System.out.print("Enter number of stars : ");
    int n = in.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.print("*"+" ");
        }
    }
    
}
