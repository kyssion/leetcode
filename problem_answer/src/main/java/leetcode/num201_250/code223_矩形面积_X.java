package leetcode.num201_250;


public class code223_矩形面积_X {
    public static void main(String[] args) {
        System.out.println(new code223_矩形面积_X().computeArea(
                -3,
                0,
                3,
                4,
                0,
                        -1,
                9,
                2
        ));
    }

    /**
     *
     * @param A
     * @param B
     * @param C
     * @param D
     * @param E
     * @param F
     * @param G
     * @param H
     * @return
     */
    public int computeArea(int A, int B, int C, int D, int E, int F, int G, int H) {
        if(A>E){
            return computeArea(E,F,G,H,A,B,C,D);
        }
        int one = (D-B)*(C-A);
        int two = (H-F)*(G-E);
        if(E>=C){
            return one+two;
        }
        int l1,l2,t1,t2;
        if(F<=B){
            if(H<=B){
                return one+two;
            }
            l1 = E;
            l2 = B;
            t2 = Math.min(H, D);
            t1 = Math.min(C,G);
        }else if(F<D){
            l1 = E;
            l2 = F;
            t2 = Math.min(H, D);
            t1 = Math.min(C,G);
        }else{
            return one+two;
        }
        return one+two-(t2-l2)*(t1-l1);
    }


    /**
     * 有一个隐含的条件就是 一个点是左下角一个点是右上角 , 本身就满足了大小关系
     * @param A
     * @param B
     * @param C
     * @param D
     * @param E
     * @param F
     * @param G
     * @param H
     * @return
     */
    public int computeArea3(int A, int B, int C, int D, int E, int F, int G, int H) {

        int lx = Math.max(A, E);
        int by = Math.max(B, F);
        int rx = Math.min(C, G);
        int ty = Math.min(D, H);

        int area1 = (C - A) * (D - B);
        int area2 = (G - E) * (H - F);

        if (E > C || F > D || G < A || H < B) {
            return area1 + area2;
        }

        return area1 + area2 - (rx - lx) * (ty - by);

    }
}
