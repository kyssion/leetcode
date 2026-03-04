package data.code2026;

public class code227_基本计算器2 {
    public static void main(String[] args) {
        System.out.println( new code227_基本计算器2().calculate(
                "1+2+3-4+5*6+4/2/1"
        ));
    }
    public int calculate(String s) {
        s = s.replaceAll(" ", "").replaceAll("[()]", "")+"#";
        char[] c =  s.toCharArray();
        int[] sArr = new int[c.length];
        int sIndex = 0;
        // + 0 - 1 *2 /3 (4 4)
        char[] fArr = new char[c.length];
        int fIndex = 0;
        for(int i = 0; i < c.length; i++){
            if(c[i]>='0'&&c[i]<='9'){
                sArr[sIndex] =   sArr[sIndex] *10+c[i]-'0';
            }else {
                if(fIndex!=0){
                    while(fIndex>0){
                        char beforeC = fArr[fIndex-1];
                        if(getFNum(beforeC)>=getFNum(c[i])){
                            sArr[sIndex-1] = getAns(sArr[sIndex-1],sArr[sIndex],beforeC);
                            sArr[sIndex] = 0;
                            fArr[fIndex-1] = 0;
                            sIndex--;
                            fIndex--;
                        }else{
                            break;
                        }
                    }
                }
                fArr[fIndex++] = c[i];
                sIndex++;
            }
        }
        return sArr[0];

    }

    public  int getAns(int left ,int right ,char c){
        return switch (c) {
            case '+' ->left+right;
            case '-' -> left - right;
            case '*' -> left * right;
            case '/' -> left/right;
            default -> 0;
        };    }

    public int getFNum(char i){
        return switch (i) {
            case '*', '/' -> 2;
            case '+', '-' -> 1;
            case '(',')','#' -> Integer.MIN_VALUE;
            default -> 0;
        };
    }
    public int calculateV2(String s) {
        char[] c =  s.toCharArray();
        int[] sArr = new int[c.length];
        int sIndex = 0;
        // + 0 - 1 *2 /3 (4 4)
        char[] fArr = new char[c.length];
        int fIndex = 0;
        for(int i = 0;i < c.length;i++){
            if(c[i]>='0'&&c[i]<='9'){
                sArr[sIndex] =   sArr[sIndex] *10+c[i]-'0';
            }else {
                if(c[i] == '('){
                    fArr[fIndex++] = '(';
                }else {
                    if(fIndex==0){
                        fArr[fIndex++] = c[i];
                    }else{
                        char beforeC = fArr[fIndex-1];
                        int tryAddNum = sArr[sIndex];
                        if(getFNum(beforeC)>=getFNum(c[i])){
                            tryAddNum = getAns(sArr[sIndex-1],sArr[sIndex],beforeC);
                            sArr[sIndex] = 0;
                            sIndex--;
                            fIndex--;
                        }
                        sArr[sIndex] = tryAddNum;
                        fArr[fIndex++] = c[i];
                        if(c[i]==')'){
                            fIndex-=2;
                            sIndex--;
                        }
                    }
                    sIndex++;
                }
            }
        }
        if(fIndex ==0){
            return sArr[0];
        }
        return getAns(sArr[0],sArr[1],fArr[fIndex-1]);
    }

}
