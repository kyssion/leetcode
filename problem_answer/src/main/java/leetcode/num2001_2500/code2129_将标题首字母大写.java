package leetcode.num2001_2500;

public class code2129_将标题首字母大写 {
    public static void main(String[] args) {
        System.out.println(new code2129_将标题首字母大写().capitalizeTitle("capiTalIze tHe titLe aB"));
    }
    public String capitalizeTitle(String title) {
        String[] strs = title.split(" ");
        for (int a=0;a< strs.length;a++){
            String nowStr = strs[a];
            nowStr = nowStr.toLowerCase();
            if (nowStr.length()<=2){
                nowStr = nowStr.toUpperCase();
            }else{
                nowStr = String.valueOf(nowStr.charAt(0)).toUpperCase()+nowStr.substring(1);
            }
            strs[a] = nowStr;
        }
        StringBuilder ans = new StringBuilder(strs[0]);
        for (int a=1;a< strs.length;a++){
            ans.append(" ").append(strs[a]);
        }
        return ans.toString();
    }
}
