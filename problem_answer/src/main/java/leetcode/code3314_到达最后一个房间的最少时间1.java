package leetcode;

import java.lang.reflect.Array;
import java.util.*;

public class code3314_到达最后一个房间的最少时间1 {
    public static void main(String[] args) {

    }

    public int minTimeToReach(int[][] moveTime) {
        int[][] isFind = new int[moveTime.length][moveTime[0].length];
        for (int[] ints : isFind) {
            Arrays.fill(ints, Integer.MAX_VALUE);
        }
        isFind[0][0] = 0;
        for (int i = 0; i < moveTime.length; i++){
            for (int j = 0; j < moveTime[0].length; j++){
                if(i==0&&j==0){
                    continue;
                }
                isFind[i][j] = getMin(i,j,moveTime,isFind);
                reflush(i,j,moveTime,isFind);
            }
        }
        return isFind[moveTime.length-1][moveTime[0].length-1];
    }

    private int getMin(int i, int j, int[][] moveTime, int[][] isFind) {
        int min =isFind[i][j];
        if(i-1>=0){
            min = Math.min(min,isFind[i-1][j]);
        }
        if(i+1<moveTime.length){
            min = Math.min(min,isFind[i+1][j]);
        }
        if(j-1>=0){
            min = Math.min(min,isFind[i][j-1]);
        }
        if(j+1<moveTime[0].length){
            min = Math.min(min,isFind[i][j+1]);
        }
        return Math.max(min,moveTime[i][j])+1;
    }

    private void reflush(int i, int j, int[][] moveTime, int[][] isFind) {
        if(i-1>=0&&isFind[i-1][j]!=Integer.MAX_VALUE){
            int newValue = Math.max(isFind[i][j]+1,moveTime[i-1][j]+1);
            if(newValue<isFind[i-1][j]){
                isFind[i-1][j] = newValue;
                reflush(i-1,j,moveTime,isFind);
            }
        }
        if(i+1<moveTime.length&&isFind[i+1][j]!=Integer.MAX_VALUE){
            int newValue = Math.max(isFind[i][j]+1,moveTime[i+1][j]+1);
            if(newValue<isFind[i+1][j]){
                isFind[i+1][j] = newValue;
                reflush(i+1,j,moveTime,isFind);
            }
        }
        if(j-1>=0&&isFind[i][j-1]!=Integer.MAX_VALUE){
            int newValue = Math.max(isFind[i][j]+1,moveTime[i][j-1]+1);
            if(newValue<isFind[i][j-1]){
                isFind[i][j-1] = newValue;
                reflush(i,j-1,moveTime,isFind);
            }
        }
        if(j+1<moveTime[0].length&&isFind[i][j+1]!=Integer.MAX_VALUE){
            int newValue = Math.max(isFind[i][j]+1,moveTime[i][j+1]+1);
            if(newValue<isFind[i][j+1]){
                isFind[i][j+1] = newValue;
                reflush(i,j+1,moveTime,isFind);
            }
        }
    }

    // 方法1 使用优先队列的逻辑计算
    class Item{
        public Item(int l , int r , int v){
            this.l = l;
            this.r = r;
            this.v = v;
        }
        int l;
        int r;
        int v;
    }
    public int minTimeToReachV(int[][] moveTime) {
        int time =0;
        int ln = moveTime.length;
        int rn = moveTime[0].length;
        boolean[][] isAdd = new boolean[ln][rn];
        isAdd[0][0] = true;
        PriorityQueue<Item> minHeap = new PriorityQueue<>(Comparator.comparingInt(i -> i.v));
        Queue<Item> queue = new LinkedList<>();
        addNewItem(new Item(0,0,moveTime[0][0]),moveTime,minHeap,ln,rn,isAdd);
        while(!minHeap.isEmpty()){
            while(!minHeap.isEmpty()&&minHeap.peek().v<=time){
                queue.add(minHeap.poll());
            }
            if(!queue.isEmpty()){
                time++;
                while(!queue.isEmpty()){
                    Item item = queue.poll();
                    if(item.l==ln-1&&item.r==rn-1){
                        return time;
                    }
                    addNewItem(item,moveTime,minHeap,ln,rn,isAdd);
                }
                continue;
            }
            if(!minHeap.isEmpty()){
                time = minHeap.peek().v;
            }
        }
        return time;
    }

    private void addNewItem(Item item, int[][] moveTime, PriorityQueue<Item> minHeap,int ln, int rn,boolean[][] isAdd) {
        if(item.l-1>=0 && !isAdd[item.l-1][item.r]){
            minHeap.add(new Item(item.l-1,item.r,moveTime[item.l-1][item.r]));
            isAdd[item.l-1][item.r]=true;
        }
        if(item.l+1<ln && !isAdd[item.l+1][item.r]){
            minHeap.add(new Item(item.l+1,item.r,moveTime[item.l+1][item.r]));
            isAdd[item.l+1][item.r]=true;
        }
        if(item.r-1>=0 && !isAdd[item.l][item.r-1]){
            minHeap.add(new Item(item.l,item.r-1,moveTime[item.l][item.r-1]));
            isAdd[item.l][item.r-1]=true;
        }
        if(item.r+1<rn && !isAdd[item.l][item.r+1]){
            minHeap.add(new Item(item.l,item.r+1,moveTime[item.l][item.r+1]));
            isAdd[item.l][item.r+1]=true;
        }
    }
}
