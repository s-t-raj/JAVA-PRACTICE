package Arrays;

public class Anagram {
    public static void main(String[] args) {
        String str = "listen";
        String str1 = "silent";
        int freq1[] =new int[128];
        int freq2[] = new int[128];

        if(str.length() != str1.length()){
            System.out.println("Not an Anagram");
            return;
        }

        for(int i = 0;i < str.length() ; i++){
            freq1[str.charAt(i)]++;
            freq2[str1.charAt(i)]++;
        }
        boolean flag = true;
        for(char ch : str.toCharArray()){
            if(freq1[ch] != freq2[ch]){
                flag = false;
                System.out.println("Not An Anagram");
                break;
            }
        }

        if(flag){
            System.out.println("it is an anagram");
        }
    }
}
