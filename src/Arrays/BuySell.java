package Arrays;

public class BuySell {
    public static void main(String args[]){
        int arr[] = {7,1,1,3,6,4};
        int low = arr[0];
        int profit = 0;

        for(int i = 0 ; i < arr.length ; i++){
            if(low > arr[i]){
                low = arr[i];
            }

            if(profit < arr[i] - low){
                profit = arr[i] - low;
            }
        }

        System.out.println("Profit is : " + profit);
    }
}
