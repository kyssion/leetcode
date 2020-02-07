package leetcode.num451_500;

import java.util.Arrays;

public class code455_分饼干 {
    //正向的
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);
        int can = 0;
        int a=0;
        int b=0;
        while(a<g.length&&b<s.length){
            if(g[a]<=s[b]){
                a++;
                b++;
                can++;
            }else {
                b++;
            }
        }
        return can;
    }
}
