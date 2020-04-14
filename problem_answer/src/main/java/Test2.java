import java.util.concurrent.BlockingDeque;
import java.util.concurrent.LinkedBlockingDeque;

public class Test2 {
    static class Status{
        int num;
        public Status(int num){
            this.num = num;
        }
    }
    static volatile BlockingDeque<Status> blockingDeque = new LinkedBlockingDeque<>();
    public static void main(String[] args) {
        new Thread(new WorkerThread()).start();
        while (true){
            blockingDeque.add(new Status(1));
            blockingDeque.add(new Status(2));
            blockingDeque.add(new Status(3));
        }
    }
    static class WorkerThread implements Runnable {
        @Override
        public void run() {
            while (true){
                if(!blockingDeque.isEmpty()) {
                    Status status = blockingDeque.removeFirst();
                    if (status != null) {
                        System.out.println(status.num);
                    }
                }
            }
        }
    }
}
