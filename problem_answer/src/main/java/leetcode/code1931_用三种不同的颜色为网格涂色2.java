package leetcode;

import java.util.*;

public class code1931_用三种不同的颜色为网格涂色2 {
    public static void main(String[] args) {
        System.out.println(new code1931_用三种不同的颜色为网格涂色2().colorTheGrid(1,3));
    }

    public int colorTheGridV2(int m, int n) {
        int max = 1 << (2 * m);
        int mod = 1000000007;
        int count = 0;
        int[] valid1 = new int[max]; // 状压需要一些二进制优化的技巧这里后面再看吧
        A: for (int i = 0; i < max; i++) {
            int temp = i;
            int pre = temp & 3;
            temp >>= 2;
            if (pre == 3) {
                continue A;
            }
            for (int j = 1; j < m; j++) {
                int now = temp & 3;
                if (now == 3 || now == pre) {
                    continue A;
                }
                pre = now;
                temp >>= 2;
            }
            valid1[count++] = i;
        }
        int[][] valid2 = new int[count][count];
        int[] len = new int[count];
        for (int i = 0; i < count; i++) {
            int[] a = new int[m];
            int temp = valid1[i];
            for (int k = 0; k < m; k++) {
                a[k] = temp & 3;
                temp >>= 2;
            }
            for (int j = 0; j < count; j++) {
                if (check(a, valid1[j], m)) {
                    valid2[i][len[i]++] = j;
                }
            }
        }
        int[] dp1 = new int[count];
        int[] dp2 = new int[count];
        Arrays.fill(dp1, 1);
        for (int i = 1; i < n; i++) {
            for (int j = 0; j < count; j++) {
                dp2[j] = 0;
                for (int k = 0; k < len[j]; k++) {

                    dp2[j] = (dp2[j] + dp1[valid2[j][k]]) % mod;

                }
            }
            int[] temp = dp1;
            dp1 = dp2;
            dp2 = temp;
        }
        int ans = 0;
        for (int i = 0; i < count; i++) {
            ans = (ans + dp1[i]) % mod;
        }
        return ans;
    }

    public boolean check(int[] a, int j, int m) {
        for (int i = 0; i < m; i++) {
            if (a[i] == (j & 3)) {
                return false;
            }
            j >>= 2;
        }
        return true;
    }



    class Status{
        int[] list;
        int index;
    }
    public int colorTheGrid(int m, int n) {
        int mod = 1000000007;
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
            nextMap.clear();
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
