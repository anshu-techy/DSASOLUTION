import java.util.Scanner;

class simple {

    // function (method)
    public void checkNumber(int num) {
        if (num % 2 == 0) {
            System.out.println(num + " is an Even number");
        } else {
            System.out.println(num + " is an Odd number");
        }
    }



    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int number = sc.nextInt();

        // object creation
        simple obj = new simple();

        // calling function using object
        obj.checkNumber(number);

        sc.close();
    }
}
// a%b = a - (a/b)*b
// 25%2 = 25  - (25/2)*2 =1
// 25%2 = 25 - 24 = 1

