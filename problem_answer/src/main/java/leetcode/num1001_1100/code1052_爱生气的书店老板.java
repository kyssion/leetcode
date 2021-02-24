package leetcode.num1001_1100;

public class code1052_爱生气的书店老板 {
    public int maxSatisfied(int[] customers, int[] grumpy, int X) {
        int length = customers.length;
        int[] noS = new int[length];
        int[] hasS = new int[length];
        for(int a=0;a<length;a++){
            noS[a] = a==0?customers[a]:noS[a-1]+customers[a];
            hasS[a] = a==0?grumpy[a]==1?0:noS[0]:grumpy[a]==1?grumpy[a-1]:grumpy[a-1]+customers[a];
        }
        int max = 0;
        for(int a=0;a<customers.length;a++){
            if(a+X<=length){
                int beforeS = a==0?0:hasS[a-1];
                int endS = (a+X) == length?0:hasS[length-1]-hasS[a+X-1];
                int z = (noS[a+X-1]-(a==0?0:noS[a-1]));
                max = Math.max(max,beforeS+endS+z);
            }else{
                int beforeS = a==0?0:hasS[a-1];
                int z = (noS[length-1]-(a==0?0:noS[a-1]));
                max = Math.max(max,z+beforeS);
            }
        }
        return max;
    }
}
