package com.wss.threadTest3;

import java.util.ArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.ForkJoinTask;
import java.util.concurrent.RecursiveTask;

import javax.xml.stream.events.StartDocument;

public class RecursiveTaskDemo extends RecursiveTask<Long> {
	
	private static final int THRESHOLD = 100000;    //��󳤶�
	private long start;
	private long end;

	public RecursiveTaskDemo(long start, long end) {
		this.start = start;
		this.end = end;
	}

	public Long compute() {
		long sum = 0;
		boolean canCompute = (end - start) < THRESHOLD;
		if(canCompute) {
			for(long i=start; i<=end; i++) {
				sum += 1;
			}
		} else {
			long step = (start + end)/100;
			ArrayList<RecursiveTaskDemo> subTasks = new ArrayList<RecursiveTaskDemo>();
			long pos = start;
			for(int i=0; i<1000; i++) {
				long lastOne = pos + step; 
				if(lastOne > end) lastOne = end;
				RecursiveTaskDemo subTask = new RecursiveTaskDemo(pos, lastOne);
				pos += step + 1;
				subTasks.add(subTask);
				subTask.fork();
			}
			for(RecursiveTaskDemo t : subTasks) {
				sum += t.join();
			}
		}
		return sum;
	}

	public static void main(String[] args) {

		long preTime = System.currentTimeMillis();

		ForkJoinPool forkJoinPool = new ForkJoinPool();
		RecursiveTaskDemo task = new RecursiveTaskDemo(1, 5000000);

		ForkJoinTask<Long> result1 = forkJoinPool.submit(task);
        ForkJoinTask<Long> result2 = forkJoinPool.submit(task);

		try {
			long res1 = result1.get();
            long res2 = result2.get();
			System.out.println("sum=" + (res1 + res2));

            long lastTime = System.currentTimeMillis();
            System.out.println("All time:" + (lastTime - preTime) + "ms");
		} catch (InterruptedException e) {
			e.printStackTrace();
		} catch (ExecutionException e) {
			e.printStackTrace();
		}

	}

}
