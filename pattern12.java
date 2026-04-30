// // public class pattern12 {
// //     public static void main(String[] args) {
// //        int n = 4;
// //          for (int i = 1; i <= n; i++) {
// //           for (int j = 1; j <= 2 * n - 1; j++) {
// //             if (j >= n - i + 1 && j <= n + i - 1) {
// //                     System.out.print(i + "  ");
// //                 } else {
// //                     System.out.print("   ");
// //                 }
// //             }
// //             System.out.println();
// //         }
// //     }
// // }
// public class pattern12 {
//     public static void main(String[] args) {
//        int n = 12;
//        int sum = 1;

//          for (int i = 1; i <= n; i++) {
//           for (int j = 1; j <= 2 * n - 1; j++) {
//             if (j >= n - i + 1 && j <= n + i - 1) {
//                     System.out.printf( "%4d" ,sum);
//                     sum ++;

//                 } else {
//                     System.out.print("   ");
//                 }
//             }
//             System.out.println();
//         }
//     }
// }

// class Swastika {
//     public static void main(String[] args) {

//         int n = 7;

//         for (int i = 0; i < n; i++) {
//             for (int j = 0; j < n; j++) {

//                 if (i == 0 && j >= n / 2 ||
//                     j == 0 && i <= n / 2 ||
//                     i == n / 2 ||
//                     j == n / 2 ||
//                     i == n - 1 && j <= n / 2 ||
//                     j == n - 1 && i >= n / 2) {

//                     System.out.print("* ");
//                 } else {
//                     System.out.print("  ");
//                 }
//             }
//             System.out.println();
//         }
//     }
// }
class Pattern12 {
    public static void main(String[] args) {

        int n = 10;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {

                if (j < i)
                    System.out.print(i);
                else
                    System.out.print(j);
            }
            System.out.println( " ");
        }
    }
}
