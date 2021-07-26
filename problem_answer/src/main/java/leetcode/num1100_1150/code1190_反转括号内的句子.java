package leetcode.num1100_1150;

//todo 这里有一个坑啊， 这里应该使用入栈出栈的方法处理才行
public class code1190_反转括号内的句子 {
    public static void main(String[] args) {
        System.out.println(new code1190_反转括号内的句子().reverseParentheses("a(bcdefghijkl(mno)p)q"));
    }
    public String reverseParentheses(String s) {
        char[] item = s.toCharArray();
        reverse(item,s.indexOf('('),s.lastIndexOf(')'));
        StringBuilder stringBuilder = new StringBuilder();
        for(char i : item){
            if (i!='('&&i!=')'){
                stringBuilder.append(i);
            }
        }
        return stringBuilder.toString();
    }

    private void reverse(char[] item, int start, int end) {
        if (start>=end){
            return;
        }
        boolean c = true;
        while(start<end&&c){
            c = false;
            if(item[start]!='('){
                start++;c=true;
            }
            if (item[end]!=')'){
                end--;c=true;
            }
        }
        reverse(item,start+1,end-1);
       reverseArr(item,start,end);
    }

    private void reverseArr(char[] item, int start, int end) {
        while(start<end){
            char p = item[start];
            item[start] = item[end];
            item[end] = p;
            start++;
            end--;
        }
    }
}
