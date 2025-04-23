package leetcode;

public class code781_森林中的兔子 {
    public static void main(String[] args) {
        System.out.println(new code781_森林中的兔子().numRabbits2(
                new int[]{110}
        ));
    }

    public int numRabbits2(int[] answers) {
        int[] map = new int[1001];
        int length = 0;
        for (int a=0;a<answers.length;a++){
            int base = answers[a]+1;
            if(map[base]%base==0){
                length+=base;
            }
            map[base]++;
        }
        return length;
    }
    public int numRabbits(int[] answers) {
        int[] map = new int[1000];
        for (int answer : answers) {
            map[answer]++;
        }
        int ans = map[0];
        for(int a=1;a<map.length;a++){
            if(map[a]==0){
                continue;
            }
            ans += ((int)Math.ceil((double)map[a]/(a+1)))*(a+1);
        }
        return ans;
    }
}
