package leetcode.num401_450;

public class code420_强密码检验器 {

    public static void main(String[] args) {
        System.out.println(new code420_强密码检验器().strongPasswordChecker2("DDDDDDDDD"));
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
