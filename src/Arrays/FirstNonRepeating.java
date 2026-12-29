package Arrays;

public class FirstNonRepeating {
    public static void main(String[] args) {
        String str = "swiss";
        int freq[] = new int[128];

        for(char ch : str.toCharArray()){
            freq[ch]++;
        }

        for(char ch : str.toCharArray()){
            if(freq[ch] == 1){
                System.out.println("First Non Repeating Character in a Word : " + ch);
                break;
            }
        }
    }
}
