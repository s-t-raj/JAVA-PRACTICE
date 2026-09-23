package Patterns;

import java.util.Scanner;

public class ASSIGNMENT_6 {
    public static void main(String[] args) throws InterruptedException {
        System.out.print("Enter an Number : ");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        System.out.println("--------------------------------------------");
        for(int i = 0 ; i < num ; i++){
            for(int j = 0 ; j < num ; j++){
                Thread.sleep(300);
                if(j >=i && i+j >= num-1 || j<=i && i+j <= num-1 )
                    System.out.print("\u2665 ");
                else
                    System.out.print("  ");
            }
            System.out.println();
        }
        System.out.println("-------------------------------------------");
    }
}



//        *       *
//        * *   * *
//        * * * * *
//        * *   * *
//        *       *



