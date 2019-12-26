package leetcode.num1100_1150;

public class code1108_ip地址无变化 {
    public String defangIPaddr(String address) {
        return address.replaceAll("\\.","[.]");
    }
}
