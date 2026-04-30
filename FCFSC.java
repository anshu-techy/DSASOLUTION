import java.util.*;

public class FCFSC {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();

        int[] burst = new int[n];
        int[] completion = new int[n];
        int[] waiting = new int[n];
        int[] turnaround = new int[n];

        // Input burst times
        for (int i = 0; i < n; i++) {
            System.out.print("Enter burst time for P" + (i + 1) + ": ");
            burst[i] = sc.nextInt();
        }

        // Completion time calculation
        completion[0] = burst[0];
        for (int i = 1; i < n; i++) {
            completion[i] = completion[i - 1] + burst[i];
        }

        // Waiting & turnaround time
        for (int i = 0; i < n; i++) {
            turnaround[i] = completion[i];
            waiting[i] = turnaround[i] - burst[i];
        }

        // Output
        System.out.println("\nProcess\tBurst\tCT\tWT\tTAT");

        for (int i = 0; i < n; i++) {
            System.out.println("P" + (i + 1) + "\t" +
                    burst[i] + "\t" +
                    completion[i] + "\t" +
                    waiting[i] + "\t" +
                    turnaround[i]);
        }

        sc.close();
    }
}
