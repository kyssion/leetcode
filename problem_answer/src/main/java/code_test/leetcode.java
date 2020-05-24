package code_test;



public class leetcode {

    public static void main(String[] args) {
        System.out.println(new leetcode().minWindow("ab",
                "b"));
    }


    //ERROR 错误  修正start 位置
    public String minWindow(String s, String t) {
        int[] map = new int[255];
        for(int a=0;a<t.length();a++){
            map[t.charAt(a)]++;
        }
        int[] sMap = new int[255];
        for(int a=0;a<s.length();a++){
            sMap[s.charAt(a)]++;
        }
        for(int a=0;a<t.length();a++){
            if(sMap[t.charAt(a)]<map[t.charAt(a)]){
                return "";
            }
        }
        int last = s.length();
        for(int a=s.length()-1;a>=0;a--){
            char find = s.charAt(a);
            int sNum = sMap[find];
            int tNum = map[find];
            if(sNum==tNum){
                last = a;
                break;
            }
            sMap[find]--;
        }
        int beforeLast = last;
        int start = 0;
        while(start<last){
            if(sMap[s.charAt(start)]<=map[s.charAt(start)]){
                break;
            }
            sMap[s.charAt(start)]--;
            start++;
        }
        int beforeStart = start;
        last++;
        while(last<s.length()){
            sMap[s.charAt(last)]++;
            while(sMap[s.charAt(start)]>map[s.charAt(start)]){
                sMap[s.charAt(start)]--;
                start++;
                if(beforeLast-beforeStart>last-start){
                    beforeLast = last;
                    beforeStart = start;
                }
            }
            last++;
        }
        return s.substring(beforeStart,beforeLast+1);
    }
}
