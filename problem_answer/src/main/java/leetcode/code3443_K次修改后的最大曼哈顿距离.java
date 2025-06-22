package leetcode;

public class code3443_K次修改后的最大曼哈顿距离 {
    public int maxDistance(String s, int k) {
        char[] arr = s.toCharArray();
        int[] dr=new int[4];
        int ans = 0;
        for(int i=0;i<arr.length;i++){
            char item = arr[i];
            if(item =='N'){
                dr[0]++;
            }else if (item=='S'){
                dr[1]++;
            }else if (item=='E'){
                dr[2]++;
            }else{ //w
                dr[3]++;
            }
            ans = Math.max(ans,getAns(dr,k));
        }
        return ans;
    }

    private int getAns(int[] dr, int k) {
        int num = Math.min(dr[0],dr[1])+Math.min(dr[2],dr[3]);
        return Math.abs(dr[0]-dr[1])+Math.abs(dr[2]-dr[3])+2*(Math.min(num, k));
    }
}
