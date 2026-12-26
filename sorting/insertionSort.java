import java.util.*;

class Solution{
     public int[] insertionSorting(int[] arr){
        int n = arr.length;
        for(int index=1; index<n; index++){
            int key = arr[index];
            int position= index - 1;

            while(position >= 0 &&  arr[position]> key){
                arr[position +1] = arr[position];
                position --;
            }
            arr[position + 1]= key;
        }
        return arr;
     }
}
public class insertionSort {
    public static void main(String[] args){
        int[] arr= {5,4,3,2,1};
        Solution obj = new Solution();
        int[] ans = obj.insertionSorting(arr);
        System.out.println(Arrays.toString(ans));
    }
}
