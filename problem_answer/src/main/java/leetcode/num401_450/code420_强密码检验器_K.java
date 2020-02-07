package leetcode.num401_450;

/**
 * 下界是缺失的字符类型 N_{c}N
 * c
 * ​
 *   。
 *
 * 如果长度 ll 小于 6，那么通过添加 6-l6−l 个字符使密码合法，因为最长长度是 5 。添加一个字符就可以打破连续三字符，所以不需要考虑连续，结果 \max(6-l, N_c)max(6−l,N
 * c
 * ​
 *  ) 。
 *
 * 如果长度 ll 小于等于 20， 那么通过替换进行去连续，一个长度为 ss 的连续串，需要 s/3s/3 次替换。（需要 （s-2)/2（s−2)/2 次插入或 x-2x−2 次删除，所以不考虑）。替换次数为 N_mN
 * m
 * ​
 *  ，结果 \max(N_m, N_c)max(N
 * m
 * ​
 *  ,N
 * c
 * ​
 *  ) 。
 *
 * 长度大于 20 必须要使用删除 l - 20l−20 次，删除后还需要修改去除连续，结果是\max(N_m, N_c)+l-20max(N
 * m
 * ​
 *  ,N
 * c
 * ​
 *  )+l−20 。
 *
 * 在删除的同时尽量消除连续以减少后续修改的数量。如果串中的连续串长度全部是 3n+23n+2 的形式，那么必须消除3个，才能减少一次修改，总共消除 N_rN
 * r
 * ​
 *   次, 结果 \max(N_m - N_r/3, N_c)+l-20max(N
 * m
 * ​
 *  −N
 * r
 * ​
 *  /3,N
 * c
 * ​
 *  )+l−20 。
 *
 * 然而连续子串的长度还可以是 3n3n 与 3n+13n+1 的形式，我们发现对于 3n3n 形式的子串，只需要删除一个字符就能减少一次未来的修改。而连续子串的长度变为 3n+23n+2 的形式。而 3n+13n+1 形式的连续子串需要删除两个字符，从而减少一次未来的修改，并变为 3n+23n+2 的形式。
 *
 * 统计 3n3n 与 3n+13n+1 型子串的个数 N_0N
 * 0
 * ​
 *   与 N_1N
 * 1
 * ​
 *   ，先转化 3n3n 型，如果能全转化，那么后续少修改 N_0N
 * 0
 * ​
 *   次，否则转化 N_rN
 * r
 * ​
 *   个，未来少修改 N_rN
 * r
 * ​
 *   次。然后转化 3n+13n+1 型，全转化还需要 2 N_12N
 * 1
 * ​
 *   次删除，如果能全转化，那么后续少修改 N_1N
 * 1
 * ​
 *   次，否则转化 N_r/2N
 * r
 * ​
 *  /2 个，未来少修改 N_r/2N
 * r
 * ​
 *  /2 次。
 *
 * 全部转化为 3n+23n+2 型后，结果如之前所述。
 *
 * 作者：JRiver
 * 链接：https://leetcode-cn.com/problems/strong-password-checker/solution/shi-jian-onkong-jian-o10mssi-lu-by-jriver/
 * 来源：力扣（LeetCode）
 * 著作权归作者所有。商业转载请联系作者获得授权，非商业转载请注明出处。
 */
//TODO 玄学
public class code420_强密码检验器_K {

    public static void main(String[] args) {
        System.out.println(new code420_强密码检验器_K().strongPasswordChecker4("AAAAA"));
    }


