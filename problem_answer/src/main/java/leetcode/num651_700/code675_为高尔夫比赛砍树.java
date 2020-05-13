package leetcode.num651_700;

import leetcode.util.BuildUtil;

import java.util.ArrayList;
import java.util.List;

public class code675_为高尔夫比赛砍树 {


    public static void main(String[] args) {
        List<List<Integer>>  ans  = BuildUtil.createIntegerListEW(new int[][]{
                {1,2,3},{0,4,0},{5,6,7}
        });
        System.out.println(new code675_为高尔夫比赛砍树().cutOffTree(ans));
    }

    class Item {
        int i;
        int j;
        int length;
        public Item(int i,int j,int l){
            this.i = i;
            this.j = j;
            this.length = l;
        }
    }

    public int cutOffTree(List<List<Integer>> forest) {
        if(forest.size()==0){
            return 0;
        }
        if(forest.get(0).get(0)==0){
            return -1;
        }
        int[][] isK = new int[forest.size()][forest.get(0).size()];
        List<Item> find = new ArrayList<>();
        int start = 0;
        int end = 1;
        find.add(new Item(0,0,forest.get(0).get(0)));
        int speed = 0;
        while(start<end){
            int nowEnd = end;
            while(start<end){
                Item i = find.get(start);
                if(canJoin(i.i-1,i.j,i.length,forest,isK,speed)){
                    find.add(new Item(i.i-1,i.j,forest.get(i.i-1).get(i.j)));
                    nowEnd++;
                }
                if(canJoin(i.i+1,i.j,i.length,forest,isK,speed)){
                    find.add(new Item(i.i+1,i.j,forest.get(i.i+1).get(i.j)));
                    nowEnd++;
                }
                if(canJoin(i.i,i.j-1,i.length,forest,isK,speed)){
                    find.add(new Item(i.i,i.j-1,forest.get(i.i).get(i.j-1)));
                    nowEnd++;
                }
                if(canJoin(i.i,i.j+1,i.length,forest,isK,speed)){
                    find.add(new Item(i.i,i.j+1,forest.get(i.i).get(i.j+1)));
                    nowEnd++;
                }
                start++;
            }
            speed++;
            start = end;
            end = nowEnd;
        }
        return getMax(isK,forest);
    }

    public int getMax(int[][] isK,List<List<Integer>> fors){
        int max= 0;
        for(int a=0;a<isK.length;a++){
            for (int b=0;b<isK[a].length;b++){
                if(fors.get(a).get(b)>1){
                    if(isK[a][b]==0){
                        return -1;
                    }
                    max = Math.max(isK[a][b],max);
                }
            }
        }
        return max;
    }

    private boolean canJoin(int i, int j, int length, List<List<Integer>> forest,int[][] isK,int speed) {
        if(i>=0&&i<forest.size()&&j>=0&&j<forest.get(i).size()&&isK[i][j]==0&&forest.get(i).get(j)>length){
            isK[i][j] = speed+1;
            return true;
        }
        return false;
    }
}
