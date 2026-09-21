package Patterns;

import java.util.Scanner;

public class DimondPattern_02  {
    public static void main(String[] args) {
        System.out.print("Enter an Number : ");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        System.out.println("--------------------------------------------");
        for(int i = 0 ; i < num ; i++){
            for(int j = 0 ; j < num ; j++){

                if(i>j+num/2 || i<j-num/2 || i+j < (num-1)-num/2 || i+j > (num-1)+num/2)
                    System.out.print("  ");
                else
                    System.out.print("* ");

//              if(i<=j+num/2 && i>=j-num/2 && i+j >= (num-1)-num/2 && i+j <= (num-1)+num/2)
//                    System.out.print("* ");
//                else
//                    System.out.print("  ");

            }
            System.out.println();
        }
        System.out.println("-------------------------------------------");
    }

}


//--------------------------------------------
//                *
//              * * *
//            * * * * *
//          * * * * * * *
//        * * * * * * * * *
//          * * * * * * *
//            * * * * *
//              * * *
//                *
//-------------------------------------------