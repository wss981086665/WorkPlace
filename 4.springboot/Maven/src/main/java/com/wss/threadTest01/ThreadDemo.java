package com.wss.threadTest01;

public class ThreadDemo implements Runnable {

	static Integer numInteger = 0;
	
	private static synchronized void add() {
		numInteger++ ;
	}
	
	@Override
	public void run() {
		
		for(int i=0; i<5000000; i++) {
			add();
		}
		
	}
	
}
