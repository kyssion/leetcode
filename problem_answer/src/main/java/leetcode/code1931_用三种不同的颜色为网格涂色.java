package leetcode;

import java.util.*;

public class code1931_用三种不同的颜色为网格涂色 {
    public static void main(String[] args) {
        System.out.println(new code1931_用三种不同的颜色为网格涂色().colorTheGridV2(2,3));
    }

    static final int mod = 1000000007;

    public int colorTheGridV2(int m, int n) {
        // 哈希映射 valid 存储所有满足要求的对一行进行涂色的方案
        Map<Integer, List<Integer>> valid = new HashMap<>();
        // 在 [0, 3^m) 范围内枚举满足要求的 mask
        int maskEnd = (int) Math.pow(3, m);
        for (int mask = 0; mask < maskEnd; ++mask) {
            List<Integer> color = new ArrayList<>();
            int mm = mask;
            for (int i = 0; i < m; ++i) {
                color.add(mm % 3);
                mm /= 3;
            }
            boolean check = true;
            for (int i = 0; i < m - 1; ++i) {
                if (color.get(i).equals(color.get(i + 1))) {
                    check = false;
                    break;
                }
            }
            if (check) {
                valid.put(mask, color);
            }
        }

        // 预处理所有的 (mask1, mask2) 二元组，满足 mask1 和 mask2 作为相邻行时，同一列上两个格子的颜色不同
        Map<Integer, List<Integer>> adjacent = new HashMap<>();
        for (int mask1 : valid.keySet()) {
            for (int mask2 : valid.keySet()) {
                boolean check = true;
                for (int i = 0; i < m; ++i) {
                    if (valid.get(mask1).get(i).equals(valid.get(mask2).get(i))) {
                        check = false;
                        break;
                    }
                }
                if (check) {
                    adjacent.computeIfAbsent(mask1, k -> new ArrayList<>()).add(mask2);
                }
            }
        }

        Map<Integer, Integer> f = new HashMap<>();
        for (int mask : valid.keySet()) {
            f.put(mask, 1);
        }
        for (int i = 1; i < n; ++i) {
            Map<Integer, Integer> g = new HashMap<>();
            for (int mask2 : valid.keySet()) {
                for (int mask1 : adjacent.getOrDefault(mask2, new ArrayList<>())) {
                    g.put(mask2, (g.getOrDefault(mask2, 0) + f.getOrDefault(mask1, 0)) % mod);
                }
            }
            f = g;
        }

        int ans = 0;
        for (int num : f.values()) {
            ans = (ans + num) % mod;
        }
        return ans;
    }


    class Status{
        int[] list;
        int index;
    }
    public int colorTheGrid(int m, int n) {
        int mod = (int) Math.pow(10,9)+7;
        // 所有的状态
        Status status = getStatusList(m);
        Map<Integer, List<Integer>> statusSuccessMap = new HashMap<>();
        for(int a=0;a<status.index;a++){
            for(int b=0;b<status.index;b++){
                int aNum = status.list[a];
                int bNUm = status.list[b];
                boolean isTrue = true;
                while(aNum !=0 && bNUm !=0){
                    if(aNum%10==bNUm%10){
                        isTrue = false;
                        break;
                    }
                    aNum/=10;
                    bNUm/=10;
                }
                if(isTrue){
                   if(!statusSuccessMap.containsKey(status.list[a])){
                       statusSuccessMap.put(status.list[a],new ArrayList<>());
                   }
                   statusSuccessMap.get(status.list[a]).add(status.list[b]);
                }
            }
        }

        Map<Integer,Integer> beforeMap = new HashMap<>();
        Map<Integer,Integer> nextMap = new HashMap<>();
        for(int a=0;a<status.index;a++){
            beforeMap.put(status.list[a],1);
        }
        for (int a=1;a<n;a++){
            for (Map.Entry<Integer, List<Integer>> itemEntry: statusSuccessMap.entrySet()) {
                for(Integer item: itemEntry.getValue()){
                    nextMap.put(itemEntry.getKey(),(nextMap.getOrDefault(itemEntry.getKey(),0)+beforeMap.getOrDefault(item,0))%mod);
                }
            }
            Map<Integer,Integer> s = beforeMap;
            beforeMap = nextMap;
            nextMap = s;
        }
        int ans = 0;
        for (int num : beforeMap.values()) {
            ans = (ans + num) % mod;
        }
        return ans;
    }

    private Status getStatusList(int m) {
        int length = (int) (3*Math.pow(2, m-1));
        int[] ans = new int[length];
        int index = 0;
        for (int a=1;a<=3;a++){
            index = findItem(m-1,index,ans,a,a);
        }
        Status status = new Status();
        status.list = ans;
        status.index = index;
        return status;
    }
    public  int findItem(int m , int index,int[] ans , int beforeNum,int checkNum){
        if(m==0){
            ans[index++] =  beforeNum;
            return index;
        }
        for(int a=1;a<=3;a++){
            if(a==checkNum){
                continue;
            }
            index = findItem(m-1,index,ans,beforeNum*10+a,a);
        }
        return index;
    }
}
