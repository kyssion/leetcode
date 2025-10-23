package data.code2025_10_23;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;

public class code3013_将数组分成最小总代价的子数组2 {
    public static void main(String[] args) {
//        System.out.println(new code3013_将数组分成最小总代价的子数组2().minimumCost(
//                new int[]{38,7,42,49,49,30,26,43,6,41,28,17,27,31,9,38,16,42,49},14,16
//
//        ));
                System.out.println(new code3013_将数组分成最小总代价的子数组2().minimumCost(
                new int[]{10,8,18,9},3,1
        ));
    }
    // 满足K大数的数据集
    class MaxKState {
        TreeMap<Long, Long> mapMin=new TreeMap<>();
        TreeMap<Long, Long> mapMax=new TreeMap<>();
        int k=0;
        int minLength = 0;
        int all = 0;
        long sum;
        public MaxKState(int k){
            this.k = k;
            this.sum = 0;
            this.minLength = 0;
            this.all = 0;
        }
        public long add(long num){
            all++;
            // 判断添加的位置
            if(minLength<k){
                mapMin.merge(num, 1L,Long::sum);
                sum+=num;
                minLength++;
            }else{
                // 判断一下是否需要添加到小堆中
                var minLast = mapMin.lastEntry();
                if(minLast.getKey()>num){ // 需要
                    sum= sum-minLast.getKey()+num;
                    mapMin.merge(num,1L,Long::sum);
                    // 将最大的移除合并到大堆中
                    if(minLast.getValue()>1){
                        mapMin.merge(minLast.getKey(), -1L,Long::sum);
                    }else{
                        mapMin.remove(minLast.getKey());
                    }
                    mapMax.merge(minLast.getKey(),1L,Long::sum);
                }else{
                    mapMax.merge(num,1L,Long::sum);
                }
            }
            return sum;
        }
        public  long remove(long num){
            all--;
            // 判断删除的位置
            var maxFirst = mapMax.firstEntry();
            if(maxFirst!=null&&num>=maxFirst.getKey()){
                var item = mapMax.get(num);
                if(item>1){
                     mapMax.merge(num,-1L,Long::sum);
                }else{
                    mapMax.remove(num);
                }
            }else{// 在小堆中
                var item = mapMin.get(num);
                if(maxFirst==null){
                    sum = sum-num;
                    if(item>1){
                        mapMin.merge(num,-1L,Long::sum);
                    }else{
                        mapMin.remove(num);
                    }
                    minLength--;
                }else{
                    sum = sum-num+maxFirst.getKey();
                    if(item>1){
                        mapMin.merge(num,-1L,Long::sum);
                    }else{
                        mapMin.remove(num);
                    }
                    mapMin.merge(maxFirst.getKey(),1L,Long::sum);
                    if(maxFirst.getValue()>1){
                        mapMax.merge(maxFirst.getKey(),-1L,Long::sum);
                    }else{
                        mapMax.remove(maxFirst.getKey());
                    }
                }
            }
            return sum;
        }
    }
    public long minimumCost(int[] nums, int k, int dist) {
        MaxKState kMaxState = new MaxKState(k-2);
        int r = nums.length-1;
        int l = r-dist;
        for(int i = r;i>l;i--){
            kMaxState.add(nums[i]);
        }
        long ans = Long.MAX_VALUE;
        while(r>=k-1){
            int left = r-dist;
            long sum = kMaxState.remove(nums[r]);
            if(left>0){
                sum= kMaxState.add(nums[left]);
            }
            ans = Math.min(ans,sum+nums[0]+nums[r]);
            r--;
        }
        return ans;
    }

}
