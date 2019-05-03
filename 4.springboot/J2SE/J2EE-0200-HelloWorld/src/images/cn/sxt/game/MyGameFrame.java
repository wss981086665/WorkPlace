package images.cn.sxt.game;

import java.awt.Color;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.Date;


/**
 * �ɻ���Ϸ�������� 
 * 
 * @author LENOVO
 * 
 */
public class MyGameFrame extends Frame {
	Image planeImg = GameUtil.getImage("images/plane.png");
	Image bg = GameUtil.getImage("images/bg.jpg");

	Plane plane = new Plane(planeImg, 800, 800);// �ɻ���ԭʼλ��
	Plane1 plane1 = new Plane1(planeImg, 100, 800);
	Shell[] shell = new Shell[100];

	Explode bao;
	Explode bao1;
	Date startTime = new Date();
	Date endTime;
	int period;// ��Ϸ������ʱ��
	Date startTime1 = new Date();
	Date endTime1;
	int period1;

	@Override
	public void paint(Graphics g) {// �Զ������� g�൱����һֻ��

		Color c = g.getColor();
		g.drawImage(bg, 0, 0, null);

		plane.drawSelf(g);// ���ɻ������Զ໭��
		plane1.drawSelf(g);
		// �����ڵ�
		for (int i = 0; i < shell.length; i++) {
			shell[i].draw(g);

			// �ɻ����ڵ�����ײ���
			boolean peng = shell[i].getRect().intersects(plane.getRect());
			if (peng) {
				plane.live = false;
				if (bao == null) {
					bao = new Explode(plane.x, plane.y);

					endTime = new Date();
					period = (int) ((endTime.getTime() - startTime.getTime()) / 1000);

				}
				bao.draw(g);
			}
			boolean peng1 = shell[i].getRect().intersects(plane1.getRect());
			if (peng1) {
				plane1.live = false;
				if (bao1 == null) {
					bao1 = new Explode(plane1.x, plane1.y);

					endTime1 = new Date();
					period1 = (int) ((endTime1.getTime() - startTime1.getTime()) / 1000);

				}
				bao1.draw(g);
			}
			// ��ʱ��
			if (!plane.live) {
				g.setColor(Color.GREEN);

				Font f = new Font("����", Font.BOLD, 25);
				g.setFont(f);

				g.drawString("���1��Ϸ����", 200, 300);
				g.drawString("���" + period + "��", 200, 350);
			}
			if (!plane1.live) {
				g.setColor(Color.blue);

				Font f = new Font("����", Font.BOLD, 25);
				g.setFont(f);

				g.drawString("���2��Ϸ����", 300, 400);
				g.drawString("���" + period1 + "��", 300, 450);
			}


		}

		g.setColor(c);
	}

	// ���������ػ�����
	class PaintThread extends Thread {
		@Override
		public void run() {
			while (true) {
				repaint(); // �ػ�
				try {
					Thread.sleep(40);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		}
	}

	// ������̼������ڲ���
	class KeyMonitor extends KeyAdapter {

		@Override
		public void keyPressed(KeyEvent e) {
			plane.addDirection(e);
		}

		@Override
		public void keyReleased(KeyEvent e) {
			plane.minusDirection(e);
		}
	}
	class KeyMonitor1 extends KeyAdapter {

		@Override
		public void keyPressed(KeyEvent e) {
			plane1.addDirection(e);
		}

		@Override
		public void keyReleased(KeyEvent e) {
			plane1.minusDirection(e);
		}
	}

	/**
	 * ��ʼ���ڻ�
	 * 
	 */
	public void launchFrame() {
		this.setTitle("lwh��С��Ϸ");
		this.setVisible(true);
		this.setSize(Constant.GAME_WIDTH, Constant.GAME_HEIGHT);
		this.setLocation(300, 100);

		this.addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
				System.exit(0);
			}
		});//����
		new PaintThread().start();// �����ػ����ڵ��߳�
		addKeyListener(new KeyMonitor()); // ���������Ӽ��̵ļ���
		addKeyListener(new KeyMonitor1());
		// ��ʼ��50���ڵ�
		for (int i = 0; i < shell.length; i++) {
			shell[i] = new Shell();
		}

	}

	public static void main(String[] args) {
		MyGameFrame f = new MyGameFrame();
		f.launchFrame();
	}

	// ����
	private Image offScreenImage = null;

	public void update(Graphics g) {
		if (offScreenImage == null)
			offScreenImage = this.createImage(Constant.GAME_WIDTH,
					Constant.GAME_HEIGHT);// ��Ϸ���ڵĿ�Ⱥ͸߶�

		Graphics gOFF = offScreenImage.getGraphics();
		paint(gOFF);
		g.drawImage(offScreenImage, 0, 0, null);
	}

}
