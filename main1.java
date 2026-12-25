import java.util.*;

public class main1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];
        int sum = 0;

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
            sum += a[i];
        }

        for (int i = 0; i < n; i++) {
            int x = sum - a[i];
            int count = 0;

            for (int j = 1; j <= x; j++) {
                if (x % j == 0)
                    count++;
            }

            if (count == 2) {
                System.out.println(x);
                return;
            }
        }

        System.out.println("No valid prime sum found");
    }
}
