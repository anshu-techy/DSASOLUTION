import java.util.Scanner;
public class asympotic {
    static void bigO(int n) {
        System.out.println("Big O Example (Upper Bound)");
        for (int i = 0; i < n; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
    }
     static void bigOmega(int n) {
        System.out.println("Big Omega Example (Lower Bound)");
        System.out.println("This runs once");
    }
    static void bigTheta(int n) {
        System.out.println("Big Theta Example (Tight Bound)");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(i + "" + j + " ");
            }
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = sc.nextInt();

        bigO(n);
        bigOmega(n);
        bigTheta(n);

        sc.close();
    }
}