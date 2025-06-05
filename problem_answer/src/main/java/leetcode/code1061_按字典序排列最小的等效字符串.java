package leetcode;

public class code1061_按字典序排列最小的等效字符串 {
    public static void main(String[] args) {
        System.out.println(new code1061_按字典序排列最小的等效字符串().smallestEquivalentString(
                "parker","morris","parser"
        ));
    }

    //  二进制优化 时间复杂度 On
    class Item{
        int groupId;
        int charMap;
        char minChar;
    }
    //a b c d e f g h i j k  l  m  n  o  p  q  r  s  t  u  v  w  x  y  z
    //0 1 2 3 4 5 6 7 8 9 10 11 12 13 14 15 16 17 18 19 20 21 22 23 24 25
    int[] map = new int[]{1,1<<1,1<<2,1<<3,1<<4,1<<5,1<<6,1<<7,1<<8,1<<9,1<<10,1<<11,1<<12,1<<13,1<<14,1<<15,1<<16,1<<17,1<<18,1<<19,1<<20,1<<21,1<<22,1<<23,1<<24,1<<25};
    public String smallestEquivalentString(String s1, String s2, String baseStr) {
        Item[] items = new Item[map.length];
        for (int i = 0; i < map.length; i++) {
            items[i] = new Item();
            items[i].groupId = i;
            items[i].charMap = map[i];
            items[i].minChar = (char)('a'+i);
        }
        for (int i = 0; i < s1.length(); i++) {
            mergeGroup(s1.charAt(i),s2.charAt(i),items);
        }
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < baseStr.length(); i++) {
            char ch = baseStr.charAt(i);
            Item item = items[ch-'a'];
            sb.append(item.minChar);
        }
        return sb.toString();
    }

    public void mergeGroup(char left ,char right , Item[] items) {
        Item leftItem = items[left-'a'];
        Item rightItem = items[right-'a'];
        if (leftItem.groupId == rightItem.groupId) {
            return;
        }
        if(leftItem.minChar > rightItem.minChar) {
            Item i = leftItem;
            leftItem=rightItem;
            rightItem = i;
        }
        leftItem.charMap = (leftItem.charMap | rightItem.charMap);
        int mapRight = rightItem.charMap;
        int step = 1;
        while(mapRight >0) {
            if((mapRight&1)==1) {
                items[step-1]=leftItem;
            }
            mapRight >>= 1;
            step++;
        }
    }
}
