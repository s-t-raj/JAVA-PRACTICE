package Patterns;

import java.util.Scanner;

public class NUMBER_DOWN_TO_TOP {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an Number : ");
        int num = sc.nextInt();

        for(int i = num; i >= 1; i--){
            for(int j = 1; j <= num; j++){
                System.out.print(i + " ");
            }
            System.out.println();
        }
    }
}


//        5 5 5 5 5
//        4 4 4 4 4
//        3 3 3 3 3
//        2 2 2 2 2
//        1 1 1 1 1