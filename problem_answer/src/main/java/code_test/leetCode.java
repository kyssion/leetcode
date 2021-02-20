package code_test;

public class leetCode {
    public int minSwapsCouples(int[] row) {
        // 构建一个map映射全新
        int[] map = new int[row.length];
        for(int a=0;a<row.length;a++){
            map[row[a]] = a;
        }
        int times = 0;
        for(int a=0;a<row.length;a+=2){
            if(row[a]==-1){
                continue;
            }
            int indexT = map[row[a]];
            if(indexT == a+1){
                row[a] = -1;
                row[a+1] = -1;
            }else{
                row[a] = -1;
                while(row[indexT]!=-1){
                    row[indexT] =-1;
                    times++;
                    if(indexT%2==0){
                        indexT = indexT+1;
                    }else{
                        indexT = indexT-1;
                    }
                }
            }
        }
        return times;
    }
}

