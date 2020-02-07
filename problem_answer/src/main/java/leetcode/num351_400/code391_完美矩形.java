package leetcode.num351_400;

import java.util.HashSet;
import java.util.PriorityQueue;


/**
 */
public class code391_完美矩形 {

    //TODO 第一种解法 ,  找关键点 , 数点 如果满足完美匹配 , 那么除了做外面的点其余的点都应该不存在
    public boolean isRectangleCover(int[][] rectangles) {

        if (rectangles.length == 0 || rectangles[0].length == 0) return false;

        int x1 = Integer.MAX_VALUE;
        int x2 = Integer.MIN_VALUE;
        int y1 = Integer.MAX_VALUE;
        int y2 = Integer.MIN_VALUE;

        HashSet<String> set = new HashSet<String>();
        int area = 0;

        for (int[] rect : rectangles) {
            x1 = Math.min(rect[0], x1);
            y1 = Math.min(rect[1], y1);
            x2 = Math.max(rect[2], x2);
            y2 = Math.max(rect[3], y2);
            area += (rect[2] - rect[0]) * (rect[3] - rect[1]);
            String s1 = rect[0] + " " + rect[1];
            String s2 = rect[0] + " " + rect[3];
            String s3 = rect[2] + " " + rect[3];
            String s4 = rect[2] + " " + rect[1];

            if (!set.add(s1)) set.remove(s1);
            if (!set.add(s2)) set.remove(s2);
            if (!set.add(s3)) set.remove(s3);
            if (!set.add(s4)) set.remove(s4);
        }

        if (!set.contains(x1 + " " + y1) || !set.contains(x1 + " " + y2) || !set.contains(x2 + " " + y1) || !set.contains(x2 + " " + y2) || set.size() != 4) return false;

        return area == (x2-x1) * (y2-y1);
    }

    //TODO 俄罗斯方块解法,还是找到规律 , 将问题转化 , 保证相同的低,然后每次选择加入的方块是最左并且最下的
    public boolean isRectangleCove2r(int[][] rectangles) {
        PriorityQueue<int[]> itemQu = new PriorityQueue<>(rectangles.length,(one,two)->{
            int d = one[1]-two[1];
            return d==0?one[0]-two[0]:d;
        });
        PriorityQueue<int[]> stQu = new PriorityQueue<>(rectangles.length,(one,two)->{
            int d = one[3]-two[3];
            return d==0?one[2]-two[2]:d;
        });
        int[] before = itemQu.poll();
        int baseLength = before[1];
        int maxRight = Integer.MIN_VALUE;
        stQu.add(before);
        //初始化最下一层
        while(!itemQu.isEmpty()){
            int[] newOne = itemQu.poll();
            //基础层已经找完了
            if(newOne[1]>baseLength){
                break;
            }

            if(newOne[0]!=before[2]) {
                return false;
            }
            int[] newNode = new int[4];
            //合并相同的块
            if(before[3]==newOne[3]){
                newNode[0] = before[0];
                newNode[1] = before[1];
                newNode[2] = newOne[2];
                newNode[3] = newOne[3];
                stQu.poll();
            }else{
                newNode[0] = newOne[0];
                newNode[1] = newOne[1];
                newNode[2] = newOne[2];
                newNode[3] = newOne[3];
            }
            stQu.add(newNode);
            before = newNode;
            maxRight = newNode[2];

        }
        // 层级添加
        while(!itemQu.isEmpty()){
            int[] addItem = itemQu.poll();
            int[] newOne = stQu.poll();
            //新加入的值不能匹配节点
            if(addItem[0]<newOne[0]){
                return false;
            }
            //向下重叠
            if(addItem[1]<newOne[3]){
                return false;
            }
            //新加入的值超过下层的限度
            if(addItem[2]>newOne[2]){
                return false;
            }
            int[] newNode = new int[4];
            newNode[0] = addItem[0];
            newNode[1] = newOne[1];
            newNode[2] = addItem[2];
            newNode[3] = addItem[3];
            stQu.add(newNode);
            if(addItem[0]>newOne[0]){
                newNode = new int[4];
                newNode[0] = addItem[0];
                newNode[1] = newOne[1];
                newNode[2] = addItem[2];
                newNode[3] = addItem[3];
                stQu.add(newNode);
            }
            if(addItem[0]>newOne[0]){
                newNode = new int[4];
                newNode[0] = addItem[0];
                newNode[1] = newOne[1];
                newNode[2] = addItem[2];
                newNode[3] = addItem[3];
                stQu.add(newNode);
            }
        }
        return false;
    }
}
