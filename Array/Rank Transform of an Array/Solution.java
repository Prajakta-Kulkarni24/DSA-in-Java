/*
Title: Rank Transform of an Array

Approach:
1. Clone and sort the array.
2. Use HashMap to assign ranks to unique elements.
3. Replace original elements with their corresponding ranks.

Time Complexity: O(N log N)
Space Complexity: O(N)
*/

class Solution {
    static int[] replaceWithRank(int arr[], int N) {
        int[] sorted = arr.clone();
        Arrays.sort(sorted);

        HashMap<Integer, Integer> map = new HashMap<>();

        int rank = 1;

        for (int num : sorted) {
            if (!map.containsKey(num)) {
                map.put(num, rank++);
            }
        }

        int[] ans = new int[N];

        for (int i = 0; i < N; i++) {
            ans[i] = map.get(arr[i]);
        }

        return ans;
    }
}
