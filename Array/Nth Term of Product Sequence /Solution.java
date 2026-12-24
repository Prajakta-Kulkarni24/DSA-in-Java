
/*
Problem: Nth Term of Product Sequence
Approach: Sliding Window Product + Modular Inverse
Time Complexity: O(n * log MOD)
Space Complexity: O(n)
*/

class Solution {
    static final long MOD = 1000000007L;

    static long power(long a, long b) {
        long result = 1;

        while (b > 0) {
            if ((b & 1) == 1) {
                result = (result * a) % MOD;
            }

            a = (a * a) % MOD;
            b >>= 1;
        }

        return result;
    }

    public int findNthTerm(int n, int[] arr) {
        int k = arr.length;

        if (n < k) {
            return (int) ((arr[n] % MOD + MOD) % MOD);
        }

        long[] dp = new long[n + 1];

        long product = 1;
        int zeros = 0;

        for (int i = 0; i < k; i++) {
            dp[i] = (arr[i] % MOD + MOD) % MOD;

            if (dp[i] == 0) {
                zeros++;
            } else {
                product = (product * dp[i]) % MOD;
            }
        }

        for (int i = k; i <= n; i++) {

            dp[i] = (zeros > 0) ? 0 : product;

            long outgoing = dp[i - k];
            long incoming = dp[i];

            if (outgoing == 0) {
                zeros--;
            } else {
                product = (product *
                    power(outgoing, MOD - 2)) % MOD;
            }

            if (incoming == 0) {
                zeros++;
            } else {
                product = (product * incoming) % MOD;
            }
        }

        return (int) dp[n];
    }
}
