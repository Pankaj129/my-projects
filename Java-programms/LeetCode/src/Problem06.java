import java.util.*;
import java.util.stream.Collectors;

public class Problem06 {
    public static String reverseWords(String s) {

        List<String> list = new ArrayList<>(Arrays.stream(s.trim().split("\\s+")).toList());

        Collections.reverse(list);

        return String.join(" ", list);

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println(reverseWords(sc.nextLine()));
    }
}
