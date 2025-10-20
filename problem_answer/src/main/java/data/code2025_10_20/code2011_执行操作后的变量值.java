package data.code2025_10_20;

public class code2011_执行操作后的变量值 {
    public int finalValueAfterOperations(String[] operations) {
        int x =0;
        for(int i = 0;i<operations.length;i++){
            if(operations[i].equals("--x")||operations[i].equals("x--")){
                x--;
            }else{
                x++;
            }
        }
        return x;
    }
}
