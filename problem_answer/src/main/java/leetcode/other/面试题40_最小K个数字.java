package leetcode.other;

public class 面试题40_最小K个数字 {
    public int[] getLeastNumbers(int[] arr, int k) {
        int[] start = new int[k];
        int length = 0;
        for (int a=0;a<arr.length;a++){
            if(length<k) {
                start[length++] = arr[a];
                rebuild(start,length-1);
            }else{
                if(start[0]>arr[a]){
                    start[0] = arr[a];
                    rebuild(start,length-1);
                }
            }
        }
        return start;
    }

    public void rebuild(int[] arr ,int index ){
        int i = 0;
        while(i<=index){
        }
    }
    public void reserver(int[] arr,int i,int j){
        int item = arr[i];
        arr[i] = arr[j];
        arr[j] = item;
    }
}
