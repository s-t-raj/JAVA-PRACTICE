package Patterns;

import java.util.Scanner;

public class ASSIGNMENT_5 {
    public static void main(String[] args) throws Exception {
        System.out.print("Enter an Number : ");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        System.out.println("--------------------------------------------");
        for(int i = 0 ; i < num ; i++){
            for(int j = 0 ; j < num ; j++){
                Thread.sleep(450);
                if(i >=j && i+j >= num-1 || i<=j && i+j <= num-1 )
                    System.out.print("* ");
                else
                    System.out.print("  ");
            }
            System.out.println();
        }
        System.out.println("-------------------------------------------");
    }

}


//        * * * * *
//          * * *
//            *
//          * * *
//        * * * * *
