package SortingAlgo;

import java.util.HashSet;
import java.util.Set;

public class Prime {
    public static void main(String[] args) {
        Set<Integer> set = new HashSet<>();
        int sum = 0;
        for(int num = 10; num < 101; num++){
           if(isPrime(num)){
               set.add(num);
           }
        }

        for(int num : set){
            int temp = num;
            int rev = 0;
            while(temp > 0){
                rev = rev * 10 + temp%10;
                temp /= 10;
            }

            if(set.contains(rev)){
                sum += rev;
            }
        }

        for(int i : set)
        {
            System.out.print(i + "  ");
        }
        System.out.println();
        System.out.println(sum);
    }

    static boolean isPrime(int num){
        if (num < 2) {
            return false;
        }

        if (num == 2) {
            return true;
        }

        if (num % 2 == 0) {
            return false;
        }

        for (int i = 3; i * i <= num; i += 2) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }

}
