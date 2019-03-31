package kyssion.leetcode.util;

import java.util.List;

public class ShowUtil {
    public static <T> void showList(List<T> list){
        for (Object object:list){
            System.out.print (object.toString()+" ");
        }
        System.out.println();
    }
}
