package leetcode.num10001_1100;

 // This is MountainArray's API interface.
 // You should not implement it, or speculate about its implementation

public class code1090_山脉数组中查找中间值 {
    class MountainArray {
        int speed;
        int[] item;
        MountainArray(int[] item){
            this.item = item;
            this.speed=0;
        }
        public int get(int index) {
            this.speed++;
            if(speed>=100){
                throw new RuntimeException("error");
            }
            return this.item[index];
        }
        public int length() {
            return this.item.length;
        }
    }
    int length = 0;
    public int findInMountainArray(int target, MountainArray mountainArr) {
        length = mountainArr.length();
        int start = 0;
        int end = length-1;
        return find(target,start,end,mountainArr.get(start),mountainArr.get(end),mountainArr);
    }

    private int find(int target, int start, int end, int sNum, int eNum, MountainArray mountainArr) {
        if (start >= end) {
            if (target == sNum) {
                return start;
            }
            return -1;
        }
        int middle = (start + end) >> 1;
        int mNum = mountainArr.get(middle);
        int nextMNum = mountainArr.get(middle + 1);
        if (mNum > nextMNum) {//高峰右侧
            if (mNum == target) {
                int ans = find(target, start, middle, sNum, mNum, mountainArr);
                if (ans != -1) {
                    return ans;
                }
                return middle;
            } else if (mNum > target) {
                int ans = find(target, start, middle, sNum, mNum, mountainArr);
                if (ans != -1) {
                    return ans;
                }
                return find(target, middle + 1, end, nextMNum, eNum, mountainArr);
            } else {
                return find(target, start, middle, sNum, mNum, mountainArr);
            }
        } else {// 高峰左侧
            if (mNum == target) {
                return middle;
            } else if (mNum > target) {
                int ans = find(target, start, middle, sNum, mNum, mountainArr);
                if (ans != -1) {
                    return ans;
                }
                return find(target, middle + 1, end, nextMNum, eNum, mountainArr);
            } else {
                return find(target, middle + 1, end, nextMNum, eNum, mountainArr);
            }
        }
    }
}
