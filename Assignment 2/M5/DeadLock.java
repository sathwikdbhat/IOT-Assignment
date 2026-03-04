public class DeadLock {
    static final Object accountA=new Object();
    static final Object accountB=new Object();
    public static void main(String[] args) {
        Thread t1=new Thread(() -> {
            synchronized (accountA){
                System.out.println("Thread 1 locked Account A");
                try {
                    Thread.sleep(2000);
                } catch (Exception e) {
                }
                synchronized (accountB) {
                    System.out.println("Thread 1 locked Account B");
                }
            }
        });
        Thread t2=new Thread(() -> {
            synchronized (accountB){
                System.out.println("Thread 2 locked Account A");
                try {
                    Thread.sleep(2000);
                } catch (Exception e) {
                }
                synchronized (accountA) {
                    System.out.println("Thread 2 locked Account B");
                }
            }
        });
        t1.start();
        t2.start();
    }
}