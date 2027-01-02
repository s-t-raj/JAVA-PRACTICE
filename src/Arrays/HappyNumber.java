package Arrays;

public class HappyNumber {
    public static void main(String[] args) {
        int num = 23;

        while(num != 1 && num != 4){
            num = sumOfSquares(num);
        }

        if(num == 1){
            System.out.println("The give number is Happy Number");
        }
        else {
            System.out.println("the given number is not a happy number");
        }
    }

    public static int sumOfSquares(int num){
        int sqr = 0;
        while(num > 0) {
            int i = num % 10;
            sqr += i * i;
            num /= 10;
        }
        return sqr;
    }
}
