package thecuriouscoder;

import java.util.Arrays;
import java.util.List;

public class PracticeClass {

    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(10, 20, 30, 40, 50);
        List<Integer> integerList = list.stream().skip(1).limit(2).toList();
        integerList.stream().forEach(System.out::println);
    }
}
