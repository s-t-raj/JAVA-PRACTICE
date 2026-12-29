package Arrays;

public class FirstRepeating {
    public static void main(String[] args) {
        String str = "swiss";
        int freq[] = new int[128];

        for(char ch : str.toCharArray()){
            freq[ch]++;
        }

        for(char ch : str.toCharArray()){
            if(freq[ch] > 1){
                System.out.println("First Repeating Charater Is : " + ch);
                break;
            }
        }
    }
}
