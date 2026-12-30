package stream;

import java.util.Arrays;
import java.util.List;

public class Problem31 {

    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 9, 6, 8, 7, 17);

        double average = list.stream().mapToDouble(Integer::doubleValue).average().getAsDouble();

        System.out.println(average);
    }
}
