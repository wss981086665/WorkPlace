package images.cn.sxt.game;

import java.awt.Color;
import java.awt.Graphics;

/**
 * �ڵ���
 * 
 * @author LENOVO
 * 
 */

public class Shell extends GameObject {

	double degree;

	public Shell() {
		x = 450;
		y = 200;
		width = 10;
		height = 10;
		speed = 5;
		degree = Math.random() * Math.PI * 2;
	}

	public void draw(Graphics g) {
		Color c = g.getColor();
		g.setColor(Color.pink);

		g.fillOval((int) x, (int) y, width, height);

		// �ڵ���������Ƕ�ȥ��
		x = x + speed * Math.cos(degree);
		y = y + speed * Math.sin(degree);

		if (x < 0 || x > Constant.GAME_WIDTH - width) {
			degree = Math.PI - degree;
		}

		if (y < 40 || y > Constant.GAME_HEIGHT - height) {
			degree = -degree;
		}

		g.setColor(c);
	}
}
