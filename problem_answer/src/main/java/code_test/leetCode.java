package code_test;

public class leetCode {

    public static void main(String[] args) {
        long start = System.nanoTime();
        int num = 100000000;
        int[] arr;
        System.out.println(System.nanoTime()-start);
    }

    private static void bubbleSort(int[] arr) {
        for (int a=0;a<arr.length;a++){
            for (int b=0;b<arr.length-a-1;b++){
                int temp = arr[a];
                arr[a] = arr[a+1];
                arr[a+1] = temp;
            }
        }
    }
}
