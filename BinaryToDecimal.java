import java.util.*;

class BinaryToDecimal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Binary to Decimal
        System.out.print("Enter binary: ");
        String b = sc.next();
        System.out.println("Decimal = " + Integer.parseInt(b, 2));

        // Decimal to Binary
        System.out.print("Enter decimal: ");
        int c = sc.nextInt();
        System.out.println("Binary = " + Integer.toBinaryString(c));
    }
}