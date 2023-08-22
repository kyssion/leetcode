package leetcode.num2001_2500;

public class code2337_移动片段得到字符串 {
    public static void main(String[] args) {
        System.out.println(new code2337_移动片段得到字符串().canChange("_L__R__R_","L______RR"));
    }

    //  题目理解错了，这里是让canChange 中的start 和 target 进行比较
    public boolean canChange(String start, String target) {
            if (start.length() != target.length()){
                return false;
            }
            if (start.length()==1){
                return start .equals(target);
            }
            char[] startChars = start.toCharArray();
            char[] targetChars = target.toCharArray();
            startChars = reversion(startChars);
            startChars = reversion2(startChars);
            targetChars = reversion(targetChars);
            targetChars = reversion2(targetChars);
            for (int a=0;a<startChars.length;a++){
                if (startChars[a]!=targetChars[a]){
                    return false;
                }
            }
            return true;
        }

        public char[] reversion(char[] item ){
            int left = 0;
            int right = 0;
            while(right< item.length){
                if (item[right]=='_'){
                    right++;
                    continue;
                }
                if (item [right]=='R'){
                    right++;
                    left = right;
                    continue;
                }
                if (item[left]=='_'&& item[right]=='L'){
                    item[left]= 'L';
                    item[right] = '_';
                    left++;
                }
                right ++;
            }
            return item;
        }
        public char[] reversion2(char[] item ){
            int left = item.length-1;
            int right = item.length-1;
            while(right>= 0){
                if (item[right]=='_'){
                    right--;
                    continue;
                }
                if (item [right]=='L'){
                    right--;
                    left = right;
                    continue;
                }
                if (item[left]=='_'&& item[right]=='R'){
                    item[left]= 'R';
                    item[right] = '_';
                    left--;
                }
                right --;
            }
            return item;
        }
}
