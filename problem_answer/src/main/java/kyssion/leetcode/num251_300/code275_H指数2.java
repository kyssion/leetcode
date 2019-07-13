package kyssion.leetcode.num251_300;

public class code275_H指数2 {
    public static void main(String[] args) {
        System.out.println(new code275_H指数2().hIndex(
                new int[]{
                        0,1,3,5,6,7,8,9,11,13,15,15,16,17,18,29,30
                }
        ));
    }

    public int hIndex(int[] citations) {
        int max= 0;
        for (int a= citations.length-1,b=1;a>=0;a--,b++){
            if(citations[a]>b){
                max = Math.max(b,max);
            }else{
                max = Math.max(citations[a],max);
                break;
            }
        }
        return max;
    }
}
