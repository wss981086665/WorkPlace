package Snake3;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.util.Random;

public class Egg {
	int row,col;
	int w = Yard.BLOCK_SIZE;
	int h = Yard.BLOCK_SIZE;
	private static Random r = new Random();
	private Color color = Color.ORANGE;
	
	public Egg(int row, int col) {
		this.row = row;
		this.col = col;
	}
	
	public Egg() {
		this(r.nextInt(Yard.ROWS), r.nextInt(Yard.COLS));
	}
	
	public void reApper() {
		this.row = r.nextInt(Yard.ROWS);
		this.col = r.nextInt(Yard.COLS);
	}
	
	public Rectangle getRect() {
		return new Rectangle(Yard.BLOCK_SIZE * col+51, Yard.BLOCK_SIZE * row+51, w-1, h-1);
	}
	
	public void draw(Graphics g) {
		Color c = g.getColor();
		g.setColor(color);
		g.fillOval(Yard.BLOCK_SIZE*col+51, Yard.BLOCK_SIZE*row+51, w-1, h-1);
		g.setColor(c);
		if(color == Color.ORANGE) color = Color.RED;
		else color = Color.ORANGE;
	}
}
