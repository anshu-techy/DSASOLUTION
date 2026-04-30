public class searchArray {
    public static boolean search(int[][] arr , int target){
        int n = arr.length;
        int m = arr[0].length;

        for(int i = 0; i < n ; i++){
            for(int j = 0; j < m; j++){
                if(arr[i][j] == target){
                    return true;
                }
            }
        }
        return false; 
    }

    public static void main(String[] args) {
        int arr[][] = { 
            {1,5,7},
            {9,11,15},
            {17,18,20}
        };

        int target = 5;
        boolean result = search(arr,target);
        System.out.println(result);
    }
}