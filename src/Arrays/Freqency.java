package Arrays;

public class Freqency {
    public static void main(String[] args) {
        String str = "String String 123";

        int freq[] =new int[128];

        for(char ch : str.toCharArray()){
            freq[ch]++;
        }

        for (char ch : str.toCharArray()){
            if(ch != ' ')
                System.out.println(ch + " Appears in " + freq[ch] + " Times");
        }
    }
}
