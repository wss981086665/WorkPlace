package com.wss.thraedTest1;

public class ReentranLockDemo {

    private static ThreadDemo threadDemo;
	
	public static void main(String[] args) throws InterruptedException {
		
		threadDemo = new ThreadDemo();
		Thread thread1 = new Thread(threadDemo);
		Thread thread2 = new Thread(threadDemo);
//		Thread thread1 = new Thread(new ThreadDemo());
//		Thread thread2 = new Thread(new ThreadDemo());
		
		long preTime = System.currentTimeMillis();
		
		thread1.start();
		thread2.start();
		
		thread1.join();
		thread2.join();
		
		long lastTime = System.currentTimeMillis();
		System.out.println("numInteger:" + ThreadDemo.numInteger);
		System.out.println("”√ ±:" + (lastTime - preTime) + "ms");
		
	}

}
