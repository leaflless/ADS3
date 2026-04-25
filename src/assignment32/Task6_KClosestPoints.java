package assignment32;

import java.util.*;

public class Task6_KClosestPoints {

    public static int[][] kClosest(int[][] points, int k) {
        Arrays.sort(points, (a, b) ->
                (a[0]*a[0] + a[1]*a[1]) - (b[0]*b[0] + b[1]*b[1]));

        return Arrays.copyOfRange(points, 0, k);
    }

    public static void main(String[] args) {
        int[][] points = {{1,3},{-2,2}};
        int[][] res = kClosest(points, 1);

        for (int[] p : res) {
            System.out.println(p[0] + " " + p[1]);
        }
    }
}
