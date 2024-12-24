package leetcode.num1700_1750;

import java.util.PriorityQueue;

public class code1705_吃苹果的最大数目 {

    public static void main(String[] args) {
        System.out.println(new code1705_吃苹果的最大数目().eatenApples(
                new int[]{2,1,1,4,5},
                new int[]{10,10,6,4,2}
        ));
    }

    class Apple{
        int num;
        int lastDay;
        Apple(int num, int lastDay) {
            this.num = num;
            this.lastDay = lastDay;
        }
    }
    public int eatenApples(int[] apples, int[] days) {
        PriorityQueue<Apple> pq = new PriorityQueue<>((a, b)->{
            return a.lastDay-b.lastDay;
        });
        int allApples = 0;
        int day = 0;
        for (;day<apples.length;day++) {
            while(!pq.isEmpty()){
                Apple apple = pq.peek();
                if(apple.num==0 || apple.lastDay<=day){
                    pq.poll();
                    continue;
                }
                break;
            }
            if(apples[day]!=0 && days[day]!=0){
                pq.add(new Apple(apples[day], day+days[day]));
            }
            if(!pq.isEmpty()){
                pq.peek().num--;
                allApples++;
            }

        }
        while(!pq.isEmpty()){
            Apple apple = pq.poll();
            if(apple.num==0 || apple.lastDay<=day){
                continue;
            }
            // 苹果吃不完快坏了
            if(apple.lastDay<=day+apple.num-1){
                allApples+=apple.lastDay-day;
                day = apple.lastDay;
            }else{ // 苹果能吃完
                allApples+= apple.num;
                day = day + apple.num;
            }
        }
        return allApples;
    }
}
