import java.util.Scanner;

public class fi {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number:");
        int n = sc.nextInt();

        int a = 0, b = 1;

        for(int i = 0; i < n; i++){
            System.out.print(a + " ");
            int temp = a + b;
            a = b;
            b = temp;
        }
    }
}