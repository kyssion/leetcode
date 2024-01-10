package leetcode.num901_950;

import leetcode_new.code_2707;

public class code904_水果成栏 {
    public int totalFruitV2(int[] fruits) {
        int j=0;
        int length=1;
        int maxLength=0;
        int[] classes={0,0};
        if(fruits.length==1) return 1;
        classes[0]=fruits[0];
        classes[1]=fruits[0];
        for(int i=1;i<fruits.length;i++){
            if(fruits[i]==classes[0]||fruits[i]==classes[1]){
                length++;
                if(maxLength<length) maxLength=length;
            }else if(classes[0]==classes[1]){
                classes[1]=fruits[i];
                length++;
                if(maxLength<length) maxLength=length;
            }else{
                classes[0]=fruits[i-1];
                classes[1]=fruits[i];
                j=i-1;
                length=1;
                while(fruits[j]==classes[0]){
                    j--;
                    length++;
                }
                if(maxLength<length) maxLength=length;
            }
        }
        return maxLength;
    }
    // todo    滑动窗口
    public int totalFruit(int[] fruits){
        int[] window = new int[fruits.length+1];
        int l = 0, r = 0,ans = 0,same = 0;
        while(r< fruits.length) {
            if (window[fruits[r++]]++==0) same++;
            while(same>2){
                if (--window[fruits[l++]]==0)same--;
            }
            ans = Math.max(ans, r-l);
        }
        return ans;
    }
    // 这种写法 其实水果满了 , 本质上就是最后两个果子
    public int totalFruit_error(int[] fruits) {
        if (fruits.length <= 2) {
            return fruits.length;
        }
        int left = 0;
        int right = 1;
        int num = 2;
        int maxNum = 2;
        for (int a = 2; a < fruits.length; a++) {
            if (fruits[a] != fruits[left] && fruits[a] != fruits[right]) {
                if (fruits[left] == fruits[right]) {
                    left = right;
                    num++;
                    right = a;
                } else {
                    maxNum = Math.max(maxNum, num);
                    left = left + 1;
                    right = a;
                    num = right - left + 1;
                }
            } else {
                if (fruits[left] == fruits[a]) left = a;
                if (fruits[right] == fruits[a]) right = a;
                if (left > right) {
                    int item = left;
                    left = right;
                    right = item;
                }
                num++;
            }
        }
        return Math.max(maxNum, num);
    }

    public static void main(String[] args) {
//        System.out.println( new code904_水果成栏().totalFruit(
//                new int[]{0,1,6,6,4,4,6}
//        ));
//        System.out.println( new code904_水果成栏().totalFruit(
//                new int[]{3,3,3,1,2,1,1,2,3,3,4}
//        ));
        System.out.println(new code904_水果成栏().totalFruit(
                new int[]{
                       1,2,1
                }
        ));
    }

    // todo 双指针  这个代码太丑了, 优化下
    public int totalFruitV3(int[] fruits) {
        int[] basket = new int[2];
        int total = 0;
        int numNow = 0;int maxNum = 0;
        for (int  a=0;a<fruits.length;a++){
            if (total==0){
                basket[total++] = a;numNow ++;
                continue;
            }
            boolean isFind = false;
            for(int b=0;b<total;b++){
                if (fruits[basket[b]] == fruits[a]){
                    numNow ++;basket[b] = a;isFind = true;
                    break;
                }
            }
            if (!isFind){
                if (total<2){
                    basket[total++] = a;numNow ++;
                }else{
                    int minIndex =0 ; int maxIndex=0;
                    if (basket[0]>basket[1]){
                        maxIndex = basket[0];
                        minIndex = basket[1];
                    }else{
                        minIndex = basket[0];
                        maxIndex = basket[1];
                    }
                    numNow = a-minIndex;
                    basket[0] = maxIndex;
                    basket[1] = a;
                }
            }

            maxNum =Math.max(numNow, maxNum);
        }
        return maxNum;
    }
}
