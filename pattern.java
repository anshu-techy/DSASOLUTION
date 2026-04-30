// import java.util.Scanner;

// public class pattern{



// public static void main(String[] args) {
//     Scanner sc = new Scanner(System.in);
//     int n = sc.nextInt();
//     // for(int i=1; i<=n; i++){
//     //     for(int j = 1; j<=n; j++){
//     for(int i=1; i<=n; i++){
//         for(int j = 1; j<=i; j++){
//             System.out.print("*");


//         }
//         System.out.println();
//     }
    
// }
// }



// class pattern {
//     public static void main(String[] args) {

//         // int[] spaces = {1, 2, 3, 4, 5};

//         // for (int i = 0; i < spaces.length; i++) {
//         //     for (int s = 0; s < spaces[i]; s++) {
//         //         System.out.print(" ");
//         //     }
//         //     System.out.println("*");
//         // }
//         int  n= 5;
//         for(int i=1; i<=n; i++){
//     for(int j = 1; j<=n; j++){
//         if(i ==j ){
//             System.out.print( "*");

//         } else {
//             System.err.println(" ");
//         }

//     }
// }
// System.out.println("");
//     }
// }
// class Pattern {
//     public static void main(String[] args) {
//         int n = 5;
//         for (int i = 1; i <= n; i++) {
//             for (int j = 1; j <= n; j++) {
//                 if (i == j) {
//                     System.out.print("*"); 
//                 } else {
//                     System.out.print(" "); 
//                 }
//             }
//             System.out.println(); 
//         }
//     }
// }

// class Pattern {
//     public static void main(String[] args) {
//         int n = 5;
//         for (int i = 1; i <= n; i++) {
//             for (int j = 1; j <= n; j++) {
//                 if (i+j== n +1) {
//                     System.out.print("*"); 
//                 } else {
//                     System.out.print(" "); 
//                 }
//             }
//             System.out.println(); 
//         }
//     }
// }

class Pattern {
    public static void main(String[] args) {
        int n = 5;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                if ((i+j== n+1)||(i==j)) {
                    System.out.print("*"); 
                } else {
                    System.out.print(" "); 
                }
            }
            System.out.println(); 
        }
    }
}
