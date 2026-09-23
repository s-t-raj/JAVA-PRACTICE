package Patterns;
import java.util.Scanner;
public class ASSIGNMENT_10 {
    public static void main(String[] args) {
        System.out.print("Enter an Number : ");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        System.out.println("--------------------------------------------");
        for(int i = 1 ; i <= num ; i++){
            for(int j = 1 ; j <= num ; j++){
                if(i+j <= num+1)
                    System.out.print(j);
            }
            System.out.println();
        }
        System.out.println("-------------------------------------------");
    }

}




//        12345
//        1234
//        123
//        12
//        1