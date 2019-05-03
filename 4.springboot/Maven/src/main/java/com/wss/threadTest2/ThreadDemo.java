package com.wss.threadTest2;

import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.Semaphore;

public class ThreadDemo implements Runnable {

	final Semaphore semp = new Semaphore(5);
	static Integer numInteger = 0;
	
	private void add() {
		try {
			semp.acquire();
			numInteger++ ;
		} catch (Exception e) {
			
		} finally {
			semp.release();
		}
	}
	
	@Override
	public void run() {
		
		for(int i=0; i<5000000; i++) {
			add();
		}
		
	}
	
}
