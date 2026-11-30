class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int stone : stones) {
            pq.offer(stone);
        }
        while (pq.size() >= 2) {
            int num1 = pq.poll();
            int num2 = pq.poll();
            if(num1 != num2) pq.offer(num1-num2);
        }
        return pq.isEmpty() ? 0 : pq.poll();
    }
}