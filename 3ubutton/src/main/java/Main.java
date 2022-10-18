public class Main {
    public static void main(String[] args) {
        int num = 32;
        for (int i = 0; i < 20; i++) {
            var startTime = System.currentTimeMillis();
            int ans =  testV2(num);
            var endTime = System.currentTimeMillis();
            System.out.println("time : "+(endTime-startTime)+" , num : "+ans);
        }
    }
    static int testV2(int num) {        // 正式执行
        int ans = 0;
        for (int i = 0; i < 1000; i++) {
           ans += fibonacci(num);
        }
        return ans;
    }

    static int fibonacci(int i) {
        if (i < 2) return i;
        return fibonacci(i - 2) + fibonacci(i - 1);
    }


}