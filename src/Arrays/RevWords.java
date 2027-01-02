package Arrays;

public class RevWords {
    public static void main(String[] args) {
        String s = "SpiderMan No Way Home";
        s = s.trim();
        String[] str = s.split(" ");
        String rev ="";
        for(int i = str.length-1; i >= 0; i--){
            rev += str[i] + " ";
        }
        rev = rev.trim();
        System.out.println(rev);

    }
}
