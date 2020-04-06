package leetcode.num651_700;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class code656_金币路径 {

    public static void main(String[] args) {
        List<Integer> ans = new code656_金币路径().cheapestJump(
                new int[]{
                        1,2,4,-1,2,3,4,-1,3,1,2,3,-1,-1,3,4,1
                },2
        );
        System.out.println();
    }

    public List<Integer> cheapestJump(int[] A, int B) {
        if(A[A.length-1]==-1){
            return new ArrayList<>();
        }
        int[] before = new int[A.length];
        for (int a=B;a<A.length;a++){
            if(A[a]==-1){
                continue;
            }
            int i = -1;
            for(int b=a-1,c=0;c<B;b--,c++){
                if(A[b]==-1){
                    continue;
                }
                if(i==-1){
                    i = b;
                }
                if(A[a]+A[b]<=A[a]+A[i]){
                    i = b;
                }
            }
            if(i==-1){
                return new ArrayList<>();
            }
            A[a] = A[a]+A[i];
            before[a] = i;
        }
        LinkedList<Integer> ans = new LinkedList<>();
        int index = A.length-1;
        while(index!=0){
            ans.addFirst(index+1);
            index = before[index];
        }
        ans.addFirst(index+1);
        if(ans.getFirst()!=1){
            ans.addFirst(1);
        }
        return ans;
    }
}
