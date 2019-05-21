package kyssion.leetcode.num1_50;


import java.util.HashMap;

/**
 * 罗马数字包含以下七种字符： I， V， X， L，C，D 和 M。
 * <p>
 * 字符          数值
 * I             1
 * V             5
 * X             10
 * L             50
 * C             100
 * D             500
 * M             1000
 * 例如， 罗马数字 2 写做 II ，即为两个并列的 1。12 写做 XII ，即为 X + II 。 27 写做  XXVII, 即为 XX + V + II 。
 * <p>
 * 通常情况下，罗马数字中小的数字在大的数字的右边。但也存在特例，例如 4 不写做 IIII，而是 IV。数字 1 在数字 5 的左边，所表示的数等于大数 5 减小数 1 得到的数值 4 。同样地，数字 9 表示为 IX。这个特殊的规则只适用于以下六种情况：
 * <p>
 * I 可以放在 V (5) 和 X (10) 的左边，来表示 4 和 9。
 * X 可以放在 L (50) 和 C (100) 的左边，来表示 40 和 90。
 * C 可以放在 D (500) 和 M (1000) 的左边，来表示 400 和 900。
 * 给定一个整数，将其转为罗马数字。输入确保在 1 到 3999 的范围内。
 */
public class code12_整数转罗马数字 {

    public static void main(String[] args) {
        System.out.println(new code12_整数转罗马数字().intToRoman(1994));
    }

    public static HashMap<Integer, String> luoma = new HashMap<>();

    static {
        luoma.put(1, "I");
        luoma.put(4, "IV");
        luoma.put(5, "V");
        luoma.put(9, "IX");
        luoma.put(10, "X");
        luoma.put(40, "XL");
        luoma.put(50, "L");
        luoma.put(90, "XC");
        luoma.put(100, "C");
        luoma.put(400, "CD");
        luoma.put(500, "D");
        luoma.put(900, "CM");
        luoma.put(1000, "M");
    }

    int[] item = new int[]{1, 4, 5, 9, 10, 40, 50, 90, 100, 400, 500, 900, 1000};

    public String intToRoman(int num) {
        int itemIndex = item.length - 1;
        StringBuilder stringBuilder = new StringBuilder();
        while (num > 0) {
            if(num<item[itemIndex]){
                itemIndex--;
                continue;
            }
            stringBuilder.append(luoma.get(item[itemIndex]));
            num-=item[itemIndex];
        }
        return stringBuilder.toString();
    }
}
