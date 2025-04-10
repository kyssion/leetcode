package leetcode;

import java.util.Arrays;

public class code2999_统计强大整数的数目 {
    public static void main(String[] args) {
        code2999_统计强大整数的数目 c = new code2999_统计强大整数的数目();
        System.out.println(c.numberOfPowerfulInt(15,215,6, "10"));
    }

    public long numberOfPowerfulInt(long start, long finish, int limit, String s){
        long baseNum = Long.parseLong(s);
        if (baseNum>finish){
            return 0;
        }
        long diff =  (long)Math.pow(10, s.length());
        start = getStartNum(start, diff, baseNum)/diff;
        finish = getEndNum(finish, diff, baseNum)/diff;
        String startStr = String.valueOf(start);
        String finishStr = String.valueOf(finish);
        long[] dp = new long[finishStr.length()];
        Arrays.fill(dp, -1);
       return getAns(startStr, finishStr,0 , (char) ('0'+limit), dp);
    }
    public long getAns(String startStr, String finishStr,int index, char limit,long[] dp){
        if(index ==finishStr.length()){
            return 1;
        }
        if(dp[index]!=-1){
            return dp[index];
        }
        long ans =0;
        if(index<finishStr.length()-startStr.length()){
            int i = Math.min(limit, finishStr.charAt(index));
            ans = (i-1) * (long)Math.pow(limit+1,finishStr.length()-index-1)+getAns(startStr, finishStr, index+1,limit, dp);
        }else{
            if(startStr.charAt(index)>limit){
                return 0;
            }
            ans = (limit-startStr.charAt(index))*(long)Math.pow(limit+1,finishStr.length()-index-1)+getAns(startStr, finishStr, index+1,limit, dp);
        }
        dp[index] = ans;
        return ans;
    }
    public  long getEndNum(long num, long diff, long baseNum){
        long lastNum = num %diff;
        num = (long)(num/diff)*diff + baseNum;
        if(lastNum<baseNum){
            num = num-diff;
        }
        return num;
    }
    public  long getStartNum(long num, long diff, long baseNum){
        long lastNum = num %diff;
        num = (long)(num/diff)*diff + baseNum;
        if(lastNum>baseNum){
            num = num+diff;
        }
        return num;
    }
    public int getNumLength(long num){
        int index = 0;
        while(num !=0){
            index++;
            num = num/10;
        }
        return index;
    }



    public long numberOfPowerfulIntV22(long start, long finish, int limit, String s) {
        long baseNum = Long.parseLong(s);
        long ans = 0;
        int sIndex = s.length();
        int startLength = getNumLength(start);
        int finishLength = getNumLength(finish);
        while(sIndex<=finishLength){
            if(sIndex<=startLength){
                long max = fillMaxNum(baseNum,startLength,s.length(),limit);
                ans += speet(start,max, limit,s.length(),startLength);
                sIndex = startLength+1;
            }  else if (sIndex< finishLength){
                ans = ans + (limit) * (long) Math.pow(limit + 1, sIndex - startLength - 1);
            } else {
                ans = ans + Math.max(limit, finish) * (long) Math.pow(limit + 1, sIndex - startLength - 1);
            }
            finish = finish/10;
            sIndex++;
        }
        return ans;
    }

    private long speet(long start, long base, int limit,int startLength , int endLength) {
        long sameLengthNum = start % (long)Math.pow(10,startLength);
        if(startLength== endLength){
            return sameLengthNum>base? 0:1;
        }
        start = start / (long)Math.pow(10,startLength);
        if(sameLengthNum>base){
            start++;
        }
        long ans = 0;
        long index = startLength;
        while(index<endLength){
            long a = start%10;
            if(a>limit){
                index++;
                start = start/10;
                continue;
            }else if(a==limit){
                ans = ans + ans;
            }else{
                ans = ans+(limit-a) * (long)Math.pow(limit+1,index-startLength);
            }
            index++;
            start = start/10;
        }
        return ans - sameLengthNum>base? 1:0;
    }

    public long fillMaxNum(long base , int baseLength, int fillLength , int fillNum){
        long titleNum = (long) Math.pow(10,baseLength);
        while(baseLength<fillLength){
            base = base+titleNum*fillNum;
            titleNum = titleNum*10;
            baseLength++;
        }
        return base;
    }


    public long numberOfPowerfulInt2(long start, long finish, int limit, String s) {
        long baseNum = Long.parseLong(s);
        if(baseNum>finish){
            return 0;
        }
        long ans = 0;
        int sIndex = s.length();
        int startLength = getNumLength(start);
        int finishLength = getNumLength(finish);

        //1.  后缀比start 小. 计算相同长度的所有值 .
        if (baseNum<start){
//            if(sIndex == startLength){
//                ans++;
//            }else{
//                while(sIndex<startLength){
//                    ans +=
//                }
//            }
        }
        // 2. 后缀 >= start 小于等于 finish
        if(baseNum>=start){
            ans++;
        }
        // 2.1 进位
        int newStart = Math.max(sIndex,startLength)+1;
        while(newStart<finishLength){
            ans += (limit-1)*(long)Math.pow(limit+1,newStart-sIndex-1);
            newStart++;
        }
        // 2.2 计算最后一位
        long firstNum = getNumFirst(finish,finishLength);
        ans += (Math.min(firstNum, limit))*(long)Math.pow(limit+1,finishLength-sIndex-1);
        return ans;
    }

    private long getNumFirst(long finish, int finishLength) {
        while(finishLength>1){
            finish = finish/10;
            finishLength--;
        }
        return finish;
    }

}
