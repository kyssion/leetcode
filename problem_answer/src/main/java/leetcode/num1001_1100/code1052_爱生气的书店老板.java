package leetcode.num1001_1100;

public class code1052_爱生气的书店老板 {

    public static void main(String[] args) {
        System.out.println(new code1052_爱生气的书店老板().maxSatisfied(
               new int[] {1,0,1,2,1,1,7,5},
new int[]{0,1,0,1,0,1,0,1},
        3
        ));
    }

    public int maxSatisfied(int[] customers, int[] grumpy, int X) {
        int max = 0,length=customers.length;
        for(int a=0;a<length;a++){
            max += grumpy[a]==0?customers[a]:0;
        }
        if(X==0){
            return max;
        }

        int newMax  = max;
        for(int a=0;a<length;a++){
            if(a<X){
                newMax+=(grumpy[a]==1)?customers[a]:0;
            }else{
                if(grumpy[a]==1){
                    newMax+=customers[a];
                }
                if(grumpy[a-X]==1){
                    newMax-=customers[a-X];
                }
            }
            max = Math.max(newMax,max);
        }
        return max;
    }

    //?? 复杂度有点慢
    public int maxSatisfied2(int[] customers, int[] grumpy, int X) {
        int length = customers.length;
        int[] noS = new int[length];
        int[] hasS = new int[length];
        for (int a=0;a<length;a++){
            if(a==0){
                noS[a] = customers[a];
                hasS[a] = grumpy[a]==1?0:customers[a];
            }else{
                noS[a] = noS[a-1]+customers[a];
                hasS[a] = grumpy[a]==1?hasS[a-1]:hasS[a-1]+customers[a];
            }
            customers[a] = grumpy[a]==0?customers[a]:0;
        }
        int max=0;
        for(int a=0;a<length;a++){
            int before = a==0?0:hasS[a-1];
            int z =X==0?customers[a]:getZ(noS,a,X);
            int end = a+X>=length?0:hasS[length-1]-hasS[a+X-1];
            max = Math.max(before+z+end,max);
        }
        return max;
    }

    private int getZ(int[] noS, int a, int x) {
        if(a==0){
            if(a+x-1>=noS.length){
                return noS[noS.length-1];
            }else{
                return noS[a+x-1];
            }
        }else{
            if(a+x-1>=noS.length){
                return noS[noS.length-1]-noS[a-1];
            }else{
                return noS[a+x-1] - noS[a-1];
            }
        }
    }
}
