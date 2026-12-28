import java.util.*;

class Solution {

    public int minimumDifference(int[] nums) {

        int n = nums.length / 2;
        int total = 0;

        for (int x : nums) {
            total += x;
        }

        List<Integer>[] left = new ArrayList[n + 1];
        List<Integer>[] right = new ArrayList[n + 1];

        for (int i = 0; i <= n; i++) {
            left[i] = new ArrayList<>();
            right[i] = new ArrayList<>();
        }

        // Generate subset sums
        for (int mask = 0; mask < (1 << n); mask++) {

            int sum1 = 0, sum2 = 0;
            int count = 0;

            for (int j = 0; j < n; j++) {

                if ((mask & (1 << j)) != 0) {
                    sum1 += nums[j];
                    sum2 += nums[j + n];
                    count++;
                }
            }

            left[count].add(sum1);
            right[count].add(sum2);
        }

        // Sort right subset sums
        for (int i = 0; i <= n; i++) {
            Collections.sort(right[i]);
        }

        int ans = Integer.MAX_VALUE;

        for (int k = 0; k <= n; k++) {

            for (int x : left[k]) {

                int target = total / 2 - x;

                List<Integer> list = right[n - k];

                int idx = Collections.binarySearch(list, target);

                if (idx < 0) {
                    idx = -idx - 1;
                }

                if (idx < list.size()) {
                    int sum = x + list.get(idx);
                    ans = Math.min(ans,
                        Math.abs(total - 2 * sum));
                }

                if (idx > 0) {
                    int sum = x + list.get(idx - 1);
                    ans = Math.min(ans,
                        Math.abs(total - 2 * sum));
                }
            }
        }

        return ans;
    }
}