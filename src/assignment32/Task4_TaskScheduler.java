package assignment32;

import java.util.*;

public class Task4_TaskScheduler {

    public static int leastInterval(char[] tasks, int n) {
        int[] count = new int[26];

        for (char c : tasks) {
            count[c - 'A']++;
        }

        Arrays.sort(count);
        int max = count[25] - 1;
        int idle = max * n;

        for (int i = 24; i >= 0 && count[i] > 0; i--) {
            idle -= Math.min(count[i], max);
        }

        return idle > 0 ? idle + tasks.length : tasks.length;
    }

    public static void main(String[] args) {
        char[] tasks = {'A','A','A','B','B','B'};
        System.out.println(leastInterval(tasks, 2));
    }
}