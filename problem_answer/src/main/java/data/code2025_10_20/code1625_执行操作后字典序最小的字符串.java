package data.code2025_10_20;


public class code1625_执行操作后字典序最小的字符串 {
    public static void main(String[] args) {
        System.out.println(new code1625_执行操作后字典序最小的字符串().findLexSmallestStringV2("74",5,1));
    }

    // 循环暴力 ， 4层 todo
    public String findLexSmallestStringV2(String s, int a, int b) {
        boolean[] visited = new boolean[s.length()];
        int n = s.length();
        String min = s;
        int kLimit=b%2==0?0:9;
        char[] sArr = s.toCharArray();
        for (int i = 0;!visited[i];i=(i+n-b)%n){
            visited[i] = true;
            char[] item = new char[s.length()];
           for(int x=0;x<=kLimit;x++){
               for(int y = 0;y<=9;y++){
                   int charIndex = 0;
                   for(int startIndex = i,z=0;z<n;startIndex = (startIndex+1)%n,z++){
                       if(startIndex%2==0){
                           item[charIndex++] = (char)('0'+(sArr[startIndex]-'0'+x*a)%10);
                       }else{
                           item[charIndex++] = (char)('0'+(sArr[startIndex]-'0'+y*a)%10);
                       }
                   }
                   String newStr = new String(item);
                   if(newStr.compareTo(min)<0){
                       min = newStr;
                   }
               }
           }
        }
        return min;
    }


    public String findLexSmallestString(String s, int a, int b) {
        int[][] numMap = new int[10][s.length()];
        String minString = s;
        for(int i = 0; i < s.length(); i++){
            numMap[0][i] = s.charAt(i) - '0';
        }
        int oIndex = 1;
        int jIndex = 1;
        int startIndex = 0;
        String newStr = "";
        do{
            if(startIndex%2==0){
                jIndex = fillJshu(numMap,1,a,jIndex,s);
                newStr = getStr(startIndex,oIndex,jIndex,numMap,s.length());
            }else{
                oIndex = fillJshu(numMap,0,a,oIndex,s);
                newStr = getStr(startIndex,oIndex,jIndex,numMap,s.length());
            }
            if(newStr.compareTo(minString)<0){
                minString = newStr;
            }
            startIndex = (startIndex+s.length()-b)%s.length();
        }while(startIndex != 0);
        newStr = getStr(0,oIndex,jIndex,numMap,s.length());
        if(newStr.compareTo(minString)<0){
           return newStr;
        }
        return minString;
    }

    private String getStr(int startIndex, int oIndex, int jIndex, int[][] numMap,int length) {
        StringBuffer sb = new StringBuffer();
        int minOIndex = 0;
        int oStartIndex = startIndex%2==0?startIndex:(startIndex+1)%length;
        for(int i = 0;i<oIndex;i++){
            if(numMap[i][oStartIndex]<numMap[minOIndex][oStartIndex]){
                minOIndex = i;
            }
        }
        int minJIndex = 0;
        int jStartIndex = startIndex%2==0?(startIndex+1)%length:startIndex;
        for(int i = 0;i<jIndex;i++){
            if(numMap[i][jStartIndex]<numMap[minJIndex][jStartIndex]){
                minJIndex = i;
            }
        }
        for(int i = startIndex,j = 0;j< length;j++,i++){
            int iii = i% length;
            if(iii%2==0){
                sb.append(numMap[minOIndex][iii]);
            }else{
                sb.append(numMap[minJIndex][iii]);
            }
        }
        return sb.toString();
    }

    private int fillJshu(int[][] numMap, int startIndex, int a, int index,String s) {
        if(index!=1){
            return index;
        }
        char[] charArr = s.toCharArray();
        int step = a;
        do {
            for (int i = startIndex; i < s.length(); i += 2) {
                numMap[index][i] = (charArr[i] - '0' + step) % 10;
            }
            index++;
            step = step + a;
        } while (numMap[index - 1][startIndex] != numMap[0][startIndex]&&index<10);
        return index;
    }
}
