package leetcode.num501_550;

import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

public class code502_IOP {

    public static void main(String[] args) {
        System.out.println(new code502_IOP().findMaximizedCapital(
                2,0 , new int[]{
                        1,2,3
                }, new int[]{
                        0,1,1
                }
        ));
    }

    class Item {
        int p;
        int c;
        public Item(int p,int c){
            this.p = p;
            this.c = c;
        }
    }

    public int findMaximizedCapital(int k, int W, int[] Profits, int[] Capital) {
        Item[] items = new Item[Profits.length];
        for(int a=0;a<Profits.length;a++){
            items[a] = new Item(Profits[a],Capital[a]);
        }
        PriorityQueue<Item> canAdd = new PriorityQueue<>((o1, o2) -> o2.p-o1.p);
        Arrays.sort(items,(Comparator.comparingInt(o -> o.c)));
        int startIndex = 0;
        for (int a=0;a<items.length;a++){
            if(items[a].c<=W){
                startIndex++;
                canAdd.add(items[a]);
            }else{
                break;
            }
        }
        while(k!=0&&!canAdd.isEmpty()&&canAdd.peek().p>0){
            Item maxItem = canAdd.poll();
            W+= maxItem.p;
            for(int a=startIndex;a<items.length;a++){
                if(items[a].c<=W){
                    canAdd.add(items[a]);
                    startIndex++;
                }else{
                    break;
                }
            }
            k--;
        }
        return W;
    }

    public int findMaximizedCapital2(int k, int W, int[] Profits, int[] Capital) {
        /**
         利用优先队列来完成, 建立两个优先队列, 一个pqCap按成本升序排列, 一个pqPro按受益高低排列
         把所有小于等于W的<成本, 收益>对从pqCap中取出并放入prPro, 只要k大于0就从pqPro中poll一个
         加入W, 最后返回W
         **/
        if(Profits.length < 1) return W;
        PriorityQueue<int[]> pqCap = new PriorityQueue<>((a, b) -> (a[0]-b[0]));
        PriorityQueue<int[]> pqPro = new PriorityQueue<>((a, b) -> (b[1]-a[1]));
        for(int i = 0; i < Profits.length; ++i)
            pqCap.offer(new int[]{Capital[i], Profits[i]});
        while(k-- != 0) {
            while(!pqCap.isEmpty() && pqCap.peek()[0] <= W)
                pqPro.offer(pqCap.poll());
            if(pqPro.isEmpty())
                break;
            W += pqPro.poll()[1];
        }
        return W;
    }
}
