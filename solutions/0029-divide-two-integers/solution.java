class Solution {
    public int divide(int dividend, int divisor) {
        if (dividend == Integer.MIN_VALUE && divisor == -1) {
            return Integer.MAX_VALUE;
        }
        boolean negative = (dividend < 0) ^ (divisor < 0);
        int a = dividend > 0 ? -dividend : dividend;
        int b = divisor > 0 ? -divisor : divisor;
        int res = 0;
        while (a <= b) {
            int val = b;
            int count = 1;
            while (val >= (Integer.MIN_VALUE >> 1) && a <= (val << 1)) {
                val <<= 1;
                count <<= 1;
            }
            a -= val;
            res += count;
        }
        return negative ? -res : res;
    }
}

