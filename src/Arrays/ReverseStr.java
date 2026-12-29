package Arrays;

public class ReverseStr {
    public static void main(String[] args) {
        String str = "hello";
        char arr[] = str.toCharArray();
        int i = 0, j = arr.length - 1;

        while (i < j) {
            char temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }

        str = new String(arr);
        System.out.println(str);
    }
}
