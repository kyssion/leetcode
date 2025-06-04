package leetcode;

public class code1298_你能从盒子里获得的最大糖果数 {
    public static void main(String[] args) {
        System.out.println(new code1298_你能从盒子里获得的最大糖果数().maxCandies(
                new int[]{1,0,1,0},
                new int[]{7,5,4,100},
                new int[][]{
                        {},{},{},{}
                },
                new int[][]{
                        {1,2},{3},{},{}
                },
                new int[]{1,2}
        ));
    }

    // 18701541990
    public int maxCandies(int[] status, int[] candies, int[][] keys, int[][] containedBoxes, int[] initialBoxes) {
        // 计算每一个盒子的入度
        int[] boxR = new int[status.length];
        for (int[] containedBox : containedBoxes) {
            for (int box : containedBox) {
                boxR[box]++;
            }
        }
        int ans = 0;
        boolean[] hasKey = new boolean[keys.length];
        boolean[] isUse = new boolean[status.length];
        int[] boxStack = new int[status.length];
        int index = 0;
        for (int initialBox : initialBoxes) {
            boxStack[index++] = initialBox;
        }
        while(true){
            boolean hasCanOpen= false;
            int boforeIndex =index;
            for(int i=0;i<boforeIndex;i++){
                int a = boxStack[i];
                if(isUse[a]){
                    continue;
                }
                // 如果入度=0 并且盒子是打开的或者有钥匙
                if((status[a]==1||hasKey[a])){
                    isUse[a]=true;
                    hasCanOpen = true;
                    ans = ans+candies[a];//获取糖果
                    for(int b=0;b<keys[a].length;b++){ //获取key
                        hasKey[keys[a][b]]=true;
                    }
                    for(int b=0;b<containedBoxes[a].length;b++){ // 剥离盒子
                        boxR[containedBoxes[a][b]]--;
                        boxStack[index++] = containedBoxes[a][b];
                    }
                }
            }
            if(!hasCanOpen){
                break;
            }
        }
        return ans;
    }
}
