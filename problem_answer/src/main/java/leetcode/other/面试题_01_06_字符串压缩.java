package leetcode.other;

public class 面试题_01_06_字符串压缩 {

    public static void main(String[] args) {
        System.out.println(new 面试题_01_06_字符串压缩().compressString("aabcccccaaa"));
    }

    public String compressString(String s) {
        if(s.length()<=0){
            return s;
        }
        char[] item = s.toCharArray();
        StringBuilder st = new StringBuilder();
        char before = s.charAt(0);
        int sppeed = 1;
        for (int a=1;a<item.length;a++){
            if(item[a] == before){
                sppeed++;
            }else{
                st.append(before);
                st.append(sppeed);
                sppeed=1;
                before = item[a];
            }
        }
        st.append(before);
        st.append(sppeed);
        String newSst = st.toString();
        return newSst.length()<s.length()?newSst:s;
    }
}
