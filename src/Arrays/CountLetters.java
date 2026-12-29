package Arrays;

public class CountLetters {
    public static void main(String[] args) {
        String str = "programming";
        str = str.toLowerCase();
        int [] freq = new int[26];
        boolean[] visit = new boolean[26];

        for(char ch : str.toCharArray()){
            freq[ch - 'a']++;
        }

        for(char ch : str.toCharArray()){
            if(freq[ch - 'a'] > 0){
                System.out.println(ch + " : " + freq[ch - 'a']);
                freq[ch - 'a'] = -1;
            }
        }


//        for(char ch : str.toCharArray()){
//            if(!visit[ch - 'a']){
//                System.out.println(ch + " : " + freq[ch - 'a']);
//                visit[ch - 'a'] = true;
//            }
//        }
    }
}
