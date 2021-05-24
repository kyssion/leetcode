package leetcode.num1400_1500;

import java.util.HashMap;
import java.util.Map;

public class code1442_形成两个异或相等数组的三元组数目 {

    public static void main(String[] args) {
        System.out.println(new code1442_形成两个异或相等数组的三元组数目().countTriplets(
                new int[]{
                        2,3,1,6,7
                }
        ));
        System.out.println(new code1442_形成两个异或相等数组的三元组数目().countTriplets(
                new int[]{
                       1,1,1,1,1
                }
        ));
        System.out.println(new code1442_形成两个异或相等数组的三元组数目().countTriplets(
                new int[]{
                        2,3,1,6,7
                }
        ));
        System.out.println(1^2);
    }

    public int countTriplets(int[] arr) {
        if (arr.length==0){
            return 0;
        }
        Map<Integer,Boolean> has = new HashMap<>();
        int num = 0;
        has.put(arr[0],true);
        for (int a=1;a<arr.length;a++){
            int now = arr[a];
            int next = a;
            while(next>0){
                if(has.containsKey(now)){
                    num++;
                }
                next--;
                now = now^arr[next];
            }
            has.put(arr[a],true);
        }
        return num;
    }
}
