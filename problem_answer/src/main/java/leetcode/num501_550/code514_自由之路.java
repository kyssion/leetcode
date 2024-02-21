package leetcode.num501_550;

import java.util.*;
import java.util.concurrent.LinkedBlockingDeque;

public class code514_自由之路 {
    // 广度搜索+ 节支
//    public static void main(String[] args) {
//        System.out.println( new code514_自由之路().findRotateSteps("godding","gd"));
//    }
//
//    public int findRotateStepsVerror(String ring, String key) {
//        int[][] stepMap = new int[100][100];
//
//        StringBuilder itemRing = new StringBuilder(ring+ring);
//        for(char i : key.toCharArray()){
//            //
//        }
//        return ni
//
//    }
//
//    public int findRotateStepsVerror(String ring, String key) {
//        Map<String, Boolean> step = new HashMap<>();
//        StringBuilder nowRing = new StringBuilder(ring);
//        Deque<StringBuilder> stepList = new LinkedBlockingDeque<>();
//        int stepNum = 0;
//        stepList.add(nowRing);
//        while(!stepList.isEmpty()){
//            boolean isFind = false;
//            int size = stepList.size();
//            for (int a=0;a<size;a++){
//                stepNum++;
//                StringBuilder item = stepList.getFirst();
//                if(step.containsKey(item.toString())){
//                    stepList.removeFirst();
//                    continue;
//                }
//                if (item.toString().equals(key)){
//                    isFind = true;
//                    break;
//                }
//                step.put(item.toString(),true);
//                StringBuilder itemDate = stepList.removeFirst();
//                // 左转
//                stepList.add(new StringBuilder(itemDate.substring(1)+itemDate.substring(0,1)));
//                // 右转
//                stepList.add(new StringBuilder(itemDate.substring(0,1)+itemDate.substring(0,itemDate.length()-1)));
//            }
//
//            if (isFind){
//                break;
//            }
//        }
//        return stepNum;
//    }

}
