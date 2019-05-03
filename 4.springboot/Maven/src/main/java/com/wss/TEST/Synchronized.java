package com.wss.TEST;

public class Synchronized {
	
	private static ThreadDemo threadDemo;

	public static void main(String[] args) throws InterruptedException {

		ThreadDemo demo1 = new ThreadDemo();
		ThreadDemo demo2 = new ThreadDemo();
		
		long preTime = System.currentTimeMillis();

		demo1.runit();
		demo2.runit();
		
		long lastTime = System.currentTimeMillis();
		System.out.println("numInteger:" + ThreadDemo.numInteger);
		System.out.println("”√ ±:" + (lastTime - preTime) + "ms");
		
	}
}
