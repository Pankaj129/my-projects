import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Problem05 {
    public String reverseVowels(String s) {
        String vowels = "aeiouAEIOU";
        char [] chars = s.toCharArray();
        int left=0;
        int right= chars.length-1;

        while(left<right){
            while (left<right && vowels.indexOf(chars[left])==-1)
                left++;

            while (left<right && vowels.indexOf(chars[right])==-1)
                right--;

            char temp = chars[left];
            chars[left]=chars[right];
            chars[right]=temp;

            left++;
            right--;

        }


        return new String(chars);

    }
}
