package leetcode.num2700_3000;

public class code2847_更定数字成绩最小的数字 {
    public static void main(String[] args) {
        System.out.println(new code2847_更定数字成绩最小的数字().getSmallestNumber(44));
    }
    public String smallestNumber(long n) {
        if (n==0){
            return "0";
        }
        StringBuilder ans = getSmallestNumber(n);
        return ans.toString();
    }

    private StringBuilder getSmallestNumber(long n) {
        StringBuilder ans = new StringBuilder();
        for (int a=9;a>=2;a--){
            if (n%a==0){
                long nextItem = n/a;
                if(nextItem==1){
                    ans.append(a);
                    return ans;
                }
                StringBuilder nextAns = getSmallestNumber(nextItem);
                if (nextAns.toString().equals("-1")){
                    return nextAns;
                }
                nextAns.append(a);
                return nextAns;
            }
        }
        if (n<10){
            ans.append(n);
        }else{
            ans.append(-1);
        }
        return ans;
    }
}

// 2

