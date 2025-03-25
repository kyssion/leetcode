package leetcode;

public class code2116_判断一个括号字符串是否有效 {
    public static void main(String[] args) {
        System.out.println(new code2116_判断一个括号字符串是否有效().canBeValid("(((())","111111"));
    }
    public boolean canBeValid(String s, String locked) {
        int[] left = new int[s.length()];
        int[] right = new int[s.length()];
        int[] sArr = new int[s.length()];
        int leftIndex= 0;
        int rightIndex = 0;
        int sIndex = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                if(locked.charAt(i) == '1') {
                    left[leftIndex++] = i;
                }else{
                    sArr[sIndex++] = i;
                }
            }
            if (s.charAt(i) == ')'){
                if (locked.charAt(i) == '1') {
                    if (leftIndex!=0){
                        leftIndex--;
                    }else if(sIndex != 0){
                        sIndex--;
                    }else{
                        return false;
                    }
                }else{
                    sArr[sIndex++] = i;
                }
            }
        }
        if(leftIndex>sIndex){
            return false;
        }
        while(leftIndex !=0){
            if(left[leftIndex-1]<sArr[sIndex-1]){
                sIndex--;
                leftIndex--;
            }else{
                return false;
            }
        }
        return sIndex % 2 == 0;
    }
}
