package Arrays;

public class Anagram1 {
    public static void main(String[] args) {
        String str1 = "listen";
        String str2 = "silent";

        if(str1.length() != str2.length()){
            System.out.println("Not an anagram");
            return;
        }

        int[] freq = new int[128];

        for(int i = 0 ; i < str1.length(); i++){
            freq[str1.charAt(i)]++;
            freq[str2.charAt(i)]--;
        }

//        for(char ch : str1.toCharArray()){
//            freq[ch]++;
//        }
//        for(char ch : str2.toCharArray()){
//            freq[ch]--;
//        }
        boolean flag = true;
        for(int i : freq){
            if(i != 0){
                flag = false;
                break;
            }
        }

        if(flag){
            System.out.println("the given 2 Strings are anagram");
        }
        else {
            System.out.println("the given 2 Strings are not an anagram");
        }
    }
}
