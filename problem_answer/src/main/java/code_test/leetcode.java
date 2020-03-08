package code_test;


public class leetcode {

    public int maxArea(int[] height) {
        int left = 0;
        int right = height.length-1;
        int max = 0;
        while (left<right){
            if(height[left]>height[right]){
                max = Math.max(height[right]*(right-left),max);
                int maxRight = height[right];
                while(right>left&&height[right]<=maxRight){
                    right--;
                }
            }else{
                max = Math.max(height[left]*(right-left),max);
                int maxLeft = height[left];
                while(left<right&&height[left]<=maxLeft){
                    left++;
                }
            }
        }
        return max;
    }

    public static void main(String[] args) {
        System.out.println(new leetcode().maxArea(new int[]{
                1,8,6,2,5,4,8,3,7
        }));
    }

    public String convert(String s, int numRows) {
        if(numRows==1){
            return s;
        }
        char[] item = s.toCharArray();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(getStartEndString(item,0,numRows));
        for (int a=1;a<numRows-1;a++){
            stringBuilder.append(getMiddleString(item,a,numRows));
        }
        stringBuilder.append(getStartEndString(item,numRows-1,numRows));
        return stringBuilder.toString();
    }

    public String getMiddleString(char[] item,int rot,int allLength){
        StringBuilder stringBuilder = new StringBuilder();
        int p = 0;
        int down = (allLength-1-rot)*2;
        int up = (rot)*2;
        while(rot<item.length){
            stringBuilder.append(item[rot]);
            if(p%2==0){
                rot=rot+down;
            }else{
                rot=rot+up;
            }
            p++;
        }
        return stringBuilder.toString();
    }
    public String getStartEndString(char[] item,int start,int length){
        StringBuilder stringBuilder = new StringBuilder();
        int next = length*2-2;
        while(start<item.length){
            stringBuilder.append(item[start]);
            start+=next;
        }
        return stringBuilder.toString();
    }
}
