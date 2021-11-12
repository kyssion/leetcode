package face_question;

public class code16_11_跳水坂 {
    public int[] divingBoard_other(int shorter, int longer, int k) {
        if(k==0){
            return new int[0];
        }
        int min = shorter*k;
        int max = longer*k;
        int[] ans = new int[max-min+1];
        for (int a=0;a<ans.length;a++){
            ans[a] = min++;
        }
        return ans;
    }


    public int[] divingBoard(int shorter, int longer, int k) {
        if(k==0){
            return new int[0];
        }
        if(shorter==longer){
            return new int[]{shorter*k};
        }
        int[] ans = new int[k+1];
        int start = shorter*k;
        for(int a=0;a<=k;a++){
            ans[a] = start;
            start = start-shorter+longer;
        }
        return ans;
    }
}
