package kyssion.leetcode.num351_400;

public class code383_赎金信 {
    public static void main(String[] args) {
        System.out.println(new code383_赎金信().canConstruct(
                "a","b"
        ));
    }

    public boolean canConstruct(String ransomNote, String magazine) {
        char[] arr1 = ransomNote.toCharArray();
        char[] arr2 = magazine.toCharArray();
        int[] map1 = new int[26];
        int[] map2 = new int[26];
        for (char i : arr1) {
            map1[i - 'a']++;
        }
        for (char i : arr2) {
            map2[i - 'a']++;
        }
        for (int a = 0; a < map1.length; a++) {
            if(map1[a]>map2[a]){
                return false;
            }
        }
        return true;
    }
}
