public class p4 {
    public static void main(String[] args) {
        pattern(4);

    }
    static void pattern(int n){

    
        for(int row = n; row >=1; row--){
            for(int col = 1; col<= row; col++){
                  System.out.print("*");
            }
            System.out.println();
        }
        for(int row = 2; row <= n; row++){
            for(int col =1; col <= row ; col++ ){
                  System.out.print("*");

            }
            System.out.println();
        }
    }
}
