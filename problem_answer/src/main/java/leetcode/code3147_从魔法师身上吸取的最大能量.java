package leetcode;

public class code3147_从魔法师身上吸取的最大能量 {
    public static void main(String[] args) {
        System.out.println(new code3147_从魔法师身上吸取的最大能量().maximumEnergy(
                new int[]{-8,10,-10},1
        ));
    }
    public int maximumEnergy(int[] energy, int k) {
        for(int i=k;i<energy.length;i++){
            energy[i] = Math.max(energy[i],energy[i-k]+energy[i]);
        }
        int ans = Integer.MIN_VALUE;
        for(int i=energy.length-1,j=0;i>=0&&j<k;i--,j++){
            ans = Math.max(ans,energy[i]);
        }
        return ans;
    }
}
