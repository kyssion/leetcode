package data.code2025_10_20;

import java.lang.reflect.Array;
import java.util.*;

public class code3346_执行操作后元素的最高频率1 {

    public static void main(String[] args) {
        System.out.println(new code3346_执行操作后元素的最高频率1().maxFrequencyV2(
                new int[]{8,94,71},50,2
        ));
    }
    public boolean hasSameDigits(String s) {
        if(s.length()<2){
            return false;
        }
        int[] item = new int[s.length()];
        for(int i = 0; i < item.length; i++){
            item[i] = s.charAt(i) - '0';
        }
        for(int i = 0; i< item.length-2;i++){
            for (int j = item.length-1;j>i;j--){
                item[j] = (item[j-1]+item[j])%10;
            }
        }
        return item[s.length()-1]==item[s.length()-2];
    }

    public int maxFrequencyV2(int[] nums, int k, int numOperations) {
            Map<Integer, Integer> cnt = new HashMap<>();
            Map<Integer, Integer> diff = new TreeMap<>();
            for (int x : nums) {
                cnt.merge(x, 1, Integer::sum); // cnt[x]++
                diff.putIfAbsent(x, 0); // 把 x 插入 diff，以保证下面能遍历到 x
                // 把 [x-k, x+k] 中的每个整数的出现次数都加一
                diff.merge(x - k, 1, Integer::sum); // diff[x-k]++
                diff.merge(x + k + 1, -1, Integer::sum); // diff[x+k+1]--
            }

            int ans = 0;
            int sumD = 0;
            for (Map.Entry<Integer, Integer> e : diff.entrySet()) {
                sumD += e.getValue();
                ans = Math.max(ans, Math.min(sumD, cnt.getOrDefault(e.getKey(), 0) + numOperations));
            }
            return ans;
        }


    public int maxFrequency(int[] nums, int k, int numOperations) {
        Arrays.sort(nums);
        TreeMap<Integer,Integer> map = new TreeMap<>();
        map.firstEntry();
        map.lastEntry();
        map.entrySet();
        int l = 1;
        int r = nums.length;
        int ans = 1;
        while(l<=r){
            int mid = (r+l)/2;
            if(checkCan(mid,nums,k,numOperations)){
                l = mid+1;
                ans = Math.max(ans,mid);
            }else{
                r = mid-1;
            }
        }
        return ans;
    }

    public boolean checkCan(int mid,int[] nums, int k, int numOperations) {
        int l = 0;
        int r = 0;
        int minNum = Math.max(0,mid-numOperations);
        int[][] maxNums = new int[nums.length][2];
        int s = 0;int e = 0;
        while(r<=nums.length){
            if(r-l<mid&&r<nums.length){
                while(l<=r&&nums[l]+k<nums[r]-k){
                    if(maxNums[s][0]==nums[l]){
                        maxNums[s][1]--;
                    }
                    l++;
                }
                if(e==0||maxNums[e-1][0]!=nums[r]){
                    maxNums[e][1]++;
                    maxNums[e][0] = nums[r];
                    e++;
                }else{
                    maxNums[e-1][1]++;
                }
                r++;
            }else {
                int left = nums[r-1]-k;
                int right = nums[l]+k;
                while(s<e-1){
                    if(maxNums[s][0]<left||maxNums[s][1]<minNum){
                        s++;
                        continue;
                    }
                    break;
                }
//                if(r-l==mid&&(s<e-1||minNum==0||maxNums[e-1][0]<=right&&maxNums[e-1][1]>=minNum)){
//                    return true;
//                }
                if(r-l==mid){
                    if(minNum==0){
                        return true;
                    }
                    if(s==e-1){
                        if(maxNums[e-1][0]>=left&&maxNums[e-1][0]<=right&&maxNums[e-1][1]>=minNum){
                            return true;
                        }
                    }else{
                        if(maxNums[s][0]>=left&&maxNums[s][0]<=right&&maxNums[s][1]>=minNum){
                            return true;
                        }
                    }
                }
                if(maxNums[s][0]==nums[l]){
                    maxNums[s][1]--;
                }
                l++;
                if(r==nums.length){
                    break;
                }
            }
        }
        return false;
    }
}
