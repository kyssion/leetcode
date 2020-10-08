package leetcode.num401_450;


public class code443_压缩字符串 {

    public static void main(String[] args) {
        System.out.println(new code443_压缩字符串().compress(
                new char[]{
                        'a','b','b','b','b','b','b','b','b','b','b','b','b'
                }
        ));
    }

    public int compress(char[] chars) {
        if (chars.length == 0) {
            return 0;
        }
        if (chars.length == 1) {
            return 1;
        }
        int start = 0;
        int end = chars.length;
        int size = 0;
        int nextStart = 0;
        while(start<end){
            int index = start;
            int times = 0;
            int update = 1;
            int needAdd = 0;
            while(index<end&& chars[index]==chars[start]){
                times++;
                index++;
                if(times==update){
                    update*=10;
                    needAdd++;
                }
            }
            char i =chars[start];
            chars[nextStart++] = i;
            if(times == 1){
                size+=1;
            }else{
                size+= 1+needAdd;
                char[] num = (""+times).toCharArray();
                for(int a=0;a<num.length;a++){
                    chars[nextStart] = num[a];
                    nextStart++;
                }
            }
            start = index;
        }
        return size;
    }

}
