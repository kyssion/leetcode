package leetcode.num2650_2700;

public class code2960_删除子串后的字符串最小长度 {
    public static void main(String[] args) {
        System.out.println(new code2960_删除子串后的字符串最小长度().minLength(
                "CAABBDCD"
        ));
    }
    public boolean isSupportV2(char i, char j ){
        return i == 'A' && j == 'B' || i=='C' && j == 'D';
    }
    // todo 这个可以用栈来优化
    public int minLength(String s) {
        int n = s.length();
        char[] st = new char[n];
        int index = -1;
        for (int a=0;a< s.length();a++){
            if (index == -1 || !isSupportV2(st[index],s.charAt(a))){
                st[++index] = s.charAt(a);
            }else{
                index --;
            }
        }
        return index+1;
    }

    public int minLengthV2(String s) {
        char[] item = s.toCharArray();
        int findNum = 0;
        for (int a=0;a<item.length-1;a++){
            int i = a; int j = a+1;
            while(i>=0&& j<item.length  && isSupport(i,j,item)){
                item[i]= '-'; item [j] = '-';
                findNum+= 2;
                while(i>=0&& item[i] == '-'){
                    i--;
                }
                while(j<item.length && item[j] == '-'){
                    j++;
                }
            }
            a = j-1;
        }
        return item.length - findNum;
    }

    public boolean isSupport(int i, int j , char[] item){
        return item[i] == 'A' && item[j] == 'B' || item[i]=='C' && item[j] == 'D';
    }
}
