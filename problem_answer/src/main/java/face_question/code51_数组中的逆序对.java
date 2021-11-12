package face_question;

public class code51_数组中的逆序对 {

    public static void main(String[] args) {
        System.out.println(new code51_数组中的逆序对().reversePairs(
                new int[]{
                        7,5,6,4
                }
        ));
    }

    public int reversePairs(int[] nums) {
        return getAns(nums,0,nums.length-1);
    }

    private int getAns(int[] nums, int i, int j) {
        if(i>=j){
            return 0;
        }
        int ans = 0;
        int middle = (i+j)/2;
        int left = getAns(nums,i,middle);
        int right = getAns(nums,middle+1,j);
        int[] newOne = new int[j-i+1];
        int index = 0;
        int start1=i;
        int start2 = middle+1;
        while(start1<=middle&&start2<=j){
            if(nums[start1]>nums[start2]){
                newOne[index++]= nums[start1];
                ans+= (j-start2+1);
                start1++;
            }else{
                newOne[index++]= nums[start2];
                start2++;
            }
        }
        while (start1<=middle){
            newOne[index++]= nums[start1++];
        }
        while (start2<=j){
            newOne[index++]= nums[start2++];
        }
        index=0;
        while(i<=j){
            nums[i++] = newOne[index++];
        }
        return ans+left+right;
    }
}
