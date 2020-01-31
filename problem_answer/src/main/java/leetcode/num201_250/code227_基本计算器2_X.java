package leetcode.num201_250;

public class code227_基本计算器2_X {

    public static void main(String[] args) {
        System.out.println(new code227_基本计算器2_X().calculate("43+43/5/3/2*123-44+54*3/4"));
    }

    public int calculate(String s) {
        char[] itemBuild = s.toCharArray();
        int[] num = new int[s.length()];
        char[] type = new char[s.length()];
        int nI = 0;
        int tI = 0;
        for (int a = 0; a < itemBuild.length; a++) {
            if (itemBuild[a] == ' ') {
                continue;
            }
            if (itemBuild[a] >= '0' && itemBuild[a] <= '9') {
                int all = 0;
                int b = a;
                for (int speed = 1; b < itemBuild.length; b++) {
                    if (itemBuild[b] >= '0' && itemBuild[b] <= '9') {
                        all = all * speed + (itemBuild[b] - '0');
                        speed = 10;
                    } else {
                        break;
                    }
                }
                a = b-1;
                num[nI++] = all;
            } else {
                if (tI == 0) {
                    type[tI++] = itemBuild[a];
                } else {
                    int now = 0;
                    switch (itemBuild[a]) {
                        case '+':
                        case '-':
                            now = getSun(num[nI - 2], num[nI - 1], type[tI - 1]);
                            tI--;
                            nI--;
                            num[nI - 1] = now;
                            break;
                        default:
                            if (type[tI - 1] == '+' || type[tI - 1] == '-') {
                                break;
                            }
                            now = getSun(num[nI - 2], num[nI - 1], type[tI - 1]);
                            tI--;
                            nI--;
                            num[nI - 1] = now;
                            break;
                    }
                    type[tI++] = itemBuild[a];
                }
            }
        }
        while (tI != 0 && nI != 1) {
            int item = getSun(num[nI - 2], num[nI - 1], type[tI - 1]);
            tI--;
            nI--;
            num[nI - 1] = item;
        }
        return num[0];
    }

    int getSun(int one, int two, char type) {
        switch (type) {
            case '+':
                return one + two;
            case '-':
                return one - two;
            case '*':
                return one * two;
            case '/':
                return one / two;
        }
        return 0;
    }
}
