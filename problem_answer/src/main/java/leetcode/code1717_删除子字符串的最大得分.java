package leetcode;

public class code1717_删除子字符串的最大得分 {
    public static void main(String[] args) {
    }
    char[] stack=new char[20000];
    class Solution {
        public int maximumGain(String s, int x, int y) {
            char[] item = s.toCharArray();
            char[] stack = new char[item.length];
            int left = 0;
            int right=0;
            int ans = 0;
            int index = 0;
            int aNum = 0;
            int bNum =0;
            while(index<=item.length){
                if(index==item.length||item[index]!='a'&&item[index]!='b'){
                    ans = ans + Math.min(x,y)*Math.min(aNum,bNum);
                    left=0;
                    right=0;
                }else{
                    stack[right++] = item[index];
                    if(item[index]=='a'){
                        aNum++;
                    }else{
                        bNum++;
                    }
                    if(right-left>=2){
                        if(x>y&&stack[right-2]=='a'&&stack[right-1]=='b'){
                            ans = ans+x;
                            right=right-2;
                            aNum--;
                            bNum--;
                        }else if(y>x&&stack[right-2]=='b'&&stack[right-1]=='a'){
                            ans = ans+y;right=right-2;
                            aNum--;
                            bNum--;
                        }else{
                            if(x==y && stack[right-2]!=stack[right-1]){
                                ans = ans +y;right=right-2;
                                aNum--;
                                bNum--;
                            }
                        }
                    }
                }
                index++;
            }

            return ans;
        }
    }
}
