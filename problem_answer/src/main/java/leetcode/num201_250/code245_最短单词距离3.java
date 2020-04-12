package leetcode.num201_250;

public class code245_最短单词距离3 {
    /**
     * 距离就是数组位置差
     * 当前的word是x 只要知道y 最靠近右侧的数据是啥就行了
     * @param words
     * @param word1
     * @param word2
     * @return
     */
    public int shortestWordDistance(String[] words, String word1, String word2) {
        int maxWord1 = -1;
        int maxWord2 = -1;
        int minLength = Integer.MAX_VALUE;
        int index = 1;
        boolean isSame = word1.equals(word2);
        if(isSame) {
            for (String item : words) {
                if(word1.equals(item)){
                    if (maxWord1 != -1) {
                        minLength = Math.min(minLength, Math.abs(index - maxWord1));
                    }
                    maxWord1 = index;
                }
                index++;
            }
            return minLength;
        }

        for (String item : words) {

            if (word1.equals(item)) {
                maxWord1 = index;
                if (maxWord2 != -1) {
                    minLength = Math.min(minLength, Math.abs(index - maxWord2));
                }
            }
            if (word2.equals(item)) {
                maxWord2 = index;
                if (maxWord1 != -1) {
                    minLength = Math.min(minLength, Math.abs(maxWord1 - maxWord2));
                }
            }
            index++;
        }
        return minLength;
    }
}
