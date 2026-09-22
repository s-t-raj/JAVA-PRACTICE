package Patterns;

import java.util.Scanner;

public class Letter_D {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an number : ");
        int num = sc.nextInt();
        System.out.println("----------------------------------------------");
        for(int i = 0 ; i < num; i++){
            for(int j = 0; j < num ; j++){
                if((i == 0 && j != num-1) || (i == num-1 && j!=num-1) || j == 1 || (j == num-1 && i!=0 && i!=num-1)){
                    System.out.print("* ");
                }
                else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
        System.out.println("----------------------------------------------");
    }
}

//
//----------------------------------------------
//        * * * *
//          *     *
//          *     *
//          *     *
//        * * * *
//----------------------------------------------