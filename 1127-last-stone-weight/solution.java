
import java.util.PriorityQueue;
import java.util.Collections;

class Solution {
    public int lastStoneWeight(int[] stones) {

        PriorityQueue<Integer> pq =
            new PriorityQueue<>(Collections.reverseOrder());

        // Add all stones to Max Heap
        for (int stone : stones) {
            pq.offer(stone);
        }

        // Smash the two heaviest stones
        while (pq.size() > 1) {

            int y = pq.poll(); // Heaviest
            int x = pq.poll(); // Second heaviest

            if (x != y) {
                pq.offer(y - x);
            }
        }

        // Return the last stone or 0
        return pq.isEmpty() ? 0 : pq.poll();
    }
}

