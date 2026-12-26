/* Problem: Lexicographically Largest Bitonic Sequence
   Approach: Greedy Algorithm
   Time Complexity: O(n)
  Space Complexity: O(n)
*/

class Solution {
    public int[] bitonicArray(int n, int l, int r) {

        if (n < 3 || n > 2 * (r - l) + 1) {
            return new int[]{-1};
        }

        int[] ans = new int[n];

        int peakIndex = Math.max(1, n - 1 - (r - l));

        // Increasing part
        int start = r - peakIndex;

        for (int i = 0; i <= peakIndex; i++) {
            ans[i] = start + i;
        }

        // Decreasing part
        for (int i = peakIndex + 1; i < n; i++) {
            ans[i] = r - (i - peakIndex);
        }

        return ans;
    }
}
