
// import java.util.Arrays;
 
// class chokalate{
//     static int findminDiff(int[] arr, int m){
//      int n= arr.length;

//     Arrays.sort(arr);

//     int minDiff= Integer.MAX_VALUE;

//     for(int i=0; i+m-1<n; i++){
//         int diff= arr[i+m-1]-arr[i];

//         if(diff<minDiff)
//             minDiff= diff;

//         }
//         return minDiff;
//     }

//     public static void main(String[]args){
//         int arr[]={7,2,4,8,9,4,6};
//         int m= 2;
//         System.out.println(findminDiff(arr,m));
//     }
    
// }

import java.util.Arrays;
public class chokalate{
    static int findminDiff(int arr[] ,int m){
        int n= arr.length;

        Arrays.sort(arr);
        int minDiff= Integer.MAX_VALUE;

        for(int i=0; i+m-1<n; i++){
            int diff= arr[i-m=1]-arr[i];

            if(diff<minDiff)
            minDiff=diff;

        }

        return minDiff;
    }
    public static void main(String[]args){
        int arr[]= {1,2,3,4,5,6,7,8,9};
        int m= 2;
        System.out.println(findminDiff(arr,m));
    }
}
