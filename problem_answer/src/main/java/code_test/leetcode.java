package code_test;



public class leetcode {
    public int largestRectangleArea(int[] heights){
        if(heights.length==0){
            return 0;
        }
        int[] middleBeofre = new int[heights.length];
        int length = 0 ;
        int max = 0;
        for(int a=0;a<heights.length;a++){
            int now = heights[a];
            while(length>0&&heights[middleBeofre[length-1]]>=now){
                max = Math.max(heights[middleBeofre[length-1]]*( a - middleBeofre[length-1]-1),max);
                length--;
            }
            middleBeofre[length++] = a;
        }
        while(length!=0){
            max = Math.max(heights[middleBeofre[length-1]]*(heights.length-1-middleBeofre[length-1]-1),max);
            length--;
        }
        return max;
    }
}
