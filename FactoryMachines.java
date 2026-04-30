import java.util.*;

public class  FactoryMachines {

   
    static boolean canProduce(long[] k, long time, long t) {
        long total = 0;

        for (long machine : k) {
            total += time / machine;
            if (total >= t) return true; 
        }

        return false;
    }

   
    static long minTime(long[] k, long t) {
        long low = 1, high = (long)1e18;

        while (low < high) {
            long mid = (low + high) / 2;

            if (canProduce(k, mid, t)) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return low;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        long t = sc.nextLong();

        long[] k = new long[n];
        for (int i = 0; i < n; i++) {
            k[i] = sc.nextLong();
        }

        System.out.println(minTime(k, t));
    }
}