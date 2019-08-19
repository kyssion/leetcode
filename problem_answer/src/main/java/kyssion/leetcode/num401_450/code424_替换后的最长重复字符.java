package kyssion.leetcode.num401_450;

public class code424_替换后的最长重复字符 {

    public static void main(String[] args) {
        System.out.println(new code424_替换后的最长重复字符().characterReplacement("BAAAB", 2));
    }
    /**
     * 这题其实有一个隐藏的条件啊,使用突出数组就可以就行替换了
     * 通过但是事件复杂度有点高
     * @param s
     * @param k
     * @return
     */
    public int characterReplacement(String s,int k){
        if(s.length()==0){
            return 0;
        }
        int[] map = new int[26];
        char[] sArr = s.toCharArray();
        int before = 0;
        int index = 0;
        int max = 0;
        int maxNum = 0;
        while(index<sArr.length){
            map[sArr[index]-'A']++;
            maxNum = Math.max(maxNum,map[sArr[index]-'A']);
            //这里一开始使用的是遍历判断最大值,其实可以用一个标记变量就可以了反思,这里其实不需要用for循环的
//            int maxItemIndex = getMax(map);
            int length = index - before+1;
            if(length-maxNum<=k){
//            if(length-map[maxItemIndex]<=k){
                max = Math.max(length,max);
                index++;
            }else{
                map[sArr[before]-'A']--;
                map[sArr[index]-'A']--;
                before++;
            }
        }
        return max;
    }
    public int getMax(int[] map){
        int index = 0;
        for(int a=0;a<map.length;a++){
            if(map[a]>=map[index]){
                index = a;
            }
        }
        return index;
    }

    /**
     * 思维有漏洞, BAAAB这种情况下其实是不能通过的
     * @param s
     * @param k
     * @return
     */

    public int characterReplacement2(String s,int k){
        return Math.max(getRest(s,k),getRest(new StringBuilder(s).reverse().toString(),k));
    }
    public int getRest(String s, int k) {
        if(s.length()==0){
            return 0;
        }
        char[] item = s.toCharArray();
        char nowChar = item[0];
        int before = 0;
        int index = 1;
        int max = 1;
        int use = 0;
        int bigMax = 0;
        while(index<item.length){
            if(item[index]==nowChar){
                max++;
            }else{
                if(use<k){
                    use++;
                    max++;
                }else{
                    while(before<item.length){
                        if(item[before]!=nowChar){
                            break;
                        }
                        before++;
                    }
                    nowChar = item[before];
                    index = before;
                    use=0;
                    max=1;
                }
            }
            bigMax= Math.max(bigMax,max);
            index++;
        }
        return bigMax;
    }
}
