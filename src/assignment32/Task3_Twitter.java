package assignment32;

import java.util.*;

public class Task3_Twitter {

    static class Twitter {
        private Map<Integer, Set<Integer>> followMap;
        private Map<Integer, List<int[]>> tweetMap;
        private int time;

        public Twitter() {
            followMap = new HashMap<>();
            tweetMap = new HashMap<>();
            time = 0;
        }

        public void postTweet(int userId, int tweetId) {
            tweetMap.putIfAbsent(userId, new ArrayList<>());
            tweetMap.get(userId).add(new int[]{time++, tweetId});
        }

        public List<Integer> getNewsFeed(int userId) {
            PriorityQueue<int[]> maxHeap =
                    new PriorityQueue<>((a, b) -> b[0] - a[0]);

            followMap.putIfAbsent(userId, new HashSet<>());
            followMap.get(userId).add(userId);

            for (int followee : followMap.get(userId)) {
                if (tweetMap.containsKey(followee)) {
                    for (int[] tweet : tweetMap.get(followee)) {
                        maxHeap.add(tweet);
                    }
                }
            }

            List<Integer> res = new ArrayList<>();
            int count = 0;

            while (!maxHeap.isEmpty() && count < 10) {
                res.add(maxHeap.poll()[1]);
                count++;
            }
            return res;
        }

        public void follow(int followerId, int followeeId) {
            followMap.putIfAbsent(followerId, new HashSet<>());
            followMap.get(followerId).add(followeeId);
        }

        public void unfollow(int followerId, int followeeId) {
            if (followMap.containsKey(followerId)) {
                followMap.get(followerId).remove(followeeId);
            }
        }
    }

    public static void main(String[] args) {
        Twitter twitter = new Twitter();

        twitter.postTweet(1, 5);
        twitter.postTweet(1, 3);
        twitter.postTweet(2, 6);

        twitter.follow(1, 2);

        System.out.println(twitter.getNewsFeed(1));

        twitter.unfollow(1, 2);

        System.out.println(twitter.getNewsFeed(1));
    }
}