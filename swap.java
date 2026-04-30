import java.util.Scanner;

public class swap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[5];
        System.out.println("Enter 5 numbers:");
        for (int i = 0; i < 5; i++) {
            arr[i] = sc.nextInt();
        }
        int temp = arr[2];
        arr[2] = arr[3];
        arr[3] = temp;
        System.out.println("Array after swapping:");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}