package kyssion.leetcode.num201_250;

import java.util.ArrayList;
import java.util.List;

public class code225_用队列实现栈 {
    class MyStack {

        private List<Integer> list;
        private int index;

        /**
         * Initialize your data structure here.
         */
        public MyStack() {
            list = new ArrayList<>();
            index = 0;
        }

        /**
         * Push element x onto stack.
         */
        public void push(int x) {
            list.add(index,x);
            index++;
        }

        /**
         * Removes the element on top of the stack and returns that element.
         */
        public int pop() {
            return list.get(--index);
        }

        /**
         * Get the top element.
         */
        public int top() {
            return list.get(index - 1);
        }

        /**
         * Returns whether the stack is empty.
         */
        public boolean empty() {
            return index == 0;
        }
    }
}



