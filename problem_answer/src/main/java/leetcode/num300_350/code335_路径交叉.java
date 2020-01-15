package leetcode.num300_350;

public class code335_路径交叉 {

    public static void main(String[] args) {
        //true
        System.out.println(new code335_路径交叉().isSelfCrossing(new int[] {
                1,1,1,1
        }));
        //false
        System.out.println(new code335_路径交叉().isSelfCrossing(new int[] {
                1,2,3,4
        }));
        //true
        System.out.println(new code335_路径交叉().isSelfCrossing(new int[] {
                2,1,1,2
        }));
        //true
        System.out.println(new code335_路径交叉().isSelfCrossing(new int[] {
                1, 1, 2, 2, 3, 1, 1
        }));
        //false
        System.out.println(new code335_路径交叉().isSelfCrossing(new int[] {
                3, 3, 3, 2, 1, 1
        }));
        //true
        System.out.println(new code335_路径交叉().isSelfCrossing(new int[] {
                1, 1, 2, 1, 1
        }));
    }

    public boolean isSelfCrossing(int[] x) {
        if (x == null || x.length <= 3) {
            return false;
        }
        int beforeStatus = 0;
        for (int a = 2; a < x.length; a++) {
            switch (beforeStatus) {
                case 0:
                    if (x[a] <= x[a - 2]) {
                        beforeStatus = 1;
                    } else {
                        beforeStatus = 2;
                    }
                    break;
                case 1:
                    if (x[a] >= x[a - 2]) {
                        return true;
                    } else {
                        beforeStatus = 3;
                    }
                    break;
                case 2:
                    if (x[a] <= x[a - 2]) {
                        beforeStatus = 4;
                    } else {
                        beforeStatus = 5;
                    }
                    break;
                case 4:
                    if (x[a] >= x[a - 2]) {
                        return true;
                    } else {
                        if (x[a - 1] == x[a - 3] && x[a] >= x[a - 2] - x[a - 4]) {
                            return true;
                        }
                        beforeStatus = 3;
                    }
                    break;
                case 5:
                    if (x[a] < x[a - 2] - x[a - 4]) {
                        beforeStatus = 6;
                    } else if (x[a] >= x[a - 2] - x[a - 4] && x[a] < x[a - 2]) {
                        beforeStatus = 7;
                    } else {
                        beforeStatus = 8;
                    }
                    break;
                case 6:
                    if (x[a] >= x[a - 2]) {
                        return true;
                    } else {
                        beforeStatus = 3;
                    }
                    break;
                case 7:
                    if (x[a] >= x[a - 2] - x[a - 4]) {
                        return true;
                    } else {
                        beforeStatus = 3;
                    }
                    break;
                case 8:
                    if (x[a] < x[a - 2] - x[a - 4]) {
                        beforeStatus = 4;
                    } else if (x[a] >= x[a - 2] - x[a - 4] && x[a] < x[a - 2]) {
                        beforeStatus = 7;
                    }else{
                        beforeStatus = 5;
                    }
                    break;
            }
        }
        return false;
    }
}