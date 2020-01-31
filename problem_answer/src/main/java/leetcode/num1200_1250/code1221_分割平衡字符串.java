package leetcode.num1200_1250;

public class code1221_分割平衡字符串 {

    public static void main(String[] args) {
        String iii = "/router/fff/fffff";

    }

    public int balancedStringSplit(String s) {
        char[] arr = s.toCharArray();
        int all = 0;
        for (int a=0,left = 0,right=0;a<arr.length;a++){
            if(arr[a]=='L'){
                left++;
            }else if(arr[a]=='R'){
                right++;
            }
            if(left==right){
                all++;
            }
        }
        return all;
    }
}
