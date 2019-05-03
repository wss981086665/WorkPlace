package com.thread;

import java.util.Date;
import java.util.concurrent.locks.ReentrantLock;

public class ReentrantLockDemo implements Runnable{

    public static ReentrantLock lock = new ReentrantLock();
    public static int index = 0;

    @Override
    public void run() {
        for(int i=0; i<10000; i++){
             lock.lock();
             index ++;
             lock.unlock();
        }
    }

    public static void main(String[] args) throws Exception{

        long prev = System.currentTimeMillis();

        ReentrantLockDemo instance = new ReentrantLockDemo();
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