    public int intstrongPasswordCheck5(String s){
        if (s.length() == 0) return 6;
        char[] cs = s.toCharArray();
        boolean upper = false;
        boolean lower = false;
        boolean digital = false;
        int count = 1;
        char cc = cs[0];
        if (cc >= 'A' && cc <= 'Z') {
            upper = true;
        } else if (cc >= 'a' && cc <= 'z') {
            lower = true;
        } else if (cc >= '0' && cc <= '9') {
            digital = true;
        }
        int ccount = 0;
        int[] yu = new int[3];
        for (int i = 1; i < cs.length; i++) {
            if (!upper) {
                if (cs[i] >= 'A' && cs[i] <= 'Z') {
                    upper = true;
                }
            }
            if (!lower) {
                if (cs[i] >= 'a' && cs[i] <= 'z') {
                    lower = true;
                }
            }
            if (!digital) {
                if (cs[i] >= '0' && cs[i] <= '9') {
                    digital = true;
                }
            }
            if (cs[i] == cc) {
                count++;
            } else {
                if(count>=3){
                    ccount += count / 3;
                    yu[count % 3]++;
                }
                count = 1;
                cc = cs[i];
            }
        }
        if(count>=3){
            ccount += count / 3;
            yu[count % 3]++;
        }
        int change = 3;
        if (upper) change--;
        if (lower) change--;
        if (digital) change--;
        if (cs.length < 6) {
            int dif = 6 - cs.length;
            return Math.max(dif, change);
        } else if (cs.length <= 20) {
            return Math.max(ccount, change);
        } else {
            int dif = cs.length - 20;
            while(ccount>0&&dif>0){
                if(yu[0]>0){
                    ccount--;
                    dif--;
                    yu[2]++;
                    yu[0]--;
                }else if(yu[1]>0){
                    ccount--;
                    dif-=2;
                    yu[2]++;
                    yu[1]--;
                }else if(yu[2]>0){
                    ccount--;
                    dif-=3;
                    yu[2]--;
                }
            }
            if(dif<=0) {
                if(dif<0) ccount++;
                return Math.max(ccount, change)+ cs.length - 20;
            }else{
                return cs.length - 20+change;
            }
        }
    }

    public int strongPasswordChecker4(String s){

        char[] itemArr = s.toCharArray();
        int speed = 0;
        int max=1;
        int min=1;
        int num = 1;
        int length = s.length();
        for (int a=0;a<itemArr.length;a++){
            if(itemArr[a]>='a'&&itemArr[a]<='z'){
                min=0;
            }else  if(itemArr[a]>='A'&&itemArr[a]<='Z'){
                max=0;
            }else{
                num=0;
            }
        }
        if(s.length()<6){
            for (int a=0;a<itemArr.length;a++){
                if(a>=2&&itemArr[a]==itemArr[a-1]&&itemArr[a]==itemArr[a-2]){
                    itemArr[a-1]='*';
                    if(itemArr[a]>='a'&&itemArr[a]<='z'){
                        if(max==1){
                            max=0;
                        }else if(num==1){
                            num=0;
                        }
                    }else  if(itemArr[a]>='A'&&itemArr[a]<='Z'){
                        if(min==1){
                            min=0;
                        }else if(num==1){
                            num=0;
                        }
                    }else{
                        if(num==1){
                            min=0;
                        }else if(max==1){
                            max=0;
                        }
                    }
                    speed++;
                    length++;
                }
            }
            if(max!=0){
                speed++;
                length++;
            }
            if(min!=0){
                speed++;
                length++;
            }
            if(num!=0){
                speed++;
                length++;
            }
            speed=length>=6?speed:6-length;
        }else if (s.length()>20){

        }else{

        }
        return speed;
    }

