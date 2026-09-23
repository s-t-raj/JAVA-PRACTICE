package Patterns;

import java.util.Scanner;

public class ASSIGNMENT_11 {
    public static void main(String[] args) {
        System.out.print("Enter an Number : ");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        System.out.println("--------------------------------------------");
        for(int i = 1 ; i <= num ; i++){
            int count = num;
            for(int j = 1 ; j <= num ; j++){
                if(i+j <= num+1)
                    System.out.print(count--);
            }
            System.out.println();
        }
        System.out.println("-------------------------------------------");
    }

}


//--------------------------------------------
//        54321
//        5432
//        543
//        54
//        5