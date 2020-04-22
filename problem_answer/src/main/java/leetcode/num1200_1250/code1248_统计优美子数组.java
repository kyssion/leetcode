package leetcode.num1200_1250;

public class code1248_统计优美子数组 {

    //注意连续这个关键点
    public static void main(String[] args) {
        System.out.println(12&1);
        System.out.println(new code1248_统计优美子数组().numberOfSubarrays2(
                new int[]{
                        2,4,6,1,1
                },2
        ));
    }

    public int numberOfSubarrays(int[] nums, int k) {
        if(k==0){
            return (nums.length-1)*nums.length/2;
        }
        int all = 0;
        int find = 0;
        int before2 = 0;
        int start = -1;
        for (int a=0;a<nums.length;a++){
            if(nums[a]%2==0){
                before2++;
            }else{
                if(find==k){
                    start++;
                    int b = 0;
                    while(start<a&&(nums[start]&1)==0){
                        start++;
                        b++;
                    }
                    all+= (b+1)*(before2+1);
                }else{
                    find++;
                }
                before2=0;
            }
        }
        if(find>=k) {
            start++;
            int b = 0;
            while (start < nums.length && (nums[start]&1)==0) {
                start++;
                b++;
            }
            all += (b + 1) * (before2 + 1);
        }
        return all;
    }

    public int numberOfSubarrays2(int[] nums, int k) {
        int count = 0;
        int[] item = new int[nums.length];
        int index = 0;
        int find = 0;
        for (int a=0;a<nums.length;a++){
            if((nums[a]&1)==0){
                index++;
            }else{
                item[find] = index+1;
                find++;
                index=0;
            }
            if(find>=k){
                count+= item[find-k];
            }
        }
        return count;
    }

    public int numberOfSubarrays3(int[] nums, int k) {
        int count = 0;
        int[] item = new int[nums.length];
        int find = 0;
        for (int a=0;a<nums.length;a++){
            item[find]++;
            if((nums[a]&1)==1){
                find++;
            }
            if(find>=k){
                count+= item[find-k];
            }
        }
        return count;
    }
}
