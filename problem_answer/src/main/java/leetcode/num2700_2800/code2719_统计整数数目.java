package leetcode.num2700_2800;

public class code2719_统计整数数目 {
    public int count(String num1, String num2, int min_sum, int max_sum) {
        int maxLength= Math.max(num1.length(),num2.length());
        return 0;
    }


    // code1944 解法

    public int[] canSeePersonsCount(int[] heights) {
        if (heights.length==0){
            return new int[]{};
        }
        int[] ans = new int[heights.length];
        int[] stack = new int[heights.length];
        int index = 0;
        for(int a=heights.length-1;a>=0;a--){
            ans[a] = 0;
            while(index>0 && heights[stack[index-1]]<heights[a]){
                index--;
                ans[a]++;
            }
            ans[a]+= index!=0?1:0;
            stack[index++] = a;
        }
        return ans;
    }

}

