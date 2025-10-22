package data.code2025_10_20;


import leetcode.num51_100.Code78_子集;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicStampedReference;

public class code1625_执行操作后字典序最小的字符串 {

    // 循环暴力 ， 4层 todo
    public String findLexSmallestStringV2(String s, int a, int b) {
        boolean[] visited = new boolean[s.length()];
        int n = s.length();
        String min = s;
        int kLimit=b%2==0?0:9;
        char[] sArr = s.toCharArray();
        for (int i = 0;!visited[i];i=(i+n-b)%n){
            visited[i] = true;
            char[] item = new char[s.length()];
           for(int x=0;x<=kLimit;x++){
               for(int y = 0;y<=9;y++){
                   int charIndex = 0;
                   for(int startIndex = i,z=0;z<n;startIndex = (startIndex+1)%n,z++){
                       if(startIndex%2==0){
                           item[charIndex++] = (char)('0'+(sArr[startIndex]-'0'+x*a)%10);
                       }else{
                           item[charIndex++] = (char)('0'+(sArr[startIndex]-'0'+y*a)%10);
                       }
                   }
                   String newStr = new String(item);
                   if(newStr.compareTo(min)<0){
                       min = newStr;
                   }
               }
           }
        }
        return min;
    }


    public String findLexSmallestString(String s, int a, int b) {
        int[][] numMap = new int[10][s.length()];
        String minString = s;
        for(int i = 0; i < s.length(); i++){
            numMap[0][i] = s.charAt(i) - '0';
        }
        int oIndex = 1;
        int jIndex = 1;
        int startIndex = 0;
        String newStr = "";
        do{
            if(startIndex%2==0){
                jIndex = fillJshu(numMap,1,a,jIndex,s);
                newStr = getStr(startIndex,oIndex,jIndex,numMap,s.length());
            }else{
                oIndex = fillJshu(numMap,0,a,oIndex,s);
                newStr = getStr(startIndex,oIndex,jIndex,numMap,s.length());
            }
            if(newStr.compareTo(minString)<0){
                minString = newStr;
            }
            startIndex = (startIndex+s.length()-b)%s.length();
        }while(startIndex != 0);
        newStr = getStr(0,oIndex,jIndex,numMap,s.length());
        if(newStr.compareTo(minString)<0){
           return newStr;
        }
        return minString;
    }

    private String getStr(int startIndex, int oIndex, int jIndex, int[][] numMap,int length) {
        StringBuffer sb = new StringBuffer();
        int minOIndex = 0;
        int oStartIndex = startIndex%2==0?startIndex:(startIndex+1)%length;
        for(int i = 0;i<oIndex;i++) {
            if (numMap[i][oStartIndex] < numMap[minOIndex][oStartIndex]) {
                minOIndex = i;
            }
        }
        int minJIndex = 0;
        int jStartIndex = startIndex%2==0?(startIndex+1)%length:startIndex;
        for(int i = 0;i<jIndex;i++){
            if(numMap[i][jStartIndex]<numMap[minJIndex][jStartIndex]){
                minJIndex = i;
            }
        }
        for(int i = startIndex,j = 0;j< length;j++,i++){
            int iii = i% length;
            if(iii%2==0){
                sb.append(numMap[minOIndex][iii]);
            }else{
                sb.append(numMap[minJIndex][iii]);
            }
        }
        return sb.toString();
    }

    private int fillJshu(int[][] numMap, int startIndex, int a, int index,String s) {
        if(index!=1){
            return index;
        }
        char[] charArr = s.toCharArray();
        int step = a;
        do {
            for (int i = startIndex; i < s.length(); i += 2) {
                numMap[index][i] = (charArr[i] - '0' + step) % 10;
            }
            index++;
            step = step + a;
        } while (numMap[index - 1][startIndex] != numMap[0][startIndex]&&index<10);
        return index;
    }

    class Item {
        String name="";
        int number=0;
        public Item() {}
        public Item(int number){
            this.number=number;
        }
    }

    public int maxFrequency(int[] nums, int k, int numOperations) {
        int[] map = new int[10001];
        int max = 0;
        for (int i = 0; i < nums.length; i++) {
            map[nums[i]]++;
            max = Math.max(max, nums[i]);
        }
        int left = 0;
        int right =0;
        int allNum =0;
        int ans = 0;
        for(int i=0;i<=max;i++){
            while(left>=0&&left<i-k){
                allNum = allNum-map[left];
                left++;
            }
            while(right<nums.length&&right<=i+k){
                if(map[right]!=0){
                    allNum += map[right];
                }
                right++;
            }
            ans = Math.max(ans,map[i]+Math.min(allNum,numOperations));
        }
        return ans;
    }

    public void Test(){
        AtomicInteger i = new AtomicInteger();
        i.set(new Integer(1));
        System.out.println(i.get());
        i.compareAndSet(new Integer(1),new Integer(2));
        System.out.println(i.get());
        i.compareAndSet(new Integer(2),new Integer(3));
        System.out.println(i.get());
        i.compareAndSet(new Integer(3),new Integer(1));
        System.out.println(i.get());
        i.compareAndSet(new Integer(1),new Integer(2));
        System.out.println(i.get());

        AtomicReference<Integer> j = new AtomicReference<>();
        j.set(new Integer(1));
        System.out.println(j.get());
        j.compareAndSet(new Integer(1),new Integer(2));
        System.out.println(j.get());
        j.compareAndSet(new Integer(2),new Integer(3));
        System.out.println(j.get());
        j.compareAndSet(new Integer(3),new Integer(1));
        System.out.println(j.get());
        j.compareAndSet(new Integer(1),new Integer(2));
        System.out.println(j.get());

        AtomicReference<Item> z  = new AtomicReference<>();
        z.set(new Item(1));
        System.out.println(z.get().number);
        z.compareAndSet(new Item(1),new Item(2));
        System.out.println(z.get().number);
        z.compareAndSet(new Item(2),new Item(3));
        System.out.println(z.get().number);
        z.compareAndSet(new Item(3),new Item(4));
        System.out.println(z.get().number);
        z.compareAndSet(new Item(1),new Item(2));
        System.out.println(z.get().number);
    }

    public static void main(String[] args) {
        new code1625_执行操作后字典序最小的字符串().Test();
    }
}
