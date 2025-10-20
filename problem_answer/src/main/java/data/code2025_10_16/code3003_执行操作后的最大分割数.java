package data.code2025_10_16;

public class code3003_执行操作后的最大分割数 {
    public static void main(String[] args) {
        System.out.println(new code3003_执行操作后的最大分割数().maxPartitionsAfterOperations(
                "aabcacc",2
        ));
    }



    // 每次都能修改
    public int maxPartitionsAfterOperations(String s, int k) {
        int ans = 0;
        while(!s.isEmpty()){
            s = getNextString(s,k);
            ans++;
        }
        return ans;
    }

    private String getNextString(String s, int k) {
        char[] charArr = s.toCharArray();
        int[] charMap  = new int[26];
        int diffNum = 0;
        int index = 0;
        for(int i = 0; i < charArr.length; i++){
            int charIndex = charArr[i] - 'a';
            index = i;
            if(charMap[charIndex]==0){
                diffNum++;
                charMap[charIndex]++;
                if(diffNum==k){
                    while(index+1<s.length()&&charArr[index]==charArr[index+1]){
                        charMap[charIndex]++;
                        index++;
                    }
                    break;
                }
                continue;
            }
            charMap[charIndex]++;
        }
        if(diffNum<k){
            return "";
        }

        while(index>0){
            int charIndex = charArr[index] - 'a';
            charMap[charIndex]--;
            if(charMap[charIndex]==0){
                diffNum--;
            }
            // 校验一下前面的数据是否可以通过替换满足要求
            if(diffNum==k){
                index--;
            }else{
                if(index>diffNum){
                    boolean hasChange = false;
                    int charNext = charArr[index]-'a';
                    for(int i = 0;i<26;i++){
                        if (charMap[i] == 0 && i != charNext) {
                            hasChange = true;
                            break;
                        }
                    }
                    if(hasChange){
                        index--;
                        continue;
                    }
                    break;
                }else{
                    break;
                }
            }
        }
        return s.substring(index+1);
    }
}
