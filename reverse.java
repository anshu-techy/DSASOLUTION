import java.util.scanner;


public class reverse {
    public static void main(String[] args) {
        int nums = 631;
        int rev = 0;
        while(nums!=0){
            int digit = nums%10;
             rev = rev*10+digit;
             nums = nums/10;

             System.out.println(rev);

        }
    }
    
}
