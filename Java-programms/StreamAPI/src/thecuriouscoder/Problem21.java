package thecuriouscoder;

import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Problem21 {

    public static void main(String[] args) {
        String input = "a4b3chu";

        String output = IntStream.range(0, input.length())
                .filter(a->!Character.isDigit(input.charAt(a)))
                .mapToObj(i->{
                    char ch = input.charAt(i);

                    int count = (i+1<input.length() && Character.isDigit(input.charAt(i+1)))? Character.getNumericValue(input.charAt(i+1)) : 1;
                        String repeat = String.valueOf(ch).repeat(count);
                    System.out.println(repeat);
                    return repeat;
                }).collect(Collectors.joining());

        System.out.println(output);
    }
}
