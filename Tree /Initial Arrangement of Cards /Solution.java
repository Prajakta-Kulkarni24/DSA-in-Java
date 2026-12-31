/* Title: Initial Arrangement of Cards
  Approach: Fenwick Tree (Binary Indexed Tree)
  Time complexity: O(nlogn)
Space complexity: O(n)

*/





import java.util.*;

class Solution {
    public ArrayList<Integer> rotation(int n) {

        ArrayList<Integer> ans = new ArrayList<>();

        int[] bit = new int[n + 1];

        for (int i = 1; i <= n; i++) {
            update(bit, n, i, 1);
            ans.add(0);
        }

        int pos = 0;

        for (int card = 1; card <= n; card++) {

            int remaining = n - card + 1;

            pos = (pos + card) % remaining;

            int index = findKth(bit, n, pos + 1);

            ans.set(index - 1, card);

            update(bit, n, index, -1);
        }

        return ans;
    }

    void update(int[] bit, int n, int index, int value) {
        while (index <= n) {
            bit[index] += value;
            index += index & -index;
        }
    }

    int findKth(int[] bit, int n, int k) {

        int index = 0;
        int step = Integer.highestOneBit(n);

        while (step > 0) {

            int next = index + step;

            if (next <= n && bit[next] < k) {
                index = next;
                k -= bit[next];
            }

            step >>= 1;
        }

        return index + 1;
    }
}
