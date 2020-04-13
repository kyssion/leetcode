package leetcode.num351_400;

import java.util.*;

public class code355_设计推特 {
    class Twitter {
        class Tweet{
            int id;
            int time=0;
            Tweet next;
            public Tweet(int id, int time){
                this.id=id;
                this.time=time;
                next=null;
            }
        }
        /** Initialize your data structure here. */
        HashMap<Integer, Tweet> map;
        HashMap<Integer, HashSet<Integer>> followees;
        int timeStamp;
        public Twitter() {
            map=new HashMap<Integer, Tweet>();
            followees=new HashMap<Integer, HashSet<Integer>>();
            timeStamp=0;
        }

        /** Compose a new tweet. */
        public void postTweet(int userId, int tweetId) {
            Tweet temp=new Tweet(tweetId, timeStamp++);
            Tweet head=map.get(userId);
            temp.next=head;
            head=temp;
            map.put(userId, head);
        }

        /** Retrieve the 10 most recent tweet ids in the user's news feed. Each item in the news feed must be posted by users who the user followed or by the user herself. Tweets must be ordered from most recent to least recent. */
        public List<Integer> getNewsFeed(int userId) {
            List<Integer> res=new ArrayList<Integer>();
            List<Tweet> tweets=new ArrayList<Tweet>();
            if(map.containsKey(userId)) tweets.add(map.get(userId));
            HashSet<Integer> followeeIds=followees.get(userId);
            if(followeeIds!=null){
                for(Integer followeeId: followeeIds){
                    if(map.containsKey(followeeId))
                        tweets.add(map.get(followeeId));
                }
            }
            for(int i=0; i<10; i++){
                int max_index=-1;
                int max=Integer.MIN_VALUE;
                for(int j=0; j<tweets.size(); j++){
                    Tweet temp=tweets.get(j);
                    if(temp==null) continue;
                    if(temp.time>max){
                        max=temp.time;
                        max_index=j;
                    }
                }
                if(max_index>=0){
                    res.add(tweets.get(max_index).id);
                    tweets.set(max_index, tweets.get(max_index).next);
                }
            }
            return res;
        }

        /** Follower follows a followee. If the operation is invalid, it should be a no-op. */
        public void follow(int followerId, int followeeId) {
            if(followerId==followeeId) return;
            HashSet<Integer> followeeIds=followees.get(followerId);
            if(followeeIds==null){
                followeeIds=new HashSet<Integer>();
                followees.put(followerId, followeeIds);
            }
            followeeIds.add(followeeId);
        }

        /** Follower unfollows a followee. If the operation is invalid, it should be a no-op. */
        public void unfollow(int followerId, int followeeId) {
            HashSet<Integer> followeeIds=followees.get(followerId);
            if(followeeIds==null) return;
            followeeIds.remove(followeeId);
        }
    }
}
