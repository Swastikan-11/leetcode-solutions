class Solution {
    public double average(int[] salary) {
        int min = salary[0], max = salary[0], sum = 0;
        for (int s : salary) {
            sum += s;
            if (s < min) min = s;
            if (s > max) max = s;
        }
        return (double)(sum - min - max) / (salary.length - 2);
    }
}

