public class searchArray {

    public static boolean search(int[][] arr, int target) {
        int n = arr.length;
        int m = arr[0].length;

        int start = 0;
        int end = n * m - 1;

        while (start <= end) {
            int mid = (start + end) / 2;

            int row = mid / m;
            int col = mid % m;

            if (arr[row][col] == target) {
                return true;
            } else if (arr[row][col] < target) {
                start = mid + 1;
            } else {
                end = mid - 1;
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

        int target = 11;
        System.out.println(search(arr, target));
    }
}