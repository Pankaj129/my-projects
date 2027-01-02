import java.util.Scanner;

public class Problem04 {

    public static boolean canPlaceFlowers(int[] flowerbed, int n) {

        for (int i = 0; i < flowerbed.length; i++) {
            if (flowerbed[i] == 0 &&
                    (i == 0 || flowerbed[i - 1] == 0) &&
                    (i == flowerbed.length - 1 || flowerbed[i + 1] == 0)) {

                flowerbed[i] = 1;
                n--;
                if (n == 0)
                    return true;
            }
        }

        return (n <= 0);

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //System.out.println(canPlaceFlowers(sc.nextInt(), sc.nextInt()));
    }
}
