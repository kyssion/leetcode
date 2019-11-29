package leetcode.num101_150;

public class code135_分糖果 {

    public static void main(String[] args) {
        System.out.println(new code135_分糖果().candy(new int[]{
               1,2,3,4,5,6,7,4,3,2,1
        }));
    }

    public int candy(int[] ratings) {
        if(ratings.length==0){
            return 0;
        }
        int before=1;
        int downLoadLength=1;
        int topNum = 1;
        int allPice=1;
        for (int a=1;a<ratings.length;a++){
            if(ratings[a]>ratings[a-1]){
                allPice+=++before;
                downLoadLength=1;
                topNum = before;
            } else if(ratings[a]==ratings[a-1]){
                downLoadLength=1;
                before=1;
                allPice+=1;
                topNum = 1;
            }
            else{
                if(before!=1){
                    allPice+=1;
                    downLoadLength++;
                }else{
                    if(downLoadLength<topNum){
                        allPice+=downLoadLength++;
                    }else{
                        allPice+=++downLoadLength;
                        topNum++;
                    }
                }
                before=1;
            }
        }
        return allPice;
    }
}
