package leetcode.num351_400;

public class code351_安卓的手势解锁 {

    public static void main(String[] args) {
        for(int a=0;a<Integer.MAX_VALUE;a++) {
            System.out.println(new code351_安卓的手势解锁().numberOfPatterns(4, 9));
        }
//        System.out.println(new code351_安卓的手势解锁.Solution().numberOfPatterns(3,3));
    }

    public int numberOfPatterns(int m, int n){
        boolean[] use = new boolean[9];
        int all = 0;
        for(int a=m;a<=n;a++){
            all+=getNum(a,use);
            for(int b=0;b<9;b++){
                use[b] = false;
            }
        }
        return all;
    }

    private int getNum(int len,boolean[] use) {
        if(len==0){
            return 1;
        }
        int all = 0;
        for(int a=0;a<9;a++){
            if(!use[a]){
                use[a] = true;
                all+=getNumWithBefore(a,len-1,use);
                use[a] = false;
            }
        }
        return all;
    }

    private int getNumWithBefore(int before, int len, boolean[] use) {
        if(len==0){
            return 1;
        }
        int all = 0;
        for(int a=0;a<9;a++){
            if(!use[a]&&canjoin(a,before,use)){
                use[a] = true;
                all+= getNumWithBefore(a,len-1,use);
                use[a] = false;
            }
        }
        return all;
    }
    /**
     * 0 1 2
     * 3 4 5
     * 6 7 8
     * @param now
     * @param before
     * @return
     */
    private boolean canjoin(int now, int before,boolean[] use) {
        switch (now){
            case 0:
                return !(before==2&&!use[1]||before==8&&!use[4]||before==6&&!use[3]);
            case 1:
                return !(before==7&&!use[4]);
            case 2:
                return !(before==0&&!use[1]||before==6&&!use[4]||before==8&&!use[5]);
            case 3:
                return !(before==5&&!use[4]);
            case 4:
                return true;
            case 5:
                return !(before==3&&!use[4]);
            case 6:
                return !(before==0&&!use[3]||before==2&&!use[4]||before==8&&!use[7]);
            case 7:
                return !(before==1&&!use[4]);
            case 8:
                return !(before==2&&!use[5]||before==0&&!use[4]||before==6&&!use[7]);
        }
        return false;
    }

//    private boolean canjoin(int now, int before) {
//        switch (now){
//            case 0:
//                return before==1||before==4||before==3||before==5||before==7;
//            case 1:
//                return before==0||before==3||before==4||before==5||before==2||before==6||before==8;
//            case 2:
//                return before==1||before==4||before==5||before==3||before==7;
//            case 3:
//                return before==0||before==1||before==4||before==7||before==6||before==2||before==8;
//            case 4:
//                return before==0||before==1||before==2||before==3||before==5||before==6||before==7||before==8;
//            case 5:
//                return before==2||before==1||before==4||before==7||before==8||before==0||before==6;
//            case 6:
//                return before==3||before==4||before==7||before==1||before==5;
//            case 7:
//                return before==6||before==3||before==4||before==5||before==8||before==0||before==2;
//            case 8:
//                return before==5||before==4||before==7||before==1||before==3;
//        }
//        return false;
//    }
    public static class Solution {

        private boolean used[] = new boolean[9];

        public int numberOfPatterns(int m, int n) {
            int res = 0;
            for (int len = m; len <= n; len++) {
                res += calcPatterns(-1, len,"");
                for (int i = 0; i < 9; i++) {
                    used[i] = false;
                }
            }
            return res;
        }

        private boolean isValid(int index, int last) {
            if (used[index])
                return false;
            // first digit of the pattern
            if (last == -1)
                return true;
            // knight moves or adjacent cells (in a row or in a column)
            if ((index + last) % 2 == 1)
                return true;
            // indexes are at both end of the diagonals for example 0,0, and 8,8
            int mid = (index + last)/2;
            if (mid == 4)
                return used[mid];
            // adjacent cells on diagonal  - for example 0,0 and 1,0 or 2,0 and //1,1
            if ((index%3 != last%3) && (index/3 != last/3)) {
                return true;
            }
            // all other cells which are not adjacent
            return used[mid];
        }

        private int calcPatterns(int last, int len,String before) {
            if (len == 0) {
                System.out.println(before);
                return 1;
            }
            int sum = 0;
            for (int i = 0; i < 9; i++) {
                if (isValid(i, last)) {
                    used[i] = true;
                    sum += calcPatterns(i, len - 1,before+i);
                    used[i] = false;
                }
            }
            return sum;
        }
    }

}
