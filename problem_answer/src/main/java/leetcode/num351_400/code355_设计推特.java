package leetcode.num351_400;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

public class code355_设计推特 {
    class Twitter {

        class Item {
            Item before;
            Item next;
            int tweetId;
            int times;
        }

        int time;
        int maxLength;
        int nowLength;

        //x用户发送了那些推文
        private Map<Integer,Item> map = new HashMap<>();

        //x用户关注了那些人
        private Map<Integer,Integer> useLookUp = new HashMap<>();

        //x用户的推文列表
        private Map<Integer,Item> twList = new HashMap<>()

        Item showList = new Item();

        /** Initialize your data structure here. */
        public Twitter() {
            time = 0;
            maxLength = 10;
            nowLength = 0;
        }

        /** Compose a new tweet. */
        public void postTweet(int userId, int tweetId) {
            Item start = map.computeIfAbsent(userId,k->new Item());
            Item nowItem = new Item();
            nowItem.before = start;
            nowItem.next = start.next;
            if(nowItem.next!=null){
                nowItem.next.before = nowItem;
            }
            nowItem.times = time++;
            nowItem.tweetId = tweetId;
        }

        /** Retrieve the 10 most recent tweet ids in the user's news feed. Each item in the news feed must be posted by users who the user followed or by the user herself. Tweets must be ordered from most recent to least recent. */
        public List<Integer> getNewsFeed(int userId) {

        }

        /** Follower follows a followee. If the operation is invalid, it should be a no-op. */
        public void follow(int followerId, int followeeId) {

        }

        /** Follower unfollows a followee. If the operation is invalid, it should be a no-op. */
        public void unfollow(int followerId, int followeeId) {

        }
    }

/**
 * Your Twitter object will be instantiated and called as such:
 * Twitter obj = new Twitter();
 * obj.postTweet(userId,tweetId);
 * List<Integer> param_2 = obj.getNewsFeed(userId);
 * obj.follow(followerId,followeeId);
 * obj.unfollow(followerId,followeeId);
 */
}
