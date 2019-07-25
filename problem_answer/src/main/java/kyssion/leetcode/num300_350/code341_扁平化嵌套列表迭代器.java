package kyssion.leetcode.num300_350;

public class code341_扁平化嵌套列表迭代器 {
//    public class NestedIterator implements Iterator<Integer> {
//
//        private List<Integer> list = new ArrayList<>();
//        private int index = 0;
//
//        public NestedIterator(List<NestedInteger> nestedList) {
//            init(nestedList);
//        }
//
//        private void init(List<NestedInteger> nestedList) {
//            for (NestedInteger n : nestedList) {
//                if(n.isInteger()) {
//                    list.add(n.getInteger());
//                }else {
//                    init(n.getList());
//                }
//            }
//        }
//
//
//        @Override
//        public Integer next() {
//            return list.get(index++);
//        }
//
//        @Override
//        public boolean hasNext() {
//            return index < list.size();
//        }
//    }
}
