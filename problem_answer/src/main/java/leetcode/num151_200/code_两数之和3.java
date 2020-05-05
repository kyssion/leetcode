package leetcode.num151_200;

import java.util.*;

public class code_两数之和3 {

    public static void main(String[] args) {
        TwoSum twoSum = new TwoSum();
        twoSum.add(0);
        twoSum.add(-1);
        twoSum.add(1);
        twoSum.find(0);
    }

    static class TwoSum {

        HashMap<Integer,Integer> map= new HashMap<>();
        List<Integer> dataList = new ArrayList<>();
        /** Initialize your data structure here. */
        public TwoSum() {

        }

        /** Add the number to an internal data structure.. */
        public void add(int number) {
            Integer item = map.get(number);
            if(item==null){
                map.put(number,1);
                dataList.add(number);
            }else{
                if(item==1){
                    map.put(number,2);
                    dataList.add(number);
                }
            }
        }

        /** Find if there exists any pair of numbers which sum is equal to the value. */
        public boolean find2(int value) {
            for(Integer integer:map.keySet()){
                Integer need = value-integer;
                if(need.equals(integer)){
                    if(map.get(need) == 2){
                        return true;
                    }
                }else{
                    if(map.containsKey(need)){
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean find3(int value) {
            Set<Integer> set = new HashSet<>();
            for(Integer integer:dataList){
                if(set.contains(value-integer)){
                    return true;
                }
                set.add(integer);
            }
            return false;
        }
        public boolean find(int value) {
            Collections.sort(dataList);
            int begin = 0;
            int end = dataList.size() - 1;
            while (begin < end) {
                int one = dataList.get(begin);
                int two = dataList.get(end);
                if (one + two < value) {
                    begin = begin + 1;
                } else if (one + two > value) {
                    end = end - 1;
                } else {
                    return true;
                }
            }
            return false;
        }
    }

    /**
     * 这是个多次操作的优化
     */
    class TwoSum2 {
        private ArrayList<Integer> nums;
        private boolean isSorted;
        /** Initialize your data structure here. */
        public TwoSum2() {
            this.nums = new ArrayList<Integer>();
            this.isSorted = false;
        }

        /** Add the number to an internal data structure.. */
        public void add(int number) {
            nums.add(number);
            this.isSorted = false;
            return;
        }

        /** Find if there exists any pair of numbers which sum is equal to the value. */
        public boolean find(int value) {
            if(!isSorted) {
                Collections.sort(this.nums);
                // 官方解1错误，需要在排序后改变参数状态，避免下次再次查找时重新排序
                isSorted = true;
            }
            int i = 0, j = this.nums.size() - 1;
            while (i < j) {
                int sum = this.nums.get(i) + this.nums.get(j);
                if(value > sum ) i++;
                else if (value < sum) j--;
                else return true;
            }
            return false;
        }
    }

}
