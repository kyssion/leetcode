package leetcode.num401_450;

public class code441_排列硬币 {
    int arrangeCoins(int n) {
        //1. 暴力求解
        // int i=1;
        // while(n)
        // {
        //     n-=i++;
        //     if(n<i)
        //         break;
        // }
        // return --i;

//        2. 数学方法
         return (int) ((Math.sqrt(n * 8.0 + 1) - 1) / 2);

        //3. 二分法
//        long lo=0,hi=n;
//        while(lo<hi){
//            long mid=(lo+hi+1)>>1;
//            if(mid*(mid+1)>>1 >n)
//                hi=mid-1;
//            else
//                lo=mid;
//        }
//        return (int) hi;
    }
}
