public class PalindromeDiamond {
    public static void main(String[] args) {
        int n = 6;

        // Upper part
        for(int row = 1; row <= n; row++) {

            // spaces
            for(int space = 1; space <= n - row; space++) {
                System.out.print("  ");
            }

            // decreasing numbers
            for(int col = row; col >= 1; col--) {
                System.out.print(col + " ");
            }

            // increasing numbers
            for(int col = 2; col <= row; col++) {
                System.out.print(col + " ");
            }

            System.out.println();
        }

        // Lower part
        for(int row = n - 1; row >= 1; row--) {

            // spaces
            for(int space = 1; space <= n - row; space++) {
                System.out.print("  ");
            }

            // decreasing numbers
            for(int col = row; col >= 1; col--) {
                System.out.print(col + " ");
            }

            // increasing numbers
            for(int col = 2; col <= row; col++) {
                System.out.print(col + " ");
            }

            System.out.println();
        }
    }
}