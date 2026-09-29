package SortingAlgo;

public class CyclicSort {
    public static void main(String[] args) {
        int nums[] = {4,5,3,2,1};
        cyclicSort(nums);
        for (int i : nums){
            System.out.print(i + "  ");
        }
    }

    static void cyclicSort(int[] nums){
        int index = 0;
        while(index < nums.length){
            int correctIndex = nums[index] - 1;
            if(index != nums[index] - 1){
                int temp = nums[index];
                nums[index] = nums[correctIndex];
                nums[correctIndex] = temp;
            }
            else {
                index++;
            }
        }
    }
}
