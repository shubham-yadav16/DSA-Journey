import java.util.*;

class Solution{
    public int[] bubbleSorting(int[] arr){
        int n = arr.length;
        for(int pass=0; pass< n-1; pass++){
            boolean swapped = false;
            for(int curr=0; curr< n- pass -1; curr++){
                if(arr[curr] > arr[curr +1]){
                    int temp = arr[curr+1];
                    arr [curr+1] = arr [curr];
                    arr [curr] = temp;
                    swapped = true;
                }
            }
            if (!swapped){ break;}
        }
        return arr;
    }
}


public class bubbleSort {
    public static void main(String[] args){
        int[] arr = {5,4,3,2,1};
        Solution obj = new Solution();
        int[] ans = obj.bubbleSorting(arr);
        System.out.println(Arrays.toString(ans));
    }
}
