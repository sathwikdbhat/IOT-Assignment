class MyThread extends Thread {
    public void run() {
        System.out.println("Thread Class...");
    }
}
class MyRunnable implements Runnable {
    public void run() {
        System.out.println("Runnable Interface...");
    }
}

public class ThreadRun {
    public static void main(String[] args) {
        MyThread t1 = new MyThread();
        t1.start();
        MyRunnable runnable = new MyRunnable();
        Thread t2 = new Thread(runnable); // Pass the runnable to a Thread object
        t2.start();
    }
}