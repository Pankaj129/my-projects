import java.util.Scanner;

public class Problem01 {

    public static String mergeAlternately(String word1, String word2) {
        StringBuilder finalString = new StringBuilder();
        int count = Math.min(word1.length(), word2.length());
        for(int i=0; i<count; i++){
            finalString.append(word1.charAt(i));
            finalString.append(word2.charAt(i));
        }

        finalString.append(word1.substring(count));
        finalString.append(word2.substring(count));

        return finalString.toString();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println(mergeAlternately(sc.next(), sc.next()));

    }
}
