import java.util.Scanner;

class hii {

    // function (method)
    public void findLargest(int a, int b) {
        if (a > b) {
            System.out.println(a + " is the largest number");
        } else if (b > a) {
            System.out.println(b + " is the largest number");
        } else {
            System.out.println("Both numbers are equal");
        }
    }
}

public class  largesr{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first number:");
        int num1 = sc.nextInt();

        System.out.println("Enter second number:");
        int num2 = sc.nextInt();

        // object creation
        hii obj = new hii();

        // correct function call
        obj.findLargest(num1, num2);

        sc.close();
    }
}
