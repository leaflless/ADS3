package assignment32;

import java.util.*;

public class Task1_LastStoneWeight {
    public static int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

        for (int s : stones) maxHeap.add(s);

        while (maxHeap.size() > 1) {
            int y = maxHeap.poll();
            int x = maxHeap.poll();

            if (y != x) maxHeap.add(y - x);
        }

        return maxHeap.isEmpty() ? 0 : maxHeap.poll();
    }
}