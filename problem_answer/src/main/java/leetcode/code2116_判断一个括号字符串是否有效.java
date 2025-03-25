package leetcode;

public class code2116_判断一个括号字符串是否有效 {
    public static void main(String[] args) {
        System.out.println(new code2116_判断一个括号字符串是否有效().printZ("()))(()(()()()()(((())())((()((())","1100000000000010000100001000001101"));
        System.out.println(new code2116_判断一个括号字符串是否有效().canBeValid("()))(()(()()()()(((())())((()((())","1100000000000010000100001000001101"));
    }
    public String printZ(String s, String s2){
        StringBuilder ans = new StringBuilder();
        for(int i=0;i<s.length();i++){
            if(s2.charAt(i)=='0'){
                ans.append('*');
            }else{
                ans.append(s.charAt(i));
            }
        }
        return ans.toString();
    }
    public boolean canBeValid(String s, String locked) {
        int aIndex=0, bIndex=0, bStart =0;
        int[] aArr=new int[s.length()];
        int[] bArr=new int[s.length()];
        for (int i = 0; i < locked.length(); i++) {
            if(locked.charAt(i)=='0'){
                bArr[bIndex++] = i;
                continue;
            }
            if (s.charAt(i)=='('){
                aArr[aIndex++] = i;
                continue;
            }
            if(aIndex!=0){
                aIndex--;
                continue;
            }
            if (bIndex!=0){
                bStart++;
                continue;
            }
            return false;
        }
        int beforeBStart = bStart;
        int aStart = 0;
        while(aStart<aIndex){
            while(bStart<bIndex && aArr[aStart]>bArr[bStart]){
                bStart++;
            }
            if(bStart==bIndex){
                break;
            }
            aStart++;
        }
        return aStart==aIndex && (bIndex-beforeBStart-aIndex)%2==0;
    }

    public boolean canBeValidV2(String s, String locked) {
        int[] left = new int[s.length()];
        int[] sArr = new int[s.length()];
        int leftIndex= 0;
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
