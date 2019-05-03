package com.thread;

public class SynchronizedDemo implements Runnable {

    public static SynchronizedDemo instance = new SynchronizedDemo();
    public static int index = 0;

    public static synchronized void increase() {
        index ++;
    }

    @Override
    public void run() {
        for(int i=0; i<10000; i++){
            synchronized (instance){
                increase();
            }
        }
    }

    public static void main(String[] args) throws Exception{

        long prev = System.currentTimeMillis();

        Thread thread1 = new Thread(instance);
        Thread thread2 = new Thread(instance);
        thread1.start();
        thread2.start();
        thread1.join();
        thread2.join();
        System.out.println(index);

        long next = System.currentTimeMillis();
        System.out.println("Time : " + (next - prev) + "ms");
    }
}
