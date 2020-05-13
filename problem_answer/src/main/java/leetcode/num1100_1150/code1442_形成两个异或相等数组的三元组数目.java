package leetcode.num1100_1150;

public class code1442_形成两个异或相等数组的三元组数目 {

    public static void main(String[] args) {
        System.out.println(new code1442_形成两个异或相等数组的三元组数目().countTriplets(
                new int[]{
                        7,11,12,9,5,2,7,17,22
                }
        ));
    }

    public int countTriplets(int[] arr) {
        int[] info = new int[arr.length];
        for (int a=0;a<arr.length;a++){
            if(a==0){
                info[a] = arr[a];
            }else{
                info[a] = info[a-1]^arr[a];
            }
        }
        int ans = 0;
        for(int i=0;i<arr.length;i++){
            for(int j = i+1;j<arr.length;j++){
                int one = i == 0 ? info[j-1]: info[i-1]^info[j-1];
                for(int k = j;k<arr.length;k++){
                    int two = info[k]^info[j-1];
                    if(one == two){
                        ans++;
                    }
                }
            }
        }
        return ans;
    }

    //还能这么想 ---> 如果 一个数组两遍相同 ,  那么之前整体异或就是0
    public int countTriplets2(int[] arr) {
        int n = arr.length;
        int ans = 0;
        for(int i = 0; i < n; i++) {
            int start = arr[i];
            for(int j = i+1; j < n; j++) {
                start ^= arr[j];
                if(start == 0) {
                    ans += j - i;
                }
            }
        }
        return ans;
    }
}
