package leetcode;

import java.math.BigDecimal;

public class Code65 {
    public static void main(String[] args) {

    }
    public boolean isNumber(String s) {
        try {
            Double.valueOf(s);
            return true;
        }catch (Exception e){
            return false;
        }
    }
}
