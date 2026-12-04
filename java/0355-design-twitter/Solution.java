
import java.util.*;

class Twitter {

    Map<Integer, Set<Integer>> following;
    Map<Integer, List<Tweet>> tweets;
    int time = 0;

    class Tweet {
        int id;
        int time;

        Tweet(int id, int time) {
            this.id = id;
            this.time = time;
        }
    }

    public Twitter() {
        following = new HashMap<>();
        tweets = new HashMap<>();
    }

    public void postTweet(int userId, int tweetId) {
        tweets.putIfAbsent(userId, new ArrayList<>());

        tweets.get(userId).add(new Tweet(tweetId, time++));
    }

    public List<Integer> getNewsFeed(int userId) {

        List<Integer> result = new ArrayList<>();

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(b[0], a[0])
        );

        Set<Integer> users = new HashSet<>();
        users.add(userId);

        users.addAll(
            following.getOrDefault(userId, new HashSet<>())
        );

        for (int user : users) {

            List<Tweet> list = tweets.get(user);

            if (list != null && !list.isEmpty()) {
                int index = list.size() - 1;

                pq.offer(new int[]{
                    list.get(index).time, user, index
                });
            }
        }

        while (!pq.isEmpty() && result.size() < 10) {

            int[] current = pq.poll();

            int user = current[1];
            int index = current[2];

            result.add(tweets.get(user).get(index).id);

            if (index > 0) {
                Tweet previous = tweets.get(user).get(index - 1);

                pq.offer(new int[]{
                    previous.time, user, index - 1
                });
            }
        }

        return result;
    }

    public void follow(int followerId, int followeeId) {

        if (followerId == followeeId) {
            return;
        }

        following.putIfAbsent(followerId, new HashSet<>());

        following.get(followerId).add(followeeId);
    }

    public void unfollow(int followerId, int followeeId) {

        if (following.containsKey(followerId)) {
            following.get(followerId).remove(followeeId);
        }
    }
}
