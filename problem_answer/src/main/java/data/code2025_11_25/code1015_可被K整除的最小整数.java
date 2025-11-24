package data.code2025_11_25;

public class code1015_可被K整除的最小整数 {
    public static void main(String[] args) {
        System.out.println(new code1015_可被K整除的最小整数().smallestRepunitDivByK(123));
    }
    public int smallestRepunitDivByK(int k) {
        int length = 1;
        int baseY = 1;
        int nextY = 1;
        boolean[] flag = new boolean[k+1];
        while(baseY%k!=0){
            if(flag[baseY]){
                return -1;
            }
            flag[baseY] = true;
            nextY = (nextY*10)%k;
            baseY=(baseY+nextY)%k;
            length++;
        }
        return length;
    }
    class Ans{
        int length;
        int num;
        int nextNum;
    }
    public int smallestRepunitDivByKV2(int k) {
        Ans getMinNum = getMinNun(k);
        int baseY = getMinNum.num%k;
        int ans = getMinNum.length;
        int nextY = getMinNum.nextNum%k;
        boolean[] y = new boolean[k+1];
        while((baseY)%k!=0){
            if(y[baseY]){
                return -1;
            }
            y[baseY] = true;
            baseY = (baseY+nextY)%k;
            nextY = (nextY*10)%k;
            ans++;
        }
        return ans;
    }

    private Ans getMinNun(int k) {
        int item = k;
        int ans = 0;
        int length = 0;
        int nextLength = 1;
        while(item !=0){
            ans = ans*10+1;
            item /= 10;
            length++;
            nextLength = nextLength*10;
        }
        if(ans<k){
            length++;
            ans = ans*10+1;
            nextLength = nextLength*10;
        }
        Ans ansObj = new Ans();
        ansObj.length = length;
        ansObj.num = ans;
        ansObj.nextNum = nextLength;
        return ansObj;
    }

}
