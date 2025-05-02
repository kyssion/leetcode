package leetcode;

public class code838_推多米诺 {
    public static void main(String[] args) {
        System.out.println(new code838_推多米诺().pushDominoes(".L.R...LR..L.."));
    }
    // 0 1 2 3 4 5 6
    public String pushDominoes(String dominoes) {
        char[] dominoesArr = dominoes.toCharArray();
        int index = 0;
        char[] ans = new char[dominoesArr.length];
        while(index<dominoesArr.length){
            if(dominoesArr[index]=='.'){
                int left = index;
                while(index<dominoesArr.length&&dominoesArr[index]=='.'){
                    ans[index] = '.';
                    index++;
                }
                char leftChar = left==0?'L':dominoesArr[left-1];
                char rightChar = index>=dominoesArr.length?'R':dominoesArr[index];
                if(leftChar == 'R' && rightChar=='L'){
                    int right = index-1;
                    while(left<right){
                        ans[left++] = 'R';
                        ans[right--] = 'L';
                    }
                }else if (leftChar=='R'){
                    while(left<index){
                        ans[left++] = 'R';
                    }
                }else if(rightChar=='L'){
                    int right = index-1;
                    while(right>=left){
                        ans[right--] = 'L';
                    }
                }else{
                    continue;
                }
            }else{
                ans[index] = dominoesArr[index];
                index++;
            }
        }
        return new String(ans);
    }
}
