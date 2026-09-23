package Patterns;

import java.util.Scanner;

public class NUMBER_TOP_TO_DOWN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an Number : ");
        int num = sc.nextInt();

        for(int i = 1; i <= num; i++){
            for(int j = 1; j <= num; j++){
                System.out.print(i + " ");
            }
            System.out.println();
        }
    }
}
