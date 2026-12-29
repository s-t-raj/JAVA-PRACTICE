package Arrays;

public class MaxOccurance {
    public static void main(String[] args) {
        String str = "programming";
        int freq[] = new int[128];
        int max = 0;
        for(char ch : str.toCharArray()){
            freq[ch]++;
        }

        for(char ch : str.toCharArray()){
            if(max < freq[ch]){
                max = freq[ch];
            }
        }

        for(char ch : str.toCharArray()){
            if(freq[ch] == max){
                System.out.println(ch + " Occurs in : " +freq[ch]);
                break;
            }
        }
    }
}
