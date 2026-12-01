class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int[] arr = new int[k];
        Map<Integer,Integer> map = new HashMap<>();
        for(int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(map.get(a), map.get(b))
        );
        for (Integer key : map.keySet()) {
            if (pq.size() < k) {
                pq.offer(key);
            } 
            else if (map.get(key) > map.get(pq.peek())) {
                pq.poll();
                pq.offer(key);
            }
        }

        for (int i = 0; i < k; i++) {
            arr[i] = pq.poll();
        }

        return arr;
    }
}