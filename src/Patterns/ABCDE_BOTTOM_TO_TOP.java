package Patterns;

import java.util.Scanner;

public class ABCDE_BOTTOM_TO_TOP {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an Number : ");
        int num = sc.nextInt();
        char ch = (char) (65 + num-1);
        for(int i = 1; i <= num; i++){
            for(int j = 1; j <= num; j++){
                System.out.print(ch + " ");
            }
            ch--;
            System.out.println();
        }
    }
}