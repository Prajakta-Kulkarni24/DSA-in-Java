    /*
     * Title: Split into Sorted Subsequences
     *
     * Approach:
     * Use Binary Search to find the Longest
     * Non-Decreasing Subsequence (LNDS).
     * Its length gives the minimum number of
     * strictly decreasing subsequences required.
     *
     * Time Complexity: O(n log n)
     * Space Complexity: O(n)
     */

import java.util.*;

class Solution {

    public int minDecreasingSub(ArrayList<Integer> arr) {

        int n = arr.size();
        int[] tails = new int[n];
        int size = 0;

        for (int num : arr) {

            int low = 0, high = size;

            while (low < high) {
                int mid = low + (high - low) / 2;

                if (tails[mid] > num) {
                    high = mid;
                } else {
                    low = mid + 1;
                }
            }

            tails[low] = num;

            if (low == size) {
                size++;
            }
        }

        return size;
    }
}



 
