class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int len;
        len = nums.length;
        Map<Integer,Integer> map = new HashMap<>();
        for(int num : nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        // Step 2: Create buckets
    List<Integer>[] buckets = new List[nums.length + 1];

    for (Map.Entry<Integer, Integer> entry : map.entrySet()) {

        int frequency = entry.getValue();
        int num = entry.getKey();

        if (buckets[frequency] == null) {
            buckets[frequency] = new ArrayList<>();
        }

        buckets[frequency].add(num);
    }

    // Step 3: Collect top K frequent elements
    int[] result = new int[k];
    int index = 0;

    for (int i = buckets.length - 1; i >= 0 && index < k; i--) {

        if (buckets[i] != null) {
            for (int num : buckets[i]) {
                result[index++] = num;

                if (index == k) {
                    break;
                }
            }
        }
    }
    return result;                
    }
}
