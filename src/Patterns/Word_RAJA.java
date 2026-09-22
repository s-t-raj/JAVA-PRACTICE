package Patterns;

import java.util.Scanner;

public class Word_RAJA {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an number : ");
        int num = sc.nextInt();

        for (int i = 0 ; i < num ; i++){
            //letter for ----------> R
            for(int j = 0 ; j < num ; j++ ){
                if (i==0 || j==0 || i == num/2 || (j == num-1 && i <= num/2) || (i==j && j >= num/2)){
                    System.out.print("* ");
                }
                else {
                    System.out.print("  ");
                }
            }
            System.out.print("  ");

            for (int j = 0 ; j < num ; j++){
                if((i==0 && j!=0 && j!=num-1) || (j==0 && i!=0) || (j==num-1 && i!=0) || i==num/2){
                    System.out.print("* ");
                }
                else {
                    System.out.print("  ");
                }
            }
            System.out.print("  ");

            //letter for ---------> j
            for (int j = 0; j < num ; j++){
                if(j==num-1 && i!= num-1 || i == num-1 && j!= num-1){
                    System.out.print("* ");
                }
                else {
                    System.out.print("  ");
                }
            }
            System.out.print("  ");

            for (int j = 0 ; j < num ; j++){
                if((i==0 && j!=0 && j!=num-1) || (j==0 && i!=0) || (j==num-1 && i!=0) || i==num/2){
                    System.out.print("* ");
                }
                else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}
