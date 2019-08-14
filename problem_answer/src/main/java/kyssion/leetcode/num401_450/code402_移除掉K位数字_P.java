package kyssion.leetcode.num401_450;

public class code402_移除掉K位数字_P {

    public static void main(String[] args) {
        System.out.println(new code402_移除掉K位数字_P().removeKdigits2("110",2));
    }

    /**
     * 妈的看错题目了,这个是算最大值的
     * @param num
     * @param k
     * @return
     */
    public String removeKdigits(String num, int k) {
        char[] arr = num.toCharArray();
        int start,end,midle;
        start=end=midle=0;
        while(end<arr.length&&k!=0){
            if(arr[end]>=arr[midle]){
                arr[midle--] = 0;
                k--;
                if(midle<start){
                    start = midle = end;
                }
            }else {
                midle = end;
            }
            end++;
        }
        char[] item = new char[arr.length];
        int length = 0;
        for (int a=0;a<arr.length;a++){
            if(arr[a]!=0){
                item[length++]= arr[a];
            }
        }
        return String.valueOf(item,0,length);
    }

    /**
     *
     * @param num
     * @param k
     * @return
     */
    public String removeKdigits2(String num, int k) {
        if(num==null||num.length()==0){
            return num;
        }
        if(num.length()==k){
            return "0";
        }
        char[] arr = num.toCharArray();
        int[] st = new int[arr.length];
        int length = 0;
        int i =0;

        while(i<arr.length&& k>0){
            if(length==0){
                st[length++] = i++;
                continue;
            }
            if(arr[i]>=arr[st[length-1]]){
                st[length++] = i;
            }else {
                while(length>0&&k>0){
                    if(arr[st[length-1]]>arr[i]){
                        arr[st[length-1]] = 0;
                        k--;
                        length--;
                    }else{
                        break;
                    }
                }
                st[length++] = i;
            }
            i++;
        }
        while(k>0&&length>0){
            arr[st[length-1]]=0;
            length--;
            k--;
        }
        char[] item = new char[arr.length];
        length = 0;
        int start = 0;
        while(start<arr.length){
            if(arr[start]!=0&&arr[start]!='0'){
                break;
            }
            start++;
        }
        while(start<arr.length){
            if(arr[start]!=0){
                item[length++] = arr[start];
            }
            start++;
        }
        if(length==0){
            return "0";
        }
        return String.valueOf(item,0,length);
    }

    /**
     * 思路类似就是代码超级搓
     * @param num
     * @param k
     * @return
     */
    public String removeKdigits3(String num, int k) {
        if(num.length() <= k)
            return "0";
        char[] dp = new char[num.length()];
        int index = 0;
        for (char c : num.toCharArray()) {
            while(k > 0 && index > 0 && dp[index - 1] > c) {
                index--;
                k--;
            }
            if(c != '0' || index != 0)
                dp[index++] = c;

        }
        String str = new String(dp, 0, index - k);
        return str.equals("") ? "0" : str;
    }

}
