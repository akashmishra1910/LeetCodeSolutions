import java.util.*;

class Solution {
    public int[][] merge(int[][] intervals) {

        // Step 1: Sort intervals based on their starting point.
        // This ensures that any overlapping intervals will appear next to each other.
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);

        // List to store the merged intervals.
        List<int[]> merged = new ArrayList<>();

        // Step 2: Traverse all intervals one by one.
        for (int[] current : intervals) {

            // If the merged list is empty, or the current interval
            // starts after the end of the last merged interval,
            // there is no overlap. Add it directly.
            if (merged.isEmpty() ||
                merged.get(merged.size() - 1)[1] < current[0]) {

                merged.add(current);

            } else {

                // Overlap exists.
                // Example:
                // Last merged interval = [1, 5]
                // Current interval     = [2, 8]
                //
                // Since 2 <= 5, they overlap.
                // Merge them by extending the end point to the
                // maximum of the two end values.

                merged.get(merged.size() - 1)[1] =
                    Math.max(
                        merged.get(merged.size() - 1)[1],
                        current[1]
                    );
            }
        }

        // Step 3: Convert the ArrayList<int[]> into int[][]
        // because the problem requires a 2D array as output.
        return merged.toArray(new int[merged.size()][]);
    }
}
