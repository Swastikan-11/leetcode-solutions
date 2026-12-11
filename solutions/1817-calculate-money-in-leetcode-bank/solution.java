class Solution {
    public int totalMoney(int n) {
        int total = 0;
        int monday = 1;

        while (n > 0) {
            int daysInWeek = Math.min(n, 7);
            for (int day = 0; day < daysInWeek; day++) {
                total += monday + day;
            }
            n -= 7;
            monday++;
        }

        return total;
    }
}

