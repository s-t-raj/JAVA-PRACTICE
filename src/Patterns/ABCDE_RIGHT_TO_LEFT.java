package Patterns;

import java.util.Scanner;

public class ABCDE_RIGHT_TO_LEFT {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an Number : ");
        int num = sc.nextInt();

        for(int i = 1; i <= num; i++){
            char ch = (char) (65 + num-1);
            for(int j = 1; j <= num; j++){
                System.out.print(ch-- + " ");
            }
            System.out.println();
        }
    }
}


//
//  E D C B A
//  E D C B A
//  E D C B A
//  E D C B A
//  E D C B A