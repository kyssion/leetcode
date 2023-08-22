package leetcode.num851_900;

public class code849_到最近的人的最近距离 {
    public int maxDistToClosest(int[] seats) {
        int maxItem = 0;
        int beforeItem = 0;
        for (int seat : seats) {
            if (seat == 0) {
                beforeItem++;
            } else {
                maxItem = Math.max(beforeItem, maxItem);
                beforeItem = 0;
            }
        }
        beforeItem = 0;
        for (int a=0;a<seats.length&&seats[a]==0;a++){
            beforeItem ++;
        }
        maxItem = Math.max((maxItem+1)/2, beforeItem );
        beforeItem = 0;
        for (int a=seats.length-1;a>=0&&seats[a]==0;a--){
            beforeItem ++;
        }
        return Math.max(maxItem, beforeItem);
    }
}
