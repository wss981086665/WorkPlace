package com.wss.TEST;

import java.util.concurrent.locks.ReentrantLock;

public class ThreadDemo {

	static Integer numInteger = 0;
	
	private void add() {
		numInteger++ ;
	}

	public void runit() {
		
		for(int i=0; i<5000000; i++) {
			add();
		}
		
	}
	
}
