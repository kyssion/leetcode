package leetcode;

import leetcode.util.ShowUtil;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class code2999_统计强大整数的数目 {

    // todo 一个思路 区间可以用大范围减小范围
    public static void main(String[] args) {

        int[] nIs1 = new int[]{11,22,33,44,55,66,77,88,99};
        List<Integer> ans = new ArrayList<>();
        for(int a=10;a<=99;a++){
            for(int b=0;b<=99;b++){
                if(a/10+a%10==b/10+b%10){
                    ans.add(a*100+b);
                }
            }
        }
        ShowUtil.showList2(ans,false);

        code2999_统计强大整数的数目 c = new code2999_统计强大整数的数目();
//        System.out.println(c.numberOfPowerfulInt(1,6000,4, "124")); // 5
//        System.out.println(c.numberOfPowerfulInt(15,215,6, "10")); // 2
//        System.out.println(c.numberOfPowerfulInt(15,12514,6, "14")); //68
//        System.out.println(c.numberOfPowerfulInt(1134,651151,4, "124")); // 123
//        System.out.println(c.numberOfPowerfulInt(13431,41241,4, "124")); // 13
////
//        System.out.println(c.numberOfPowerfulInt(17123,1341514, 4, "124")); // 212
//        System.out.println(c.numberOfPowerfulInt(131,1341,1, "11"));
        System.out.println(c.numberOfPowerfulInt(8385922281L,56724293041189L,6, "51662"));
    }

    public  long numberOfPowerfulInt(long start, long finish , int limit , String s) {
        long baseNum = Long.parseLong(s);
        if (baseNum > finish) {
            return 0;
        }
        char limitCr =  (char) (limit + '0');
        long lastSpeed = (long) Math.pow(10, s.length());
        String finishStr = getEndNum(finish, lastSpeed, baseNum,limitCr,lastSpeed);
        String startStr = getStartNum(start, lastSpeed, baseNum,limitCr, lastSpeed);
        return getSum(finishStr, 0, (char) (limit + '0')) - getSum(startStr, 0, (char) (limit + '0'))+1;
    }

    public long getSum(String str,int index , char limit){
        if(index == str.length()-1){
            long min = Math.min(str.charAt(index)-'0',limit-'0');
            return min+1;
        }
        if(str.charAt(index)>limit){
            return (long)Math.pow(limit-'0'+1,str.length()-index);
        }
        return (str.charAt(index)-'0')*(long)Math.pow(limit-'0'+1,str.length()-index-1)+getSum(str,index+1,limit);
    }

    public String getEndNum(long num, long diff, long baseNum,char limit, long lastSpeed) {
        long lastNum = num %diff;
        num = (long)(num/diff)*diff + baseNum;
        if(lastNum<baseNum){
            num = num-diff;
        }
        return String.valueOf(num/lastSpeed);
    }
    public String getStartNum(long num, long diff, long baseNum,char limit, long lastSpeed) {
        long lastNum = num % diff;
        num = (long) (num / diff) * diff + baseNum;
        if (lastNum > baseNum) {
            num = num + diff;
        }
        num = num / lastSpeed;
        char[] item = String.valueOf(num).toCharArray();
        for(int a=item.length-1;a>=1;a--){
            if(item[a]>limit){
                for(int b=a;b<item.length;b++){
                    item[b] = '0';
                }
                item[a-1]+=1;
            }
        }
        if(item[0]>limit){
            Arrays.fill(item,'0');
            return "1"+new String(item);
        }
        return new String(item);
    }
}
