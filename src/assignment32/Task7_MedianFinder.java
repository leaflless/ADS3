package assignment32;

import java.util.*;

public class Task7_MedianFinder {

    static class MedianFinder {
        private PriorityQueue<Integer> small; // max heap
        private PriorityQueue<Integer> large; // min heap

        public MedianFinder() {
            small = new PriorityQueue<>(Collections.reverseOrder());
            large = new PriorityQueue<>();
        }

        public void addNum(int num) {
            small.add(num);
            large.add(small.poll());

            if (small.size() < large.size()) {
                small.add(large.poll());
            }
        }

        public double findMedian() {
            if (small.size() > large.size()) {
                return small.peek();
            }
            return (small.peek() + large.peek()) / 2.0;
        }
    }

    public static void main(String[] args) {
        MedianFinder mf = new MedianFinder();
        mf.addNum(1);
        mf.addNum(2);
        System.out.println(mf.findMedian());
        mf.addNum(3);
        System.out.println(mf.findMedian());
    }
}