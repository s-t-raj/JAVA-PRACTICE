package Patterns;
import java.util.Scanner;
public class ASSIGNMENT_8 {
    public static void main(String[] args) {
        System.out.print("Enter an Number : ");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        System.out.println("--------------------------------------------");
        for(int i = 1 ; i <= num ; i++){
            for(int j = 1 ; j <= num ; j++){
                if(i>=j)
                    System.out.print(j);
            }
            System.out.println();
        }
        System.out.println("-------------------------------------------");
    }

}



//        1
//        12
//        123
//        1234
//        12345