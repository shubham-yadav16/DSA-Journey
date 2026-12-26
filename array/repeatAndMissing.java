package array;
import java.util.HashSet;
import java.util.Set;

class Solution {

    public int[] findMissingAndRepeatedValues(int[][] grid) {

        int n = grid.length;
        int size = n * n;

        Set<Integer> seen = new HashSet<>();

        int repeated = -1;
        int missing = -1;

        // Find the repeated number
        for (int[] row : grid) {
            for (int num : row) {

                if (!seen.add(num)) {
                    repeated = num;
                }
            }
        }

        // Find the missing number
        for (int num = 1; num <= size; num++) {

            if (!seen.contains(num)) {
                missing = num;
                break;
            }
        }

        return new int[]{repeated, missing};
    }
}

 public class repeatAndMissing{
    public static void main(String[] args) {

        Solution obj = new Solution();

        int[][] grid = {
            {1, 3},
            {2, 2}
        };

        int[] result = obj.findMissingAndRepeatedValues(grid);

        System.out.println("Repeated: " + result[0]);
        System.out.println("Missing: " + result[1]);
    }
}
