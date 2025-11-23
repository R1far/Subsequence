import java.util.Random;

public class Main {
    public static void main(String[] args) {
        int n = 1000;
        int[] arr = new int[n];
        Random random = new Random();

        for (int i = 0; i < n; i++) {
            arr[i] = random.nextInt(10001);
        }

        int maxR = -1;

        for (int k = 0, i = 0, j = 1; k < n * (n - 1) / 2; k++) {
            long product = (long) arr[i] * arr[j];

            if (product % 14 == 0 && product > 0) {
                maxR = Math.max(maxR, (int) product);
            }

            j++;
            if (j >= n) {
                i++;
                j = i + 1;
            }
        }

        System.out.println(maxR);
    }
}