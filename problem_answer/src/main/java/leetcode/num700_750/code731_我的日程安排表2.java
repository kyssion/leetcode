package leetcode.num700_750;

public class code731_我的日程安排表2 {

    public static void main(String[] args) {
        MyCalendarTwo item = new MyCalendarTwo();
        item.book(10,20);
        item.book(50,60);
        item.book(10,40);
        item.book(5,15);
        item.book(5,10);
        item.book(25,55);
    }

    static class MyCalendarTwo {
        class Item {
            int start;
            int end;
            Item next;
        }

        Item header = null;

        public MyCalendarTwo() {
            header = new Item();
            header.start=-1;
        }

        public boolean book(int startTime, int endTime) {
            Item item = header.next;
            Item before = header;
            while(item != null){
                if(item.end<=startTime||item.start>=endTime){
                    item =item.next;
                    before = before.next;
                    continue;
                }
                Item start = item;
                Item itemNext = item.next;
                while(itemNext != null&&itemNext.start<endTime){
                    if (itemNext.start<item.end){
                        return false;
                    }
                    itemNext = itemNext.next;
                    item = item.next;
                }
                Item newOne = new Item();
                newOne.start= startTime;
                newOne.end = endTime;
                newOne.next = start.next;
                start.next = newOne;
                return true;
            }
            Item newOne = new Item();
            newOne.start= startTime;
            newOne.end = endTime;
            before.next = newOne;
            return true;
        }
    }
}
