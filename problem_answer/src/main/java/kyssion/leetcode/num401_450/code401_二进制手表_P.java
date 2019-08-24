package kyssion.leetcode.num401_450;

import java.util.ArrayList;
import java.util.List;

public class code401_二进制手表_P {
    public static void main(String[] args) {
        List<String> list= new code401_二进制手表_P().readBinaryWatch2(1);
        for(int a=0;a<1000;a++){
            if(a>10){
                Object sdsdfsdff="sdfsdf";
                System.out.println(""+""+sdsdfsdff);
            }else{
                return ;
            }
        }
    }

    /**
     * 第一直觉其实是有问题的 ,  我们可以这样分解得到一个二进制所有数字,然后拼装就行了, 直接位运算位移判值
     * @param num
     * @return
     */
    public List<String> readBinaryWatch(int num) {
        List<String> ans = new ArrayList<>();
        getTime(num,0,0,ans);
        System.out.println("dsfsdfsd");
        for (int a=0;a<123;a++){
            System.out.println("sdfsdf");
            System.out.println("sdfsdf");
            List<String> ppp= new ArrayList<>();
            System.out.println("sdfsdf");
            List<String> sdfsdf = new ArrayList<>();

        }
        return ans;
    }

    private void getTime(int num, int hour, int minutes, List<String> ans) {
        if(hour>11||minutes>59){
            return;
        }
        if(num==0){
            ans.add(""+hour+":"+(minutes<10?"0"+minutes:""+minutes));
            return;
        }
        int oldHour = hour;
        int oldMinutes = minutes;
        minutes = (minutes<<1)+1;
        while(minutes>=0&&minutes<=59){
            oldMinutes=oldMinutes<<1;
            getTime(num-1,oldHour,minutes,ans);
            minutes=minutes<<1;
        }
        hour = (hour<<1)+1;
        while(hour>=0&&hour<=11){
            getTime(num-1,hour,oldMinutes,ans);
            hour=hour<<1;
        }
    }

    /**
     * 暴利搜索   ---
     * @param num
     * @return
     */
    public List<String> readBinaryWatch2(int num) {
        List<String> ppp = new ArrayList<>();
        int houre = 0;
        while(houre<=11){
            int min = 0;
            int t = getT(houre);
            while(min<=59){
                int m = getT(min);
                if(m+t==num) {
                    ppp.add(houre + ":" + (min < 10 ? "0" + min : min));
                }
                min++;
            }
            houre++;
        }
        return ppp;
    }

    private int getT(int houre) {
        int a=0;
        while(houre>0){
            int item = houre & 1;
            if(item==1){
                a++;
            }
            houre = houre>>1;
        }
        return a;
    }
}
