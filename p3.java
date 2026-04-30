public class p3 {
    public static void main(String[] args) {
        pattern(5);
    }

    static void pattern(int n) {

       
    //     for(int row = 1; row <= n; row++) {
    //         for(int col = 1; col <=  n - row + 1; col++) {
    //             System.out.print("* ");
    //         }
    //         System.out.println();
    //     }
    for (int row = 1; row <= n; row++) {

            // Print spaces
            for (int space = 1; space <= row - 1; space++) {
                System.out.print("  ");
            }

            // Print stars
            for (int col = 1; col <= n - row + 1; col++) {
                System.out.print("* ");
            }

            System.out.println();
        }
    }
    }


       
//     //     for(int row = n-1; row >= 1; row--) {
//     //         for(int col = 1; col <= row; col++) {
//     //             System.out.print("* ");
//     //         }
//     //         System.out.println();
//     //     }
//     // }
// }
