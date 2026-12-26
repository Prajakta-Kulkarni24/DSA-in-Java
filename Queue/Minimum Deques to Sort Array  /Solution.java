/* Problem: Minimum Deques to Sort Array
Approach: Coordinate Compression + Greedy Interval Selection
Time Complexity: O(nlogn)
Space Complexity: O(n)
*/

import java.util.*;

class Solution {
    public int minDeques(int[] arr) {
        int n = arr.length;

        int[] sorted = arr.clone();
        Arrays.sort(sorted);

        HashMap<Integer, Integer> rank = new HashMap<>();

        for (int i = 0; i < n; i++) {
            rank.put(sorted[i], i);
        }

        TreeSet<Integer> seen = new TreeSet<>();
        List<int[]> intervals = new ArrayList<>();

        for (int x : arr) {
            int r = rank.get(x);

            Integer lower = seen.lower(r);
            Integer higher = seen.higher(r);

            if (lower != null && higher != null) {
                intervals.add(new int[]{lower, higher - 1});
            }

            seen.add(r);
        }

        intervals.sort((a, b) ->
            Integer.compare(a[1], b[1]));

        int cuts = 0;
        int lastCut = -1;

        for (int[] interval : intervals) {
            if (interval[0] > lastCut) {
                lastCut = interval[1];
                cuts++;
            }
        }

        return cuts + 1;
    }
}