    public int strongPasswordChecker3(String s){
        int speed= 0;
        int length = s.length();
        char[] itemArr= s.toCharArray();
        boolean max = false;
        boolean min = false;
        boolean num = false;
        for(int a=0;a<itemArr.length;a++){
            if(a>=2&&itemArr[a]==itemArr[a-1]&&itemArr[a]==itemArr[a-2]){
                if(itemArr[a]>='a'&&itemArr[a]<='z'){
                    if(s.length()>20){
                        if(max&&num&&a+1<itemArr.length&&itemArr[a+1]!=itemArr[a]){
                            length--;
                        }
                    }else if(s.length()<6){
                        itemArr[a-1]='*';
                        length++;
                    }
                    if(!max){
                        max=true;
                    }else if(!num){
                        num=true;
                    }
                }else if(itemArr[a]>='A'&&itemArr[a]<='Z'){
                    if(s.length()>20){
                        if(min&&num&&a+1<itemArr.length&&itemArr[a+1]!=itemArr[a]){
                            length--;
                        }
                    }else if(s.length()<6){
                        itemArr[a-1]='*';
                        length++;
                    }
                    if(!min){
                        min=true;
                    }else if(!num){
                        num=true;
                    }
                }else {
                    if(s.length()>20){
                        if(min&&max&&a+1<itemArr.length&&itemArr[a+1]!=itemArr[a]){
                            length--;
                        }
                    }else if(s.length()<6){
                        itemArr[a-1]='*';
                        length++;
                    }
                    if(!min){
                        min=true;
                    }else if(!max){
                        max=true;
                    }
                }
                speed++;
            }else{
                if(itemArr[a]>='a'&&itemArr[a]<='z'){
                    min=true;
                }else  if(itemArr[a]>='A'&&itemArr[a]<='Z'){
                    max=true;
                }else{
                    num=true;
                }
            }
        }
        if(length<6){
            speed+=6-length;
        }else if (length>20){
            speed+=length-20;
        }
        return speed;
    }

    public int strongPasswordChecker2(String s) {
        int[] dp= new int[s.length()];
        int speed = 0;
        int hasMax= 1;
        int hasMin = 1;
        int hasNum = 1;
        int length = s.length();
        for(int a=0;a<s.length();a++){
            if (a>0&&s.charAt(a)==s.charAt(a-1)){
                dp[a] = dp[a-1]+1;
            }
            if(s.charAt(a)>='A'&&s.charAt(a)<='Z'){
                hasMax=0;
            } else if(s.charAt(a)>='a'&&s.charAt(a)<='z'){
                hasMin=0;
            } else if(s.charAt(a)>='0'&&s.charAt(a)<='9'){
                hasNum=0;
            }
        }
        for (int a=0,beforeDel=0;a<dp.length;a++){
            if(dp[a]==0){
                beforeDel = 0;
                continue;
            }
            int nowSpeed = dp[a]-beforeDel;
            if(nowSpeed>=2){
                beforeDel = dp[a]+1;
                if(hasMax==1){
                    hasMax=0;
                }else if(hasMin==1){
                    hasMin=0;
                }else if(hasNum==1){
                    hasNum=0;
                }
                speed++;
                dp[a]=-1;
            }
        }
        if(length<=6){
            speed+=Math.max(hasMax+hasMin+hasNum,6-length);
        }else if (length<=20){
            speed+=hasMax+hasMin+hasNum;
        }else{
            speed+= length-20+hasMax+hasMax+hasNum;
        }
        return speed;
    }

    public int strongPasswordChecker(String s) {
        int length = s.length();
        int hasMin = 1;
        int hasMax = 1;
        int hasNum = 1;
        int threeNum = 0;
        for (int a=0;a<s.length();a++){
            if((a+1)%3==0){
                if(s.charAt(a)==s.charAt(a-1)&&s.charAt(a)==s.charAt(a-2)){
                    threeNum++;
                }
            }
            if(s.charAt(a)>='A'&&s.charAt(a)<='Z'){
                hasMax=0;
            } else if(s.charAt(a)>='a'&&s.charAt(a)<='z'){
                hasMin=0;
            } else if(s.charAt(a)>='0'&&s.charAt(a)<='9'){
                hasNum=0;
            }
        }

        int speed = 0;
        while(threeNum>0){
            if(hasMax==1){
                hasMax=0;
                speed++;
                threeNum--;
            }else if(hasMin==1){
                hasMin=0;
                speed++;
                threeNum--;
            }else if(hasNum==1){
                hasNum=0;
                speed++;
                threeNum--;
            }else if (length>20){
                length--;
                speed++;
                threeNum--;
            }else{
                break;
            }
        }
        speed+=threeNum;
        if(length<=6){
            speed+=Math.max(hasMax+hasMin+hasNum,6-length);
        }else if (length<=20){
            speed+=hasMax+hasMin+hasNum;
        }else{
            speed+= length-20+hasMax+hasMax+hasNum;
        }
        return speed;
    }
}
