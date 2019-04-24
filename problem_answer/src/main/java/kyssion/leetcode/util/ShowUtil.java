package kyssion.leetcode.util;

import java.util.List;

public class ShowUtil {
    public static <T> void showList(List<T> list){
        for (Object object:list){
            System.out.print (object.toString()+" ");
        }
        System.out.println();
    }

    public static <T> void showArr(T[] ttt){
        for (T t : ttt){
            System.out.print(" "+ t);
        }
        System.out.println();
    }
    public static <T> void showArr(int[] ttt){
        for (int t : ttt){
            System.out.print(" "+ t);
        }
        System.out.println();
    }
}
