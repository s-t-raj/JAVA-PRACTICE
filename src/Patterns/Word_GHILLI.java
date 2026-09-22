package Patterns;
import java.util.Scanner;
public class Word_GHILLI {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an Number : ");
        int num = sc.nextInt();

        for(int i = 0 ; i < num ; i++){

            //Letter for  ---->  G
            for(int j = 0; j < num ; j++){
              if(j == 0 || i == 0 || (i == num-1 && j <= num/2) || (j==num/2 && i>=num/2) || (i==num/2 && j >= num/2) || (j == num-1 && i >= num/2) )  {
                  System.out.print("* ");
              }
              else{
                  System.out.print("  ");
              }
            }
            System.out.print("  ");


            //Letter for -------> H

            for(int j = 0 ; j < num ; j++){
                if(j==0 || i == num/2 || j == num-1){
                    System.out.print("* ");
                }
                else{
                    System.out.print("  ");
                }
            }
            System.out.print("  ");

            //Letter for -------> I
            for(int j = 0 ; j < num ; j++){
                if(i==0 || j == num/2 || i == num-1){
                    System.out.print("* ");
                }
                else {
                    System.out.print("  ");
                }
            }
            System.out.print("  ");

            //Letter for ------> L

            for(int j = 0; j < num ; j++){
                if(j==0 || i == num-1){
                    System.out.print("* ");
                }
                else {
                    System.out.print("  ");
                }
            }
            System.out.print("  ");

            //Letter for ------> L

            for(int j = 0; j < num ; j++){
                if(j==0 || i == num-1){
                    System.out.print("* ");
                }
                else {
                    System.out.print("  ");
                }
            }
            System.out.print("  ");

            //Letter for -------> I
            for(int j = 0 ; j < num ; j++){
                if(i==0 || j == num/2 || i == num-1){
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
