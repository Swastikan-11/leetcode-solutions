import java.util.*;

class Solution {
    public int oddEvenJumps(int[] arr) {
        int n = arr.length;
        boolean[] odd = new boolean[n];
        boolean[] even = new boolean[n];
        TreeMap<Integer, Integer> map = new TreeMap<>();

        odd[n - 1] = even[n - 1] = true;
        map.put(arr[n - 1], n - 1);

        for (int i = n - 2; i >= 0; i--) {
            Integer higher = map.ceilingKey(arr[i]);
            if (higher != null)
                odd[i] = even[map.get(higher)];

            Integer lower = map.floorKey(arr[i]);
            if (lower != null)
                even[i] = odd[map.get(lower)];

            map.put(arr[i], i);
        }

        int count = 0;
        for (boolean x : odd)
            if (x) count++;

        return count;
    }
}
