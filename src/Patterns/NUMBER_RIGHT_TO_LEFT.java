package Patterns;

import java.util.Scanner;

public class NUMBER_RIGHT_TO_LEFT {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an Number : ");
        int num = sc.nextInt();

        for(int i = 1; i <= num; i++){
            for(int j = num; j > 0; j--){
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
}