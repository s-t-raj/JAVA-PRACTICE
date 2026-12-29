package Arrays;
import java.util.Arrays;
public class RotateArray {
    public static void main(String args[]){
        int arr[] = {1,2,3,4,5};
        int k = 7;
        int N = arr.length;
        k %= N;
        if(k > 0){
            reverse(0 , N-1 , arr);
            System.out.println(Arrays.toString(arr));

            reverse(k , N-1,arr);
            System.out.println(Arrays.toString(arr));

            reverse(0, k-1 ,arr );

        }
        System.out.println(Arrays.toString(arr));
    }

    public static void reverse(int start, int end, int[] arr){
        while(start < end){
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }
}
