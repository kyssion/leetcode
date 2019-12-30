package leetcode.num151_200;

import java.util.Arrays;
import java.util.Comparator;

public class code179_最大数 {

    public static void main(String[] args) {
        System.out.println(new code179_最大数().largestNumber(
                new int[]{
                        4704,6306,9385,7536,3462,4798,5422,5529,8070,6241,9094,7846,663,6221,216,6758,8353,3650,3836,8183,3516,5909,6744,1548,5712,2281,3664,7100,6698,7321,4980,8937,3163,5784,3298,9890,1090,7605,1380,1147,1495,3699,9448,5208,9456,3846,3567,6856,2000,3575,7205,2697,5972,7471,1763,1143,1417,6038,2313,6554,9026,8107,9827,7982,9685,3905,8939,1048,282,7423,6327,2970,4453,5460,3399,9533,914,3932,192,3084,6806,273,4283,2060,5682,2,2362,4812,7032,810,2465,6511,213,2362,3021,2745,3636,6265,1518,8398
                }
        ));
    }

    /**
     * 我的解法 , 如何判断两个数那个应该放在前面, 那个应该放在后面的方式是通过分割的方法来进行判断的
     * 比如1231231234和123
     * 不停的比较前缀就能知道到底那个更好
     * 分析一下 ,  因为前缀相同,所以直接比较不相同的一项就可以了
     * @param nums
     * @return
     */
    public String largestNumber(int[] nums) {
        int zore = 0;
        for(int a: nums){
            if(a==0){
                zore++;
            }
        }
        if(zore==nums.length){
            return "0";
        }
        String[] value = new String[nums.length];
        for (int a = 0; a < nums.length; a++) {
            value[a] = String.valueOf(nums[a]);
        }
        Arrays.sort(value, new Comparator<String>() {
            @Override
            public int compare(String o1, String o2) {
                int index1 = 0;
                int index2 = 0;
                while (index1 < o1.length() && index2 < o2.length()) {
                    if (o1.charAt(index1) > o2.charAt(index2)) {
                        return -1;
                    } else if (o1.charAt(index1) < o2.charAt(index2)) {
                        return 1;
                    } else {
                        index1++;
                        index2++;
                    }
                }
                if (o1.length() == o2.length()) {
                    return 0;
                } else if (o1.length() > o2.length()) {
                    return compare(o1.substring(o2.length()),o2);
                } else{
                    return compare(o1,o2.substring(o1.length()));
                }
            }
        });
        StringBuilder st = new StringBuilder();
        for (String string: value){
            st.append(string);
        }
        return st.toString();
    }


    public String largestNumber2(int[] nums) {
        int zore = 0;
        for(int a: nums){
            if(a==0){
                zore++;
            }
        }
        if(zore==nums.length){
            return "0";
        }
        String[] value = new String[nums.length];
        for (int a = 0; a < nums.length; a++) {
            value[a] = String.valueOf(nums[a]);
        }
        Arrays.sort(value, (o1, o2) -> (o2+o1).compareTo((o1+o2)));
        StringBuilder st = new StringBuilder();
        for (String string: value){
            st.append(string);
        }
        return st.toString();
    }

    /**
     * 官网思路优化版
     * @param a
     * @return
     */
    public String largestNumber3(int[] a) {
        String[] str1=new String[a.length];
        for (int i = 0; i < str1.length; i++) {
            str1[i]=String.valueOf(a[i]);
        }
        Arrays.sort(str1);
        String temp1="";
        for (int i = 0; i < str1.length-1; i++) {
            if(i>0&&(str1[i]+str1[i+1]).compareTo(str1[i+1]+str1[i])>0){
                temp1=str1[i];
                str1[i]=str1[i+1];
                str1[i+1]=temp1;
                i-=2;
            }
            if(i==0&&(str1[i]+str1[i+1]).compareTo(str1[i+1]+str1[i])>0){
                temp1=str1[i];
                str1[i]=str1[i+1];
                str1[i+1]=temp1;
                i-=1;
            }
        }
        String result="";
        for (int i =str1.length-1; i>=0; i--) {
            result+=str1[i];
        }
        if(result.charAt(0)=='0')result="0";
        return result;
    }
}
