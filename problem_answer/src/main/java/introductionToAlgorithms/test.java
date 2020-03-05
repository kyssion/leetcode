package introductionToAlgorithms;

public class test {

    public static void main(String[] args) {
        System.out.println(new test().longestPalindrome("abbba"));
    }

    public String longestPalindrome(String s) {
        char[] item = new char[s.length()*2-1];
        int[] beforeLength = new int[item.length];
        for (int a=0;a<item.length;a++){
            if(a%2==0){
                item[a] = s.charAt(a/2);
            }else{
                item[a] = '#';
            }
        }
        int maxIndex = 0;
        int center = 1;
        for (int a=2;a<item.length;a++){
            int r = beforeLength[center];
            int jIndex = 2*center-a;
            int p = beforeLength[jIndex];
            if(a+beforeLength[jIndex]>=r+center){
                int lx = a-p;
                int rx = a+p;
                while(lx>=0&&rx<item.length&&item[lx]==item[rx]){
                    p++;
                    lx--;
                    rx++;
                }
            }
            beforeLength[a] = p;
            if(a+p>r+center){
                center = a;
            }
        }
        StringBuilder stringBuilder = new StringBuilder();
        for(int a = maxIndex-beforeLength[maxIndex],b = maxIndex+beforeLength[maxIndex];a<=b;a++){
            if(item[a]!='#'){
                stringBuilder.append(item[a]);
            }
        }
        return stringBuilder.toString();
    }
}
