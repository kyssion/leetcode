package kyssion.leetcode.util;

import java.util.List;

public class ShowUtil {
    public static <T> void showList(List<T> list){
        for (Object object:list){
            System.out.print (object.toString()+" ");
        }
        System.out.println();
    }

    public static <T> void showArrObj(T[] ttt){
        for (T t : ttt){
            System.out.print(" "+ t);
        }
        System.out.println();
    }
    public static void showArr(int[] ttt){
        for (int a : ttt){
            System.out.print(a+" ");
        }
        System.out.println();
    }
    public static void showArrarr(int[][] ttt){
        for (int[] t : ttt){
            showArr(t);
        }
        System.out.println();
    }
}
