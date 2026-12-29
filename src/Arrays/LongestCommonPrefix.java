package Arrays;

public class LongestCommonPrefix {
    public static void main(String[] args) {
        String[] words = {"apple", "application", "apply"};
        String prefix = words[0];
        boolean flag = false;

        for(int i = 0; i < words.length; i++){
            while(!words[i].startsWith(prefix)){
                prefix = prefix.substring(0 , prefix.length()-1);
            }

            if(prefix.isEmpty()){
                flag = true;
                break;
            }
        }

        if(flag){
            System.out.println("there is no common prefix ");
        }
        else {
            System.out.println("common prefix is : " + prefix);
        }
    }
}
