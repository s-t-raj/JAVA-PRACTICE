package SortingAlgo;

public class SelectionSort {
    public static void main(String[] args) {
        int[] arr = {600,25,9,12,46,1};
        for(int i : selectionSort(arr)){
            System.out.print(i + "\t");
        }
    }

    static int[] selectionSort(int[] arr){
        for(int i = 0 ; i < arr.length ; i++){
            int index = i;
            for(int j = i+1 ; j < arr.length ; j++){
                if(arr[j] < arr[index]){
                    index = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[index];
            arr[index] = temp;
        }
        return arr;
    }
}
