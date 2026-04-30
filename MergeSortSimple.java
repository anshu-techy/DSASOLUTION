public class MergeSortSimple {

    void mergeSort(int arr[], int l, int r) {
        // if (l < r) {
        //     int mid = (l + r) / 2;

        //     mergeSort(arr, l, mid);      // Left half
        //     mergeSort(arr, mid + 1, r);  // Right half

        //     merge(arr, l, mid, r);       // Merge
        if(l <r){
            int mid = ( l +r)/2;
            mergeSort(arr, l , mid);
            mergeSort(arr , mid +1, r);



        }
        }
    

    void merge(int arr[], int l, int m, int r) {
        // int i = l, j = m + 1;
        // int temp[] = new int[r - l + 1];
        // int k = 0;

        // while (i <= m && j <= r) {
        //     if (arr[i] < arr[j]) {
        //         temp[k++] = arr[i++];
        //     } else {
        //         temp[k++] = arr[j++];
        //     }
        // }

        // while (i <= m) temp[k++] = arr[i++];
        // while (j <= r) temp[k++] = arr[j++];

        // for (i = l, k = 0; i <= r; i++, k++) {
        //     arr[i] = temp[k];

        // }
         int i = l;
         int j = m +1;
         int temp[] new int[ r - l+1];
         int k = 0;
         while(l <= m && j <= r){
            if(arr[i] < arr[j]){
                temp[k++] = arr[i++];

            }else {
                temp[ k++] = arr[j++];

            }
            while( i <= m){
                temp[k++] = arr[i++];

            } 
            while(j <= r){
 temp[k++] = arr[j++];
            }
            for (i = l, k = 0; i <= r; i++, k++){
                arr[i] = temp[k];
                
            }
         }
    }

    public static void main(String[] args) {
        int arr[] = {8, 3, 5, 2};

        MergeSortSimple obj = new MergeSortSimple();
        obj.mergeSort(arr, 0, arr.length - 1);

        for (int i : arr) {
            System.out.print(i + " ");
        }
    }
}