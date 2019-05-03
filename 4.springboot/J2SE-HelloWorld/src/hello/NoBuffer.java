package hello;

import javax.swing.*;
import java.awt.*;

public class NoBuffer extends JApplet implements Runnable {

    Image screenImage = null;
    Thread thread;
    int x = 5;
    int move = 1;
    Graphics buffer = null;

    public void init(){
        screenImage = createImage(230,160);
        buffer = screenImage.getGraphics();
    }

    public void start(){
        if(thread == null){
            thread = new Thread(this);
            thread.start();
        }
    }

    public void run() {
        try {
            while (true){
                x += move;
                if((x>105) || (x<5))
                    move *= -1;
                repaint();
                Thread.sleep(10);
            }
        } catch ( Exception e ){

        }
    }

    public void drawCircle(Graphics gc) {
        buffer.setColor(Color.white);
        buffer.fillRect(0,0,200,100);
        drawCircle(buffer);
        gc.drawImage(screenImage,0,0,this);
    }

    public void paint(Graphics g){
        g.setColor(Color.white);
        g.fillRect(0,0,200,100);
        drawCircle(g);
    }

}
