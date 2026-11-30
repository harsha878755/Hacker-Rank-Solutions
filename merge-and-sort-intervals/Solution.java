
import java.util.*;

public class Solution {
    public static List<List<Integer>> mergeHighDefinitionIntervals(
            List<List<Integer>> intervals) {

        List<List<Integer>> result = new ArrayList<>();

        // Handle empty input
        if (intervals == null || intervals.isEmpty()) {
            return result;
        }

        // Step 1: Sort intervals based on start time
        intervals.sort((a, b) -> Integer.compare(a.get(0), b.get(0)));

        // Step 2: Initialize first interval
        int start = intervals.get(0).get(0);
        int end = intervals.get(0).get(1);

        // Step 3: Traverse remaining intervals
        for (int i = 1; i < intervals.size(); i++) {
            int currentStart = intervals.get(i).get(0);
            int currentEnd = intervals.get(i).get(1);

            // Check if intervals overlap
            if (currentStart <= end) {
                end = Math.max(end, currentEnd);
            } else {
                // Add previous merged interval
                result.add(Arrays.asList(start, end));

                start = currentStart;
                end = currentEnd;
            }
        }

        // Step 4: Add the last interval
        result.add(Arrays.asList(start, end));

        return result;
    }
}
