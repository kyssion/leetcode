package leetcode.num651_700;

import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;

public class code658_找到K个最接近的元素 {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        List<Integer> ans = new ArrayList<>();
        if(k>arr.length){
            return ans;
        }
        if(k == arr.length){
            for (int a:arr){
                ans.add(a);
            }
            return ans;
        }
       int start = 0;
        int end = arr.length-1;
        while(start<end){
            int middle = (start+end)>>1;
            if(arr[middle]>x){
                end = middle;
            }else if(arr[middle]<x){
                start = middle+1;
            }else{
                start = middle;
                break;
            }
        }

        int min = start;
        if(!(start==0||arr[start] == x)){
            if(Math.abs(arr[start-1]-x)<=Math.abs(arr[start]-x)){
                min = start-1;
            }
        }
        Deque<Integer> deque = new LinkedList<>();
        deque.add(arr[min]);
        int i = min-1,j=min+1;
        for(int a=1;a<k;a++){
            if(i<0){
                deque.add(arr[j]);
                j++;
            }
            if(j>=arr.length){
                deque.addFirst(arr[i]);
                i--;
            }

            if(i>=0&&j<arr.length){
                if(Math.abs(arr[i]-x)<=Math.abs(arr[j]-x)){
                    deque.addFirst(arr[i]);
                    i--;
                }else{
                    deque.addLast(arr[j]);
                    j++;
                }
            }
        }
        ans.addAll(deque);
        return ans;
    }

    /**
     * 用了贪心的思想 , 如果是最小 , 那么最小的一定是在中间位置
     * @param arr
     * @param k
     * @param x
     * @return
     */
    public List<Integer> findClosestElements2(int[] arr, int k, int x) {
        int len = arr.length;
        int left = 0;
        int right = len - k;
        while(left < right){
            int mid = left + (right - left) / 2;
            if(x * 2 > (arr[mid] + arr[mid + k]))
                left = mid + 1;
            else
                right = mid;
        }
        List<Integer> res = new ArrayList<Integer>();
        for(int i = left;i < left + k;i++)
            res.add(arr[i]);
        return res;
    }
}
