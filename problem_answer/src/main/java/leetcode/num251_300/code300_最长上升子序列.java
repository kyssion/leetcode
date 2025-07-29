package leetcode.num251_300;

import java.util.*;

import static java.util.Arrays.binarySearch;

public class code300_最长上升子序列 {

    /**
     * O(n^2)复杂度
     * @param nums
     * @return
     */
    public int lengthOfLISN2(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }
        int[] dp = new int[nums.length];
        dp[0] = 1;
        for (int a = 1; a < nums.length; a++) {
            dp[a]=1;
            for (int b = a; b >= 0; b--) {
                if (nums[b] < nums[a]) {
                    dp[a] = Math.max(dp[b] + 1,dp[a]);
                }
            }

        }
        int max = 0;
        for (int a = 0; a < dp.length; a++) {
            max = Math.max(dp[a], max);
        }
        return max;
    }

    // 二分贪心做法
    class Solution {

        // todo这个方法的思维有点厉害 ， 是这样的观察知发现一个规律， 就是不管长度咋样， 在x的这个位置上，i前端最长的长度就
        // 这么思考如果最长的是2 的话有啥特点呢 ， 最长的长度是3 的话有啥特点呢 ， 发现一个特点， 如果长度的3 的情况下， 长度是2 的最后一个最大致不可能比3 的最大值大。
        // 所以如果构建一个 长度数组，那个这个数组长度 为5 的最后一个的值一定是要比 长度为2 的大，反之不成立 。
        // 然后就可以用2分假设法， 假设长度为2 那么值应该是多少呢。 ？？
        public int lengthOfLIS(int[] nums) {
            int len = 1, n = nums.length;
            if (n == 0) {
                return 0;
            }
            int[] d = new int[n + 1];
            d[len] = nums[0];
            for (int i = 1; i < n; ++i) {
                if (nums[i] > d[len]) {
                    d[++len] = nums[i];
                } else {
                    int l = 1, r = len, pos = 0; // 如果找不到说明所有的数都比 nums[i] 大，此时要更新 d[1]，所以这里将 pos 设为 0
                    while (l <= r) {
                        int mid = (l + r) >> 1;
                        if (d[mid] < nums[i]) {
                            pos = mid;
                            l = mid + 1;
                        } else {
                            r = mid - 1;
                        }
                    }
                    d[pos+1] = nums[i];
                }
            }
            return len;
        }
    }


    public long minimumDifference(int[] nums) {
        long leftNum = 0;
        long rightNum = 0;
        int n = nums.length/3;
        int[][] rightArr = new int[n*2][2];
        boolean[] isDelete = new boolean[nums.length];// 描述删除队列中的值的状态- 0 不是删除队列中的 1 放在了左侧 2 还在右侧
        // 左侧总和
        for(int i=0,j=0;i<n*3;i++){
            if(i<n){
                leftNum += nums[i];
            }else {
                rightNum += nums[i];
                rightArr[j][0]=nums[i];
                rightArr[j][1] = i;
                j++;
            }
        }
        // 右侧排序得到递增序列 . 右侧从小打到大排序 , 并减去最小值得到 初始化的 rightNum
        Arrays.sort(rightArr, Comparator.comparingInt(x -> x[0]));
        for(int i=0;i<n;i++){
            rightNum -= rightArr[i][0];
            isDelete[rightArr[i][1]] = true;
        }
        // 左侧获得一个优先队列，需要每次删除一个最大值
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b)->b-a);
        for(int i=0;i<nums.length/3;i++){
            pq.add(nums[i]);
        }
        long ans = leftNum - rightNum;
        int index = n-1;
        // 运行算法 从中间的nums.length/3 开始 一直运行到 nums.length/3*2 . 穷举left和right的差值
        for(int i = n;i<n*2;i++){
            // 将当前的这个作为左侧
            pq.add(nums[i]);
            leftNum += nums[i] - (pq.isEmpty()?0:pq.poll());
            // 右侧出列
            // 1. 如果当前的值是右侧已经删除了 直接处理
            if(isDelete[i]){
                isDelete[i] = false;// 放在左侧
            }else{
                rightNum -= nums[i];
                while(index>=0&& (rightArr[index][1]<i|| !isDelete[rightArr[index][1]])){
                    isDelete[i]= false;
                    index--;
                }
                if(index>=0){
                    rightNum += rightArr[index][0];
                    isDelete[rightArr[index][1]] = false;
                    index--;
                }
            }
            ans = Math.min(ans,leftNum-rightNum);
        }
        return ans;
    }

    class Tree{
        String path;
        Map<String,Tree> children;
        boolean isEnd;
        public Tree(String path, Map<String,Tree> children, boolean isEnd){
            this.path = path;
            this.children = children;
            this.isEnd = isEnd;
        }
    }

    // 排序循环
    public List<String> removeSubfoldersV2(String[] folder) {
        Arrays.sort(folder);
        Set<String> before = new HashSet<>();
        List<String> ans = new ArrayList<>();
        for(String path:folder){
            String[] pathArray = path.split("/");
            StringBuilder builder = new StringBuilder();
            boolean check = false;
            for(int i=1;i<pathArray.length;i++){
                builder.append("/").append(pathArray[i]);
                if(ans.contains(builder.toString())){
                    check = true;
                    break;
                }
            }
            if(!check){
                ans.add(path);
            }
        }
        return ans;
    }

    // 排序特殊化处理一下
    public List<String> removeSubfolders(String[] folder) {
        Arrays.sort(folder);
        List<String> ans = new ArrayList<>();
        String before = folder[0];
        ans.add(folder[0]);
        for(int i = 1;i<folder.length;i++){
            if(folder[i].startsWith(before)&&folder[i].length()>before.length()&&folder[i].charAt(before.length())=='/'){
                continue;
            }else{
                before = folder[i];
                ans.add(before);
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        System.out.println(new code300_最长上升子序列() .makeFancyString(
                "leeetcode"
        ));
    }
    public String makeFancyString(String s) {
        char[] item = s.toCharArray();
        StringBuilder build = new StringBuilder();
        char lastOne = '0';
        for(int i=0,same=0;i<item.length;i++){
            if(lastOne != item[i]){
                build.append(item[i]);
                same=1;
                lastOne = item[i];
            }else{
                if(same<2){
                    same++;
                    build.append(item[i]);
                }
            }
        }
        return build.toString();
    }
    public int maximumUniqueSubarray(int[] nums) {
        int[] map = new int[2000];
        int sum = 0;int left = 0;int right = 0;int ans = 0;
        while(right<nums.length){
            map[nums[right]]++;
            while (map[nums[right]]>1&&left<right) {
                map[nums[left]]--;
                sum -= nums[left];
                left++;
            }
            sum += nums[right];
            ans = Math.max(ans,sum);
            right++;
        }
        return ans;
    }

    public int maximumGain(String s, int x, int y) {
        char[] item = s.toCharArray();
        char[] stack = new char[item.length];
        int left = 0;
        int right=0;
        int ans = 0;
        for(int i=0;i<item.length;i++){
            if(item[i]!='a'&&item[i]!='b'){
                ans = ans+Math.min(x,y);
                right++;
                left = right;
            }else{
                stack[right++] = item[i];
                if (right - left >=2) {
                    if(x>y){
                        if(stack[right-2]=='a'&&stack[right-1]=='b'){
                            ans = ans+x;
                        }
                        right = right-2;
                    }else{
                        if(stack[right-2]=='b'&&stack[right-1]=='a'){
                            ans = ans+y;
                        }
                        right=right-2;
                    }
                }
            }
        }

        return ans;
    }
}
