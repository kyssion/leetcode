package leetcode.num851_900;

public class code855_考场就座 {
    class ExamRoom{
        public static int LEN = 0;
        public Node header;
        class Node {
            Node  right;
            int val;
        }

        public ExamRoom(int n) {
            LEN = n;
            header = new Node();
        }

        public int seat() {
            if (header.right==null) {
                header.right = new Node();
                header.right.val = 0;
                return 0;
            }
            Node temp = header.right;
            int indexNow =0;
            int maxNum = -1;
            if (temp.val != 0){
                maxNum = temp.val;
            }
            while(true){
                Node rightItem = temp.right;
                if(rightItem==null){
                    if (temp.val != LEN-1){
                        int nowMax = LEN-temp.val-1;
                        if(nowMax>maxNum){
                            indexNow = LEN-1;
                            maxNum = nowMax;
                        }
                    }
                    break;
                }
                int speed = (rightItem.val-temp.val)/2;
                if(speed>0&&speed>maxNum){
                    indexNow = temp.val+speed;
                    maxNum = speed;
                }
                temp = temp.right;
            }
            temp = header.right;
            while(temp.right!=null && temp.right.val<indexNow){
                temp = temp.right;
            }
            Node newNode = new Node();
            newNode.val = indexNow;
            newNode.right = temp.right;
            temp.right = newNode;
            return newNode.val;
        }

        public void leave(int p) {
            Node temp = header.right;
            Node before = header;
            while(temp!=null&&temp.val!=p) {
                temp = temp.right;
                before = before.right;
            }
            if (temp!=null) {
                before.right = temp.right;
            }
        }
    }
}
