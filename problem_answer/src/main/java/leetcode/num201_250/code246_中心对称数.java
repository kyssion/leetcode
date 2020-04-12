package leetcode.num201_250;

public class code246_中心对称数 {

    public static void main(String[] args) {
        System.out.println(new code246_中心对称数().isStrobogrammatic("2"));
    }

    public boolean isStrobogrammatic(String num) {
        int start = 0;
        int end = num.length()-1;
        char[] item = num.toCharArray();
        while(start<=end){
            if((item[start]==item[end]&&(item[start]=='8'||item[start]=='0'||item[start]=='1'))
                ||item[start]=='6'&&item[end]=='9'||item[start]=='9'&&item[end]=='6'){
               start++;end--;
            }else{
                return false;
            }
        }
        return true;
    }
}
