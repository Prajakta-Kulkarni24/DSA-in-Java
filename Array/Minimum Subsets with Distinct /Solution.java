/* Title: Minimum Subsets with Distinct
Approach:
1. Use a HashMap to count the frequency of each element.
2. Update the maximum frequency while traversing the array. 3. Return the maximum frequency because duplicate elements
3.  must be placed in different subsets.
Time Complexity: O(n)
Space Complexity: O(n)
*/


class Solution {
    public int minSubsets(int[] arr) {
        HashMap<Integer, Integer> map = new HashMap<>();

        int ans = 0;

        for (int num : arr) {
            int freq = map.getOrDefault(num, 0) + 1;
            map.put(num, freq);

            ans = Math.max(ans, freq);
        }

        return ans;
    }
}
