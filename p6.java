public class p6 {
    public static void main(String[] args) {
        pattern(5);

    }
    static void pattern(int n){
        for(int row = 1; row <= n; row++) {

            // print spaces
            for(int space = 1; space <= n - row; space++) {
                System.out.print(" ");
            }

            // print stars and inner spaces
            for(int col = 1; col <= 2 * row - 1; col++) {

                if(row == 1 || row == n || col == 1 || col == 2 * row - 1) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }

            }

            System.out.println();
        }
    }
        }
    

