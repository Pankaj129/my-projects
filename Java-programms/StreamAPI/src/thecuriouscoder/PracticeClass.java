package thecuriouscoder;

import java.util.Arrays;

public class PracticeClass {

    public static void main(String[] args) {
        int[] candies = new int[]{2, 3, 5, 1, 3};
        int extraCandies = 3;
        int asInt = Arrays.stream(candies).sorted().skip(candies.length - 1).findFirst().getAsInt();
        Object[] result = Arrays.stream(candies).mapToObj(x->((x + extraCandies) >= asInt)).toArray();
    }
}
