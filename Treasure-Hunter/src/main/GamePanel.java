package main;

import entity.Player;
import tile.TileManager;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JPanel;

public class GamePanel extends JPanel implements Runnable{

    final int OriginalTileSize = 60;
    final int scale = 3;

    public int tileSize = OriginalTileSize + scale;
    public final int maxScreenCol = 20;
    public final int maxScreenRow = 10;

   public  final int screenWidth= tileSize + maxScreenCol;
   public final int screenHeight = tileSize + maxScreenRow;

  
  
    TileManager tileM = new TileManager(this);
    KeyHandler keyH = new KeyHandler();
    Thread gameThread;
    Player player = new Player(this , keyH);

    
    public GamePanel(){
        this.setPreferredSize(new Dimension(screenWidth , screenHeight ));
        this.setBackground(Color.black);
        this.setDoubleBuffered(true);
        this.addKeyListener(keyH);
        this.setFocusable(true);
    }
    public void startGameThread(){
        gameThread = new Thread(this);
        gameThread.start();
    }

    // @Override
    // public void run() {
      
    //     double drawinterval = 1000000000/FPS;
    //     double nextDrawTime = System.nanoTime() + drawinterval;

    //     while(gameThread != null){

    //         update();
    //         repaint();

           
    //         try {
    //             double remainingTime = nextDrawTime - System.nanoTime();
    //             remainingTime = remainingTime/1000000;

    //             if(remainingTime < 0 ){
    //                 remainingTime = 0;
    //             }
    //             Thread.sleep((long)remainingTime);

    //             nextDrawTime += drawinterval;

            // } catch (InterruptedException e) {
            //     // TODO Auto-generated catch block
            //     e.printStackTrace();
            // }

    //     }

    // }
    int FPS = 70;
    @Override
    public void run() {
      
        double drawinterval = 1000000000/FPS;
        double delta = 0;
        long lastTime = System.nanoTime();
        long currentTime;
        long timer = 0;
        int drawCount= 0;

        while(gameThread != null){

            currentTime = System.nanoTime();
            delta = delta + (currentTime - lastTime) / drawinterval;
            timer = timer + (currentTime - lastTime);
            lastTime = currentTime;

            if(delta >= 1){
            update();
            repaint();
            delta--;
            drawCount++;
            }
            if(timer >= 1000000000){
                System.out.println("FPS " + drawCount);
                drawCount =0;
                timer = 0;
            }
        }
    }


     public void update(){
         
        player.update();

     }
     
     public void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D)g;
        tileM.draw(g2);
        
        player.draw(g2);
        g2.dispose();
     }
    
}
