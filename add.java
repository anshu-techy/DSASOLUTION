

// // import java.util.Scanner; 

// // public class ad {
// //     public static void main(String[] args) {
// //         Scanner sc   = new Scanner(System.in);
// //         System.out.println("enter first number");
// //         int num1 = sc.nextInt();
// //         System.out.println("enter secound  number");

// //         int num2 = sc.nextInt();
// //         int sum = num1+num2;
        
// // System.out.println("sum="+sum);
// // sc.close();


// //     }
    
// // }



// import java.util.Scanner; 

// public class ad {
//     public static void main(String[] args) {
//         Scanner sc   = new Scanner(System.in);
//         System.out.println("enter principal number");
//         float prncipal = sc.nextFloat();
//         System.out.println("enter time  number");
//         float time = sc.nextFloat();
//         System.out.println("enter rate  number");

//         float rate  = sc.nextFloat();
//         float si =(prncipal*rate*time)/100 ;
        
// System.out.println("si="+si);
// sc.close();


//     }
    
// }
import java.util.Scanner;

public class add {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        // Taking input
        for (int i = 0; i < n; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            arr[i] = sc.nextInt();
        }

        // First element
        System.out.println("First element: " + arr[0]);

        // Sum of elements
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum += arr[i];
        }

        System.out.println("Sum of all elements: " + sum);

        sc.close();
    }
}
