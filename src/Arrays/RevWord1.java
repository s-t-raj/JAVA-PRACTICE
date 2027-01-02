package Arrays;

public class RevWord1 {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder();

        String str = "the sky is blue";
        int i =0, j = 0;
        while(i < str.length()){
            while(i < str.length() && str.charAt(i) == ' ')i++;

            if(i >= str.length())break;

            j = i;

            while (j < str.length() && str.charAt(j) != ' ')j++;

            String subString = str.substring(i , j);

            if(sb.length() == 0){
                sb.append(subString);
            }
            else {
                sb.insert(0 , subString+" ");
            }
            i = j;
        }

        System.out.println(sb.toString());
    }
}
