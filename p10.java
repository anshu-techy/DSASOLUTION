import java.util.Scanner;
public class p10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number:");
        int n = sc.nextInt();
    

        for(int i = 1; i<=n; i++){
            // space
            for(int space = 0; space <= n -i; space++ ){
                System.out.print(" ");
            }
            for(int j = 0; j <= (2*i -1); j++){
                 System.out.print("X");
            }
             System.out.println();
        }
        // lower part
        for(int i = n-1; i>=1; i--){
            // space
            for(int space = 0; space <= n -i; space++ ){
                System.out.print(" ");
            }
            for(int j = 1; j <= (2*i -1); j++){
                 System.out.print("X");
            }
             System.out.println();
        }
        
    }
    
}
