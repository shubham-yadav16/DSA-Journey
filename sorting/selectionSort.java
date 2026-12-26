import java.util.*;

class Solution{
    public int[] selectionSorting(int[] arr){
        int n = arr.length;
        for(int boundary = 0 ; boundary < n-1 ; boundary++){
            int minIndex = boundary;
            for(int i = boundary + 1 ; i < n ; i++){
                if(arr [i] < arr[minIndex]){
                    minIndex= i;
                }
            }
            if(minIndex!= boundary){
                int temp = arr[boundary];
            arr[boundary]= arr[minIndex];
            arr[minIndex]= temp;
            }
        };
        return arr;
    }
}
public class selectionSort {
    public static void main(String[] args){
      int[] arr = {5,4,3,2,1};
      Solution obj = new Solution();
      int[] ans = obj.selectionSorting(arr);
      System.out.println(Arrays.toString(ans));
    }
}