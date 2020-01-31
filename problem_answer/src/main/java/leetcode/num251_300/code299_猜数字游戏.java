package leetcode.num251_300;

import java.util.HashMap;
import java.util.Map;

public class code299_猜数字游戏 {

    public static void main(String[] args) {
        System.out.println(new code299_猜数字游戏().getHint(
                "11", "10"
        ));
    }

    public String getHint(String secret, String guess) {
        int A = 0;
        int B = 0;
        char[] one = secret.toCharArray();
        char[] twp = guess.toCharArray();
        for (int a = 0; a < one.length; a++) {
            if (one[a] == twp[a]) {
                A++;
                one[a] = twp[a] = '-';
            }
        }
        Map<Character, Integer> key = new HashMap<>();
        for (char i : twp) {
            Integer num = key.getOrDefault(i, 0);
            key.put(i, ++num);
        }
        for (char i : one) {
            if (i != '-' && key.containsKey(i) && key.get(i) != 0) {
                B++;
                key.put(i, key.get(i) - 1);
            }
        }
        return A + "A" + B + "B";
    }

    public String getHint2(String secret, String guess) {
        int []map=new int[10];
        int bulls=0,cows=0;
        for(int i=0;i<secret.length();i++){
            char sc = secret.charAt(i);
            if(sc==guess.charAt(i)){
                bulls++;
            }else{
                map[sc-'0']++;
            }
        }
        for(int i=0;i<guess.length();i++){
            char gc = guess.charAt(i);
            int idx=gc-'0';
            if(gc!=secret.charAt(i)&&map[idx]!=0){
                cows++;
                map[idx]--;
            }
        }
        //http://user:pass@www.test.com:80/dddddd?index=123#chi
        return bulls + "A" + cows + "B";
    }
}
