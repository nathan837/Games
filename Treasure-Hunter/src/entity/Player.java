package entity;

import java.io.IOException;
import javax.imageio.ImageIO;
import main.GamePanel;
import main.KeyHandler;

public class Player extends Entity {
     GamePanel gp ;
     KeyHandler KeyH;
   
     public Player(GamePanel gp , KeyHandler KeyH){
        this.gp = gp;
        this.KeyH = KeyH;

        setDefaultValue();
        getPlayerImage();
}
 public void setDefaultValue(){
     x = 100;
     y = 100;
     speed = 4;
     direction = "down";
 }
 public void getPlayerImage() {
     try {
         up1 = ImageIO.read(getClass().getResourceAsStream("/res/player/image2x1.png"));
         up2 = ImageIO.read(getClass().getResourceAsStream("/res/player/image2x2.png"));
         down1 = ImageIO.read(getClass().getResourceAsStream("/res/player/image1x1.png"));
         down2 = ImageIO.read(getClass().getResourceAsStream("/res/player/image1x2.png"));
         left1 = ImageIO.read(getClass().getResourceAsStream("/res/player/image5x1.png"));
         left2 = ImageIO.read(getClass().getResourceAsStream("/res/player/image5x2.png"));
         right1 = ImageIO.read(getClass().getResourceAsStream("/res/player/image4x1.png"));
         right2 = ImageIO.read(getClass().getResourceAsStream("/res/player/image4x2.png"));
     } catch (IOException e) {
         e.printStackTrace();
     }
 }
 public void update(){
     if(KeyH.upPressed ==true || KeyH.downPressed == true || KeyH.leftPressed == true  || KeyH.rightPressed == true ){
          if(KeyH.upPressed == true){
               direction = "up";
              y -= speed;
          }
          else if(KeyH.downPressed == true){
               direction = "down";
              y += speed;
          }
          else if(KeyH.leftPressed == true){
               direction = "left";
              x -= speed;
          }
          else if(KeyH.rightPressed == true){
               direction = "right";
              x += speed;
      }
      spriteCounter++;
     
      if(spriteCounter > 10){
          if(spriteNum ==1){
              spriteNum =2;
          }
          else if(spriteNum ==2){
              spriteNum =1;
          }
          spriteCounter =0;
      }
     }
  
}
 public void draw(java.awt.Graphics2D g2){
     java.awt.image.BufferedImage image = null;
     switch(direction){
         case "up":
         if(spriteNum ==1){
          image = up1;
         }
           if(spriteNum ==2){
               image = up2;
           }
             break;
         case "down":
           if(spriteNum ==1){
             image = down1;
           }
           if(spriteNum ==2){
               image = down2;
           }
             break;
         case "left":
         if(spriteNum ==1){
             image = left1;
         }
         if(spriteNum ==2){
             image = left2;
         }
             break;
         case "right":
           if(spriteNum ==1){
             image = right1;
           }
           if(spriteNum ==2){
               image = right2;
           }
             break;
     }
     g2.drawImage(image, x, y, gp.tileSize, gp.tileSize, null);
 
}
}