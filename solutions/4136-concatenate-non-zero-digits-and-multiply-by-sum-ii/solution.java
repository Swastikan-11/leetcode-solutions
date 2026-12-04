class Solution {
    public int[] sumAndMultiply(String s, int[][] queries) {
        int m = s.length();
        long mod = 1000000007L;
        long[] pow10 = new long[m + 1];
        pow10[0] = 1;
        for (int i = 1; i <= m; i++) {
            pow10[i] = (pow10[i - 1] * 10) % mod;
        }
        long[] prefVal = new long[m + 1];
        long[] prefSum = new long[m + 1];
        int[] prefCnt = new int[m + 1];
        for (int i = 0; i < m; i++) {
            int d = s.charAt(i) - '0';
            if (d > 0) {
                prefVal[i + 1] = (prefVal[i] * 10 + d) % mod;
                prefSum[i + 1] = prefSum[i] + d;
                prefCnt[i + 1] = prefCnt[i] + 1;
            } else {
                prefVal[i + 1] = prefVal[i];
                prefSum[i + 1] = prefSum[i];
                prefCnt[i + 1] = prefCnt[i];
            }
        }
        int q = queries.length;
        int[] ans = new int[q];
        for (int i = 0; i < q; i++) {
            int l = queries[i][0];
            int r = queries[i][1];
            int cnt = prefCnt[r + 1] - prefCnt[l];
            long x = (prefVal[r + 1] - (prefVal[l] * pow10[cnt]) % mod + mod) % mod;
            long sum = prefSum[r + 1] - prefSum[l];
            ans[i] = (int) ((x * sum) % mod);
        }
        return ans;
    }
}

