package code_test;

import java.util.ArrayList;
import java.util.List;

public class leetcode {

    public static void main(String[] args) {
        List<List<Integer>> item = new leetcode().combinationSum3(3,9);
        System.out.println();
    }

    public List<List<Integer>> combinationSum3(int n, int k) {
        List<List<Integer>> ans = new ArrayList<>();
        getAns(1,n,k,ans,new ArrayList<>());
        return ans;
    }

    private void getAns(int i, int n, int k,List<List<Integer>> ans,List<Integer> item) {
        if(n==1){
            if(k>=i&&k<=9){
                item.add(k);
                ans.add(new ArrayList<>(item));
                item.remove(item.size()-1);
                return;
            }
            return;
        }
        int min = (i+i+n-1)*n/2;
        int max = (9+9-n+1)*n/2;
        if(k<min||k>max){
            return;
        }

        if(k==min){
            List<Integer> integers = new ArrayList<>(item);
            for(int a=0;a<n;a++){
                integers.add(i);
                i++;
            }
            ans.add(integers);
            return;
        }
        if(k==max){
            List<Integer> integers = new ArrayList<>(item);
            int start = 9-n+1;
            for(int a=0;a<n;a++) {
                integers.add(start);
                start++;
            }
            ans.add(integers);
            return;
        }
        int indexNow = item.size();
        while(i<=9){
            item.add(i);
            getAns(i+1,n-1,k-i,ans,item);
            item.remove(indexNow);
            i++;
        }
    }
}
