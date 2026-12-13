class Solution {
    public static int[] topKFrequent(int[] nums, int k) {
        int n = nums.length;
        Map<Integer, Integer> freq = new HashMap<>();

        for (int i = 0; i < n; i++) {
            freq.compute(nums[i], (m, v) -> v == null ? 1 : v + 1);
        }

        List<List<Integer>> buckets = new ArrayList<>(n + 1);
        for (int i = 0; i <= n; i++) {
            buckets.add(new ArrayList<>());
        }

        for (Map.Entry<Integer, Integer> e : freq.entrySet()) {
            buckets.get(e.getValue()).add(e.getKey());
        }

        int[] res = new int[k];
        int m = 0;
        for (int i = buckets.size() - 1; i > 0; i--) {
            for (int x : buckets.get(i)) {
                res[m++] = x;
                if (m == k) {
                    return res;
                }
            }
        }
        return res;
    }
}
