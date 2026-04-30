import java.util.Scanner;


public class Armstrong{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number=");
        int num = sc.nextInt();
int result = num;
        int sum = 0;
 while (num != 0) {
            int digit = num % 10;
            sum = sum + (digit * digit * digit);  // cube of digit
            num = num / 10;
        }
if(sum == result ){
    System.out.println("armstrong");

}else{
    System.out.println(" not armstrong");
}
    }
}