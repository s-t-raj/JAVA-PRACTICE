package Patterns;

import java.util.Scanner;

public class ASSIGNMENT_12 {
    public static void main(String[] args) {
        System.out.print("Enter an Number : ");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        System.out.println("--------------------------------------------");
        int count = num;
        for(int i = 1 ; i <= num ; i++){
            for(int j = 1 ; j <= num ; j++){
                if(i+j <= num+1)
                    System.out.print(count);
            }
            count--;
            System.out.println();
        }
        System.out.println("-------------------------------------------");
    }

}


//        55555
//        4444
//        333
//        22
//        1
