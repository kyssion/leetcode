package kyssion.leetcode.num251_300;

import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedList;

public class code284_顶端迭代器 {
    class PeekingIterator implements Iterator<Integer> {

        private Iterator<Integer> iterator;
        private Integer item;

        public PeekingIterator(Iterator<Integer> iterator) {
            // initialize any member here.
            this.iterator = iterator;
            item = null;
        }

        // Returns the next element in the iteration without advancing the iterator.
        public Integer peek() {
            if (item == null) {
                item = this.iterator.next();
                return item;
            } else {
                return item;
            }
        }

        // hasNext() and next() should behave the same as in the Iterator interface.
        // Override them if needed.
        @Override
        public Integer next() {
            if (item == null) {
                return iterator.next();
            } else {
                int a = item;
                item = null;
                return a;
            }
        }

        @Override
        public boolean hasNext() {
            return !(this.item == null) || iterator.hasNext();
        }
    }
}
