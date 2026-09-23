package Patterns;

import java.util.Scanner;

public class ABCDE_LEFT_TO_RIGHT {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an Number : ");
        int num = sc.nextInt();

        for(int i = 1; i <= num; i++){
            char ch = 'A';
            for(int j = 1; j <= num; j++){
                System.out.print(ch++ + " ");
            }
            System.out.println();
        }
    }
}
