package leetcode.num2001_2500;

public class code2337_移动片段得到字符串 {
    public static void main(String[] args) {
        System.out.println(new code2337_移动片段得到字符串().canChange("_L__R__R_", "L______RR"));
        System.out.println(new code2337_移动片段得到字符串().canChange("RRL", "RRL"));
        System.out.println(new code2337_移动片段得到字符串().canChange("_R", "R_"));
        System.out.println(new code2337_移动片段得到字符串().canChange("_L__R__R_L", "L______RR_"));


    }


    // 想复杂了 ， 先 从左到右动 L , 在从右想左动R ，就OK
    public boolean canChange(String start, String target){
        if (start.length() != target.length()){
            return false;
        }
        char[] startChars = start.toCharArray();
        char[] targetChars = target.toCharArray();
        // 先调整L
        for (int a=0,b=0;a<targetChars.length;a++){
            if (targetChars[a]=='_'){
                if (startChars[b]=='_'){
                    continue;
                }
                if (startChars[b]=='R'&&(b+1<targetChars.length) && targetChars[b+1]=='_'){
                    startChars[b]='_';
                    startChars[b+1]='R';
                    b++;
                    continue;
                }
                return false;
            }
            if (targetChars[a]=='L'){
                while(b< startChars.length){
                    if (startChars[b]=='R'){
                        return false;
                    }
                    if (startChars[b]=='L'){
                        break;
                    }
                    b++;
                }
                if (b<a){
                    return false;
                }
                startChars[a] = 'L';
                startChars[b] = '_';
                b= a+1;
            }
            if (targetChars[a]=='R'){
                // R的处理首将下标移动到ab相等
                int nextOne = b+1;
                while(b<a&& nextOne < targetChars.length){
                    if (startChars[b]=='L'){
                        return false;
                    }
                    if (startChars[b]=='_'){
                        b++;nextOne++;
                        continue;
                    }
                    while(nextOne<startChars.length){
                        if (startChars[nextOne]=='L'){
                            return false;
                        }
                        if (startChars[nextOne]=='_'){
                            break;
                        }
                        nextOne++;
                    }
                    startChars[b]='_';
                    startChars[nextOne] = 'R';
                    b++;
                    nextOne++;
                }
                if (a!=b || startChars[a]!=targetChars[b]){
                        return false;
                }
                b++;
            }
        }
        return true;
    }

    // 失败的条件 只有一种 ， target的L 做前缀> target , targe R 的右前缀> start , 不过这个有个特殊的点就是前面会影响后面，我们可以用双指针双向逼近来处理
    public boolean canChange_error3(String start, String target){
        if (start.length() != target.length()){
            return false;
        }
        char[] startChars = start.toCharArray();
        char[] targetChars = target.toCharArray();
        for (int a=0,b =0, speed1=0;a<targetChars.length;a++){
            if (targetChars[a]=='_'){
                speed1++;
                continue;
            }
            if (targetChars[a]=='L'){
                int speed2 = 0;
                while(b<startChars.length){
                    if (startChars[b]=='R'){
                        return false;
                    }
                    if (startChars[b]=='_'){
                        speed2++;
                    }
                    if (startChars[b]=='L'){
                        break;
                    }
                    b++;
                }
                if (speed2<speed1){
                    return false;
                }
                startChars[b] = '_';
                b=a+1;
                speed1=0;
            }
            if (targetChars[a]=='R'){
                int speed2 = 0;
                while(b<startChars.length){
                    if (startChars[b]=='L'){
                        return false;
                    }
                    if (startChars[b]=='_'){
                        speed2++;
                    }
                    if (startChars[b]=='R'){
                        break;
                    }
                    b++;
                }
                if (speed2>speed1){
                    return false;
                }
                startChars[b] = '_';
                b=a+1;
                speed1=0;
            }
        }
        return true;
    }

    // 换一种思路我们可以check 分节点的前趋值来处理 忽略顺序问题
    public boolean canChange_error2(String start, String target) {
        if (start.length() != target.length()){
            return false;
        }
        char[] startChars = start.toCharArray();
        char[] targetChars = target.toCharArray();
        int start1 = 0;
        int start2 = 0;
        int speed1 = 0;
        while(start1< startChars.length){
            if (startChars[start1]=='R'){
                speed1++;
            }
            if (startChars[start1]=='L'){
                int speed2 = 0;
                while(start2< targetChars.length){
                    if (targetChars[start2]=='R') {
                        speed2++;
                    }
                    if (targetChars[start2]=='L'){
                        start2++;
                        break;
                    }
                    start2++;
                }
                if (speed1!=speed2) {
                    return false;
                }
            }
            start1++;
        }
        int speed2 =0;
        while(start2< targetChars.length){
            if (targetChars[start2]=='R') {
                speed2++;
            }
            if (targetChars[start2]=='L'){
                break;
            }
            start2++;
        }
        return speed1 == speed2;
    }


        // 方法 1. 有点麻烦未完成 - 思路就是依次匹配移动字符找到匹配的数据
    public boolean canChange_low(String start, String target) {
        if (start.length() != target.length()){
            return false;
        }
        if (start.length()==1){
            return start .equals(target);
        }
        char[] startChars = start.toCharArray();
        char[] targetChars = target.toCharArray();
        for (int a=0;a< targetChars.length;a++){
            if(startChars[a]==targetChars[a]){
                continue;
            }
            if (targetChars[a]=='R' || startChars[a]=='L'){
                return false;
            }
            if (startChars[a]=='R'&& a<startChars.length-1&& startChars[a+1]=='_'){
                startChars[a+1] = 'R';
                continue;
            }
            if (targetChars[a]=='L'&& a<startChars.length-1&& targetChars[a+1]=='_'){
                targetChars[a+1] = 'L';
                continue;
            }
            return false;
        }
        return true;
    }

        //  题目理解错了，这里是让canChange 中的start 和 target 进行比较
    public boolean canChange_error(String start, String target) {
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
