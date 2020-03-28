package leetcode.num951_100;

/**
 * 堆排序 ,  很有意思的思维过程
 */
public class code945_使数组唯一的最小增量 {

    public static void main(String[] args) {
        System.out.println(new code945_使数组唯一的最小增量().minIncrementForUnique(
                new int[]{
                        3,2,1,2,1,7
                }
        ));
    }

    public int minIncrementForUnique(int[] A) {
        int max = 0;
        int[] itemS = new int[400002];
        for (int a=0;a<A.length;a++){
            itemS[A[a]]++;
            max = Math.max(max,A[a]);
        }
        int ans = 0;
        for (int a=0;a<=max;a++){
            if(itemS[a]>1){
                itemS[a+1]+= itemS[a] - 1;
                ans+=itemS[a]-1;
            }
        }
        if(itemS[max+1]!=1){
            ans+=itemS[max+1]*(itemS[max+1]-1)/2;
        }
        return ans;
    }
}
