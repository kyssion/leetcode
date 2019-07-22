package kyssion.leetcode.num300_350;

public class code321_拼接最大数 {
    public int[] maxNumber(int[] nums1, int[] nums2, int k) {
        return new int[]{};
    }

    public static void main(String[] args) {
        System.out.println(new code321_拼接最大数().getMaxArr(
                new int[]{
                        4,2,1,8,2,7
                }, new int[3], 3
        ));
    }

    /**
     * 快速计算一个数组中最大的x的数
     * @param base
     * @param data
     * @param num
     * @return
     */
    public int getMaxArr(int[] base, int[] data, int num) {
        //构建从后向前的最小序列化积
        int[] map = new int[base.length];
        for (int a = base.length - 1; a >= 0; a--) {
            if (a == base.length - 1) {
                map[a] = a;
            } else {
                if (base[a] < base[a + 1]) {
                    map[a] = a + 1;
                } else if (base[a] == base[a + 1]) {
                    map[a] = map[a + 1];
                } else {
                    int index = a + 1;
                    int mapIndex = map[a + 1];
                    while (index != mapIndex) {
                        if (base[index] < base[a]) {
                            index = mapIndex;
                            mapIndex = map[index];
                        } else {
                            break;
                        }
                    }
                    map[a] = base[a] >= base[index] ? a : index;

                }
            }
        }
        int index = 0;
        int indexMap;
        int speed = 0;
        while (num > 0 && index < map.length) {
            indexMap = map[index];
            while (true) {
                if (index == indexMap || map.length - indexMap < num) {
                    break;
                } else {
                    index = indexMap;
                    indexMap = map[index];
                }
            }
            data[speed++] = base[index];
            index++;
            num--;
        }
        return speed;
    }
}
