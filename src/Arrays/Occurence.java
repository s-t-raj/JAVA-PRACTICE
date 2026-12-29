package Arrays;

public class Occurence {
    public static void main(String[] args) {
        int arr[] = {1 , 2, 1, 1, 2, 3, 4, 5, 4, 3};
        boolean visit[] = new boolean[arr.length];
        int occurance[] = new int[arr.length];
        int count = 0;

        for(int i = 0 ; i < arr.length; i++){

            if(visit[i]) continue;

            count = 1;

            for(int j = i+1 ; j < arr.length; j++){
                if(arr[i] == arr[j]) {
                    count++;
                    visit[j] = true;
                }
            }

            occurance[i] = count;

        }

        for(int i = 0; i < arr.length; i++){
            if(occurance[i] != 0){
                System.out.println(arr[i] +" is occuring in  : "+occurance[i] + " times");
            }
        }
    }
}
