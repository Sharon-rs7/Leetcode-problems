
class Solution {
    public int lastStoneWeight(int[] stones) {

        PriorityQueue<Integer> q = new PriorityQueue<>(Collections.reverseOrder());

        for (int i = 0; i < stones.length; i++) {
            q.offer(stones[i]);
        }

        while (q.size() > 1) {

            int y = q.poll();
            int x = q.poll();

            if (x != y) {
                q.offer(y - x);
            }
        }

        if (q.isEmpty()) {
            return 0;
        }

        return q.peek();
    }
}
