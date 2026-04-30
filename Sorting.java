// public class Sorting{
//     public static void main(String[] args) {
//         // int arr[] = {89,24,1,0,70};
//         int arr[] = {24,20,40,40,};
//         int n = arr.length;

// // bubble sort 
//     //     for(int i = 0; i < arr.length - 1; i++) {
//     //         for(int j = 0; j < arr.length - 1 - i; j++) {
//     //             if(arr[j] < arr[j + 1]) {
//     //                 int t = arr[j];
//     //                 arr[j] = arr[j + 1];
//     //                 arr[j + 1] = t;
//     //             }
//     //         }
//     //     }

//         // for(int x : arr) {
//         //     System.out.print(x + " ");

//     //     }
//     // }
// // for(int i = 0; i < arr.length-1 ; i++){
// //     int  less =  i;
// //     for(int j = i+1; j < arr.length; j++){
// //         if(arr[j]<arr[less]){
// //             less = j;

// //         }
// //     }
// // int t = arr[less];
// //     arr[less]=arr[i];
// //     arr[i]= t;

// // }
// //insertion sort 

// for(int x : arr) {
//            System.out.print(x + " ");
// }
// }
// }

// java use  tim sort  ( merge sort (nlogn) insertion sort )
public class Sorting {
    public static void main(String[] args) {
        int arr[] = {24,20,40,23};
          int n = arr.length;
        for (int i = 1; i < n; i++) {
            int p = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j] > p) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = p;
        }

        for (int x : arr) {
            System.out.print(x + " ");
        }
    }
}