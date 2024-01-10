package leetcode.num901_950;

import leetcode_new.code_2707;

public class code904_水果成栏 {


    // 这种写法 边界判断有问题 , 需要重新梳理一下思路 ..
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
                        0,1,1,4,3
                }
        ));
    }

    // todo 双指针  这个代码太丑了, 优化下
    public int totalFruit(int[] fruits) {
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
