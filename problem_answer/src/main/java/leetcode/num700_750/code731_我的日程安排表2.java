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
            int beforeNum = 0;
            while(item != null){
                if (item.end>=startTime&&item.start<=startTime){
                    beforeNum++;
                }
                if (beforeNum>=2){
                    return false;
                }
                if(item.start >startTime){
                    int beforeNext = 0;
                    Item checkItem = item;
                    while(checkItem != null&& item.start<endTime){
                        beforeNext++;
                        if (beforeNum+beforeNext>=2){
                            return false;
                        }
                        checkItem = checkItem.next;
                    }
                    break;
                }
                item= item.next;
                before= before.next;
            }
            Item newItem = new Item();
            newItem.start=startTime;
            newItem.end=endTime;
            newItem.next=item;
            before.next = newItem;
            return true;
        }
    }
}
