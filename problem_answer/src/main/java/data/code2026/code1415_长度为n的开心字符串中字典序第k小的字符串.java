package data.code2026;

public class code1415_长度为n的开心字符串中字典序第k小的字符串 {
    public static void main(String[] args) {
        System.out.println(new code1415_长度为n的开心字符串中字典序第k小的字符串().getHappyString(
                1,4
        ));
    }
    public String getHappyString(int n, int k) {
        int[] stake = new int[n];
        k--;n--;
        int len = 0;
        while(n>0){
            stake[len++] = k%2;
            k = k/2;
            n--;
        }
        if(k>2){
            return "";
        }
        char before = (char) ('a'+k);
        StringBuilder sb = new StringBuilder();
        sb.append(before);
        while(len>0){
            char nextChar = getNextChar(before,stake[len-1]);
            sb.append(nextChar);
            before = nextChar;
            len--;
        }
        return sb.toString();
    }

    private char getNextChar(char before, int i) {
        return switch (before) {
            case 'a' -> i == 0 ? 'b' : 'c';
            case 'b' -> i == 0 ? 'a' : 'c';
            case 'c' -> i == 0 ? 'a' : 'b';
            default -> 'a';
        };
    }
}
