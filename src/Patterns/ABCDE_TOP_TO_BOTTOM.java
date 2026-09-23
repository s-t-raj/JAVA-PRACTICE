package Patterns;

import java.util.Scanner;

public class ABCDE_TOP_TO_BOTTOM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an Number : ");
        int num = sc.nextInt();
        char ch = 'A';
        for(int i = 1; i <= num; i++){
            for(int j = 1; j <= num; j++){
                System.out.print(ch+ " ");
            }
            ch++;
            System.out.println();
        }
    }
}

//
//A A A A A
//B B B B B
//C C C C C
//D D D D D
//E E E E E