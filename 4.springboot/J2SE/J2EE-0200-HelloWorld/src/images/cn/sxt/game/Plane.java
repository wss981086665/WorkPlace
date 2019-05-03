package images.cn.sxt.game;

import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.KeyEvent;

public class Plane extends GameObject {
	boolean left, up, right, down;

	boolean live = true;

	public void drawSelf(Graphics g) {
		if (live) {
			g.drawImage(img, (int) x, (int) y, null);

			if (left) {
				x = x - speed;
			}
			if (right) {
				x = x + speed;
			}
			if (up) {
				y = y - speed;
			}
			if (down) {
				y = y + speed;
			}
		} else {

		}

	}

	public Plane(Image img, double x, double y) {
		this.img = img;
		this.x = x;
		this.y = y;
		this.speed = 10;
		this.width = img.getWidth(null);
		this.height = img.getHeight(null);

	}

	// ����ĳ������������Ӧ�ķ���
	public void addDirection(KeyEvent e) {
		switch (e.getKeyCode()) {
		case KeyEvent.VK_LEFT:
			left = true;
			break;
		case KeyEvent.VK_UP:
			up = true;
			break;
		case KeyEvent.VK_RIGHT:
			right = true;
			break;
		case KeyEvent.VK_DOWN:
			down = true;
			break;

		}
	}

	// ����ĳ������ȡ����Ӧ�ķ���
	public void minusDirection(KeyEvent e) {
		switch (e.getKeyCode()) {
		case KeyEvent.VK_LEFT:
			left = false;
			break;
		case KeyEvent.VK_UP:
			up = false;
			break;
		case KeyEvent.VK_RIGHT:
			right = false;
			break;
		case KeyEvent.VK_DOWN:
			down = false;
			break;

		}
	}

}
