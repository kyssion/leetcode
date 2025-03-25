package leetcode;

public class code2829 {
    public int minimumSum(int n, int k) {
        int beforeLen = k/2;
        if(n<=beforeLen){
            return (1+n)*n/2;
        }
        int beforeNum = (1+beforeLen)*beforeLen/2;
        int nextLen = (n-beforeLen);
        int nextNum = (k+k+nextLen-1)*nextLen/2;
        return beforeNum + nextNum;
    }
}
