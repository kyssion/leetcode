public class Test {

    public static volatile Integer key= 0;

    public static void main(String[] args) {
        key = 0;
        new Thread(new ThreadOne()).start();
        new Thread(new ThreadTwo()).start();
        new Thread(new ThreadThree()).start();
    }

    static class ThreadOne implements Runnable {
        @Override
        public void run() {
            do{
                if(key==0){
                    System.out.println(1);
                    key=1;
                }
            }while (true);
        }
    }

    static class ThreadTwo implements Runnable {

        @Override
        public void run() {
            do{
                if(key==1){
                    System.out.println(2);
                    key=2;
                }
            }while (true);
        }
    }

    static class ThreadThree implements Runnable{

        @Override
        public void run() {
            do{
                if(key==2){
                    System.out.println(3);
                    key=0;
                }
            }while (true);
        }
    }
}
