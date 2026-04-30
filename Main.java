import java.util.Scanner;

class Add {
    public int addNumber(int a, int b) {
        return a + b;
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first number:");
        int num1 = sc.nextInt();

        System.out.println("Enter second number:");
        int num2 = sc.nextInt();

        Add obj = new Add();
        int sum = obj.addNumber(num1, num2);

        System.out.println("Sum = " + sum);

        sc.close();
    }
}
