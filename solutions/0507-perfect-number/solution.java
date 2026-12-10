import java.util.ArrayList;
import java.util.List;

class Solution {
    public boolean checkPerfectNumber(int num) {
        if (num <= 1) {
            return false;
        }

        List<Integer> divisors = new ArrayList<>();
        divisors.add(1);

        int limit = (int) Math.sqrt(num);
        for (int i = 2; i <= limit; i++) {
            if (num % i == 0) {
                divisors.add(i);
                if (i != num / i) {
                    divisors.add(num / i);
                }
            }
        }

        int sum = 0;
        for (int d : divisors) {
            sum += d;
        }

        return sum == num;
    }

}
