package code_test;



public class leetcode {

    public static void main(String[] args) {
        System.out.println(new leetcode().longestPalindromeSubseq("abdde"));
    }


    public int  longestPalindromeSubseq(String s){
        int[][] dp = new int[s.length()][s.length()];
        for(int a=0;a<s.length();a++){
            for(int b=a;b>=0;b--){
                if(a==b){
                    dp[b][a]=1;
                }else{
                    if(s.charAt(a)==s.charAt(b)){
                        if(b+1!=a){
                            dp[b][a] = Math.max(Math.max(dp[b][a-1],dp[b+1][a]),2+dp[b+1][a-1]);
                        }else{
                            dp[b][a] = Math.max(Math.max(dp[b][a-1],dp[b+1][a]),2);
                        }
                    }else{
                        dp[b][a] = Math.max(dp[b][a-1],dp[b+1][a]);
                    }
                }
            }
        }
        return dp[0][s.length()-1];
    }


    int[][] dp;
    public int longestPalindromeSubseqc(String s) {
        dp = new int[s.length()+1][s.length()+1];
        char[] item = s.toCharArray();
        return getMaxLength(item,1,item.length);
    }

    private int getMaxLength(char[] item, int start, int end) {
        if(start>end){
            return 0;
        }
        if(dp[start][end]!=0){
            return dp[start][end];
        }
        if(start==end){
            dp[start][end]=1;
            return 1;
        }
        int l = start;
        int[] mapLeft = new int[255];
        dp[l][end] = 1;
        while(start<=end){
            if(mapLeft[item[start-1]]==0){
                mapLeft[item[start-1]] = start;
            }else{
                int ans = getMaxLength(item,mapLeft[item[start-1]]+1,start-1);
                dp[l][end] = Math.max(dp[l][end],ans+2);
            }
            start++;
        }
        return dp[l][end];
    }

    public int mlc(String s) {
        char[] itemAns = new char[s.length()*2+1];
        for(int a=0;a<s.length();a+=2){
            itemAns[a] = '#';
            itemAns[a+1] = s.charAt(a);
        }
        int[] length = new int[itemAns.length];
        int befCenter = 0;
        int max = 0;
        for(int a=1;a<itemAns.length;a++){
            int start = a;
            if(befCenter+length[befCenter]>=a){
                start = a+Math.min(befCenter+length[befCenter]-a,length[befCenter-length[befCenter]]);
            }
            int speed = 0;
            while(start<itemAns.length&&(2*a-start>=0)){
                if(itemAns[start]!=itemAns[2*a-start]){
                    break;
                }
                speed++;
                start++;
            }
            length[a] = speed;
            max = Math.max(max,speed);
        }
        return max;
    }
    public int trailingZeroes(int n) {
        int all = 0;
        long item = 5;
        while(item<n){
            all+= n/item;
            item*=5;
        }
        return  all;
    }

    // tuce
    boolean[][] isFind ;
    public int[][] floodFill(int[][] image, int sr, int sc, int newColor) {
        isFind = new boolean[image.length][image[0].length];
        goStart(image,sr,sc,newColor,image[sr][sc]);
        return image;
    }

    private void goStart(int[][] image, int sr, int sc, int newColor,int beforeColer) {
        if((sr>=image.length||sr<0)||sc>=image[sr].length||sc<0||isFind[sr][sc]||image[sr][sc]!=beforeColer){
            return;
        }
        image[sr][sc] = newColor;
        isFind[sr][sc] = true;
        goStart(image,sr-1,sc,newColor,beforeColer);
        goStart(image,sr+1,sc,newColor,beforeColer);
        goStart(image,sr,sc-1,newColor,beforeColer);
        goStart(image,sr,sc+1,newColor,beforeColer);
    }
}
