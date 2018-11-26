package leetcode;

import java.util.Stack;

public class Code42 {
    public int trap(int[] height) {
        Stack<Item> items = new Stack<>();
        Stack<Water> waters = new Stack<>();

        int[] heightSum = new int[height.length];

        heightSum[0] = height[0];

        for (int a = 1; a < height.length; a++) {
            heightSum[a] = height[a] + heightSum[a - 1];
        }

        for (int a = 0; a < height.length; a++) {
            if(items.empty()||items.peek().itemHeight>height[a]){
                Item item = new Item();
                item.setItemHeight(height[a]);
                item.setItemIndex(a);
            }else{
                Water water = new Water();
                while(!items.empty()){
                    Item item = items.pop();
                    if(item.getItemHeight()>=height[a]){
                        water.setStart(item.getItemIndex());
                        water.setEnd(a);
                        int waterNumber = (a-1-item.getItemIndex())*Math.min(height[a],item.getItemHeight())-(heightSum[a-1]-heightSum[item.getItemIndex()]);
                        water.setWaterNumber(waterNumber);
                    }
                }

                while(!waters.empty()){
                    if(waters.peek().getStart()>water.getStart()||waters.peek().getEnd()<water.getEnd()){
                        waters.pop();
                    }else{
                        break;
                    }
                }
                waters.push(water);
            }
        }
        int max = 0;
        while(!waters.empty()){
            max+=waters.pop().getWaterNumber();
        }
        return max;
    }

    class Item {
        private int itemHeight;
        private int itemIndex;

        public int getItemHeight() {
            return itemHeight;
        }

        public void setItemHeight(int itemHeight) {
            this.itemHeight = itemHeight;
        }

        public int getItemIndex() {
            return itemIndex;
        }

        public void setItemIndex(int itemIndex) {
            this.itemIndex = itemIndex;
        }
    }

    class Water {
        private int start;
        private int end;
        private int WaterNumber;

        public int getStart() {
            return start;
        }

        public void setStart(int start) {
            this.start = start;
        }

        public int getEnd() {
            return end;
        }

        public void setEnd(int end) {
            this.end = end;
        }

        public int getWaterNumber() {
            return WaterNumber;
        }

        public void setWaterNumber(int waterNumber) {
            WaterNumber = waterNumber;
        }
    }
}
