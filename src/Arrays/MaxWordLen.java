package Arrays;

public class MaxWordLen {
    public static void main(String[] args) {
        String s = "Spiderman no way home";
        int index = 0;
        String[] str =s.split(" ");
        for(int i = 1; i < str.length; i++){
            if(str[index].length() < str[i].length()){
                index = i;
            }
        }

        System.out.println(str[index] + " : " + str[index].length());
    }
}
