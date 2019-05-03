package Snake3;

import java.awt.Color;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class Yard extends Frame {
	PaintThread paintThread = new PaintThread();
	private boolean gameOver = false;             //游戏是否结束
	private Font fontGameOver = new Font("宋体", Font.BOLD, 50);
	
	public static final int ROWS = 30;
	public static final int COLS = 30;
	public static final int BLOCK_SIZE = 20;
	public Thread thread = new Thread(paintThread);
	
	Snake s = new Snake(this);
	Egg e = new Egg();
	
	Image offScreenImage = null;    //窗口双缓冲，防止缓冲
	
	private void launch() {         //配置显示窗口
		this.setLocation(200,200);
		this.setTitle("贪吃蛇——算机1702王顺顺");
		this.setSize(COLS*BLOCK_SIZE+300, ROWS*BLOCK_SIZE+100);
		this.addWindowListener(new WindowAdapter() {

			@Override
			public void windowClosing(WindowEvent arg0) {
				// TODO Auto-generated method stub
				System.exit(0);
			}
			
		});
		this.setVisible(true);
		this.addKeyListener(new KeyMonitor());
		
		thread.start();
	}
	
	public void stop() {
		paintThread.gameOver();
		gameOver = true;
	}
	
	public static void main(String[] args) {
		new Yard().launch();
	}
	
	@Override
	public void paint(Graphics g) {
		Color c = g.getColor();
		g.setColor(Color.GRAY);
		g.fillRect(50, 50, COLS * BLOCK_SIZE, ROWS * BLOCK_SIZE);
		g.setColor(Color.DARK_GRAY);
		//画出横线
		for(int i=0; i<=ROWS; i++) {
			g.drawLine(50, BLOCK_SIZE * i+50, COLS * BLOCK_SIZE+50, BLOCK_SIZE * i+50);
		}
		for(int i=0; i<=COLS; i++) {
			g.drawLine(BLOCK_SIZE * i+50, 50, BLOCK_SIZE * i+50, BLOCK_SIZE * ROWS+50);
		}
		if(gameOver) {
			g.setFont(fontGameOver);
			g.drawString("游戏结束", 120, 180);
//			paintThread.pause();
			paintThread.gameOver();
		}
		g.setColor(c);
		
		s.eat(e);
		e.draw(g);
		s.draw(g);
	}
	
	@Override
	public void update(Graphics g) {
		if(offScreenImage == null) {
			offScreenImage = this.createImage(COLS*BLOCK_SIZE+300, ROWS*BLOCK_SIZE+100);
		}
		Graphics gOff = offScreenImage.getGraphics();
		paint(gOff);
		g.drawImage(offScreenImage, 0,0,null);
	}

	private class PaintThread implements Runnable {
		
		private boolean running = true;
		private boolean pause = false;
		
		public void run() {
			while(running) {
				if(pause) continue; 
				else repaint();
				try {
					Thread.sleep(200);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		}
		
		public void pause() {
			this.pause = !this.pause;
		}
		
		public void reStart() {
			pause = false;
			s = new Snake(Yard.this);
			gameOver = false;
		}
		
		public void gameOver() {
			running = false;
		}
		
	}
	
	private class KeyMonitor extends KeyAdapter {

		@Override
		public void keyPressed(KeyEvent e) {
			int key = e.getKeyCode();
			if(key == KeyEvent.VK_F2) {
				paintThread.reStart();
			} else if(key == KeyEvent.VK_SPACE) {
				paintThread.pause();
			}
			s.keyPressed(e);
		}
		
	}
	
}