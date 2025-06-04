package leetcode;

public class code3403_从盒子中找出字典序最大的字符串1 {
    public static void main(String[] args) {
        System.out.println(new code3403_从盒子中找出字典序最大的字符串1().answerString(
                "aann",2
        ));

    }
    // 这题还有更简单的方法， 明天想想todo
    public String answerString(String word, int numFriends) {
        if(numFriends==1){
            return word;
        }
        int[][] maxIndex = new int[word.length()][2];
        int index = 0;
        char[] chars = word.toCharArray();
        // 获取最大顶点的坐标
        for (int i = 0; i < word.length(); i++) {
            if(index==0 || chars[i] > chars[maxIndex[0][0]]) {
                maxIndex[0][0] = i;
                index=1;
                continue;
            }
            if ( chars[i] == chars[maxIndex[0][0]]){
                maxIndex[index++][0] = i;
            }
        }
        // 0,1,2,3,4,5,6
        // 处理尾节点
        for(int i=0;i<index;i++){
            int s = Math.max(numFriends-maxIndex[i][0],0);
            if(s==0){
                maxIndex[i][1] = maxIndex.length-s;
            }else{
                maxIndex[i][1] = maxIndex.length-s+1;
            }
        }
        // 比较获最大值
        String maxStr = word.substring(maxIndex[0][0],maxIndex[0][1]);
        for(int i=1;i<index;i++){
            String nowStr = word.substring(maxIndex[i][0],maxIndex[i][1]);
            if(maxStr.compareTo(nowStr)<0){
                maxStr = nowStr;
            }
        }
        return maxStr;
    }
}
