package Snake3;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.event.KeyEvent;

public class Snake {
	
	private Node head = null;
	private Node tail = null;
	private int size = 0;
	
	private Yard y = null;
	private Node n = new Node(10,20,Dir.L);
	
	public Snake(Yard yard) {
		head = n;
		tail = n;
		size = 1;
		this.y = yard;
	}

	public void addToTail() {
		Node node = null;
		switch(tail.dir) {
			case L:
				node = new Node(tail.row, tail.col + 1, tail.dir);
			case U:
				node = new Node(tail.row + 1, tail.col, tail.dir);
			case R:
				node = new Node(tail.row, tail.col - 1, tail.dir);
			case D:
				node = new Node(tail.row - 1, tail.col, tail.dir);
		}
		tail.next = node;
		node.prev = tail;
		tail = node;
		size ++;
	}
	public void addToHead() {
		Node node = null;
		switch(head.dir) {
		case L :
			node = new Node(head.row, head.col - 1, head.dir);
			break;
		case U :
			node = new Node(head.row - 1, head.col, head.dir);
			break;
		case R :
			node = new Node(head.row, head.col + 1, head.dir);
			break;
		case D :
			node = new Node(head.row + 1, head.col, head.dir);
			break;
		}
		node.next = head;
		head.prev = node;
		head = node;
		size ++;
	}
	
	public void draw(Graphics g) {
		if(size <= 0) return;
		move();
		for(Node n = head; n != null; n = n.next) {
			n.draw(g);
		}
	}
	
	private void move() {
		addToHead();
		checkDead();
		deleteFromTail();
	}
	
	private void checkDead() {
		if(head.row < 0 || head.col < 0 || head.row > Yard.ROWS || head.col > Yard.COLS)  {
			y.stop();
		}
		
		for(Node n = head.next; n != null; n = n.next) {
			if(head.row == n.row && head.col == n.col) {
				y.stop();
			}
		}
	}

	private void deleteFromTail() {
		if(size == 0) return;
		tail = tail.prev;
		tail.next = null;
		
	}

	private class Node {
		int w = Yard.BLOCK_SIZE;
		int h = Yard.BLOCK_SIZE;
		int row,col;
		Dir dir = Dir.L;
		Node next = null;
		Node prev = null;
		
		Node(int row, int col, Dir dir) {
			this.row = row;
			this.col = col;
			this.dir = dir;
		}
		
		void draw(Graphics g) {
			Color c = g.getColor();
			g.setColor(Color.GREEN );
			g.fillRect(Yard.BLOCK_SIZE*col+51, Yard.BLOCK_SIZE*row+51, w-1, h-1);
			g.setColor(c);
		}
	}
	
	private Rectangle getRect() {
		return new Rectangle(Yard.BLOCK_SIZE * head.col+51, Yard.BLOCK_SIZE * head.row+51, head.w-1, head.h-1);
	}

	public void eat(Egg e) {
		if(this.getRect().intersects(e.getRect())) {
			e.reApper();
			this.addToHead();
		};
	}
	
	public void keyPressed(KeyEvent e) {
		int key = e.getKeyCode();
		switch(key) {
		case KeyEvent.VK_LEFT :
			if(head.dir != Dir.R)
				head.dir = Dir.L;
			break;
		case KeyEvent.VK_UP :
			if(head.dir != Dir.D)
				head.dir = Dir.U;
			break;
		case KeyEvent.VK_RIGHT :
			if(head.dir != Dir.L)
				head.dir = Dir.R;
			break;
		case KeyEvent.VK_DOWN :
			if(head.dir != Dir.U)
				head.dir = Dir.D;
			break;
		}
	}
	
}