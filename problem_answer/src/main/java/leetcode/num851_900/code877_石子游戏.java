package leetcode.num851_900;

public class code877_石子游戏 {

    public static void main(String[] args) {
        System.out.println(new code877_石子游戏().stoneGame(
                new int[]{
                            3,7,2,3
                }
        ));
    }

    int[][] getMax;
    int[] allNum;
    public boolean stoneGame(int[] piles) {
        getMax =  new int[piles.length][piles.length];
        allNum = new int[piles.length];
        allNum[0]=piles[0];
        for(int a=1;a<piles.length;a++){
            allNum[a] = allNum[a-1]+piles[a];
        }
        build(piles,0,piles.length-1);
        return allNum[piles.length-1]-getMax[0][piles.length-1]<getMax[0][piles.length-1];
    }

    private int build(int[] piles, int start, int end) {
        if(start==end){
            getMax[start][end] = piles[start];
            return piles[start];
        }
        if(getMax[start][end]!=0){
            return getMax[start][end];
        }
        int getOne = piles[start] + (allNum[end]-allNum[start])-build(piles,start+1,end);
        int getTwo = piles[end]+(allNum[end-1]-(start==0?0:allNum[start-1]))-build(piles,start,end-1);
        getMax[start][end] = Math.max(getOne,getTwo);
        return getMax[start][end];
    }
}
