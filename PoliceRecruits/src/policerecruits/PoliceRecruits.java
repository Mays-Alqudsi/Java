package policerecruits;

import java.util.Scanner;


public class PoliceRecruits {

   
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int arr[] = new int[n];
        int sum=0;
        int officers=0;
        for (int i = 0; i < arr.length; i++) {
            arr[i]= in.nextInt();
            if(arr[i]>0){
                officers+=arr[i];
        }
            else if(officers>0){
                officers--;
            }
            else {
                sum++;
            }
        }
        System.out.println(sum);
        }        
    }


