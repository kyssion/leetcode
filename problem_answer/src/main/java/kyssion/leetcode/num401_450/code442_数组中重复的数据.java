package kyssion.leetcode.num401_450;

import com.sun.org.apache.xpath.internal.operations.String;
import org.w3c.dom.ls.LSOutput;

import java.io.IOException;
import java.nio.CharBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

public class code442_数组中重复的数据 {

    public static void main(String[] args) {
        new code442_数组中重复的数据().findDuplicates(
                new  int[]{
                        1,2,2,3,4,5
                }
        );
        Readable readable = new Readable() {
            @Override
            public int read(CharBuffer charBuffer) throws IOException {
                return 0;
            }
        };
    }

    public class oooo{
        private HashMap<String,String> name = new HashMap<>();
    }

    List<Integer> item = new ArrayList<>();


    public List<Integer> findDuplicates(int[] nums) {

        System.out.println("this.master one ");

        List<Integer> listItem= new ArrayList<>();

        for (Integer integer : listItem){
            System.out.println(integer.byteValue());
        }

        for(int a=0;a<nums.length;a++){
            if(nums[a]-1<=a){
                continue;
            }
            while(nums[a]-1>a&&nums[a]!=nums[nums[a]-1]){
                exchange(nums,nums[a]-1,a);
            }
        }

        List<Integer> list = new ArrayList<>();

        for (int a=0;a<nums.length;a++){
            if(nums[a]-1!=a){
                list.add(nums[a]);
            }
        }
        return list;
    }

    private void exchange(int[] nums,int i1,int i2) {
        int a= nums[i1];
        nums[i1] = nums[i2];
        nums[i2] = a;
    }


    public void sharteItem(String ins){
        List<Integer> item = new ArrayList<>();
        item.removeAll()
    }
}
