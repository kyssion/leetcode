package leetcode.num851_900;

public class code896_单调数列 {
    public boolean isMonotonic(int[] A) {
        for(int a=2,start = 0,p=0;a<A.length;a++){
            if(A[start]==A[start+1]){
                start++;
            }else{
                p = A[start+1]-A[start];
            }
            if(p<0&&A[a]-A[a-1]<=0||p>0&&A[a]-A[a-1]>=0){
                continue;
            }
            return false;
        }
        return true;
    }

    public boolean isMonotonic2(int[] array) {
        int i = 0;
        int j = 0;
        for(int k=0;k<array.length-1;k++){
            if(array[k]<array[k+1]){
                i++;
            }else if(array[k]>array[k+1]){
                j++;
            }
            //两个都不为0，就不是单调数列
            if(i!=0&&j!=0){
                return false;
            }
        }
        return true;
    }
}
