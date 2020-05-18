package leetcode.num300_350;

import leetcode.util.ShowUtil;

public class code321_拼接最大数 {
    /**
     * [2,5,6,4,4,0]
     * [7,3,8,0,6,5,7,6,2]
     * 15
     * @param args
     */
    public static void main(String[] args) {
//        int[] ans = new code321_拼接最大数().maxNumber(
//                new int[] {
//                        2,5,6,4,4,0
//                }, new int[] {
//                        7,3,8,0,6,5,7,6,2
//                }, 15
//        );
//        int[] ans = new code321_拼接最大数().maxNumber(
//                new int[] {
//                        3,4,6,5
//                }, new int[] {
//                        9,1,2,5,8,3
//                }, 5
//        );
        int[] ans = new code321_拼接最大数().maxNumber(
                new int[] {
                        6,7
                }, new int[] {
                       6,0,4
                }, 5
        );
        ShowUtil.showArr(ans);
    }

    public int[] maxNumber3(int[] nums1, int[] nums2, int k) {
        return nums1;
    }
    /**
     * 有问题
     * @param nums1
     * @param nums2
     * @param k
     * @return
     */
    public int[] maxNumber(int[] nums1, int[] nums2, int k) {
        int[] one = new int[k];
        int[] two = new int[k];
        int[] merge = new int[k];
        int[] ans = new int[k];
        for(int a=0;a<k;a++){
            int oneLength = getArr(nums1,a,one);
            int twoLength = getArr(nums2,k-a,two);
            if(oneLength+twoLength!=k){
                continue;
            }
            merge(one,oneLength,two,twoLength,merge);
            if(arrMax(ans,merge)){
                int[] p = ans;
                ans = merge;
                merge = p;
            }
        }
        return ans;
    }

    private boolean arrMax(int[] ans, int[] merge) {
        for(int a=0;a<ans.length;a++){
            if(ans[a]==merge[a]) {
                continue;
            }
            return ans[a]<merge[a];
        }
        return false;
    }

    //这里有bug 导致思路根本上就是错误的
    public int merge(int[] one,int length1,int[] two,int length2,int[] ans){
        int start1 = 0;
        int start2 = 0;
        int l = 0;
        while(start1<length1&&start2<length2){
            if(one[start1]>two[start2]){
                ans[l++] = one[start1++];
            }else if(one[start1]<two[start2]){
                ans[l++] = two[start2++];
            }else{

            }
        }
        while(start1<length1){
            ans[l++] = one[start1++];
        }
        while(start2<length2){
            ans[l++] = two[start2++];
        }
        return l;
    }

    public int getArr (int[] item ,int k,int[] map){
        int length = 0;
        for (int a=0;a<item.length;a++){
            if(length<k){
                while(length>0&&map[length-1]<item[a]){
                    if(k-length>item.length-a-1){
                        break;
                    }
                    length--;
                }
                map[length++] = item[a];
            }
        }
        return length;
    }

}