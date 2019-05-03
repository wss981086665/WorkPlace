package com.wss.thraedTest1;

import java.util.concurrent.locks.ReentrantLock;

public class ThreadDemo implements Runnable {

	private ReentrantLock lock = new ReentrantLock();
	static Integer numInteger = 0;
	
	private void add() {
		while(true) {
			if(lock.tryLock()) {
				try {
					numInteger++ ;
				} catch (Exception e) {
					
				} finally {
					if(lock.isHeldByCurrentThread()){
						lock.unlock();
						return;
					}
				}
			}
		}
	}
	
	@Override
	public void run() {
		
		for(int i=0; i<5000000; i++) {
			add();
		}
		
	}

}
