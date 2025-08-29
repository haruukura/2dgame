package entity;

import main.GamePanel;
import main.KeyHandler;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;

public class Player extends Entity {
    GamePanel gp;
    KeyHandler keyH;


    public final int screenx;
    public final int screeny;


    public Player(GamePanel gp, KeyHandler keyH) {
        this.gp = gp;
        this.keyH = keyH;

        screenx = gp.screenWidth/2 - (gp.tileSize/2);
        screeny = gp.screenHeight/2 - (gp.tileSize/2);

        solidArea = new Rectangle();
        solidArea.x = 8;
        solidArea.y = 16;
        solidArea.width = 32;
        solidArea.height = 32;

        setDefaultValues();
        getPlayerImage();
    }
    public void setDefaultValues(){
        worldX = gp.tileSize*23;
        worldY = gp.tileSize*21;
        speed = 4;
        direction = "idle";
    }

    public void getPlayerImage(){
        try{
            idle = ImageIO.read(getClass().getResourceAsStream("/Cat/catright2.png"));
            up1 = ImageIO.read(getClass().getResourceAsStream("/Cat/catup1.png"));
            up2 = ImageIO.read(getClass().getResourceAsStream("/Cat/catup2.png"));
            down1 = ImageIO.read(getClass().getResourceAsStream("/Cat/catdown1.png"));
            down2 = ImageIO.read(getClass().getResourceAsStream("/Cat/catdown2.png"));
            left1 = ImageIO.read(getClass().getResourceAsStream("/Cat/catleft1.png"));
            left2 = ImageIO.read(getClass().getResourceAsStream("/Cat/catleft2.png"));
            right1 = ImageIO.read(getClass().getResourceAsStream("/Cat/catright1.png"));
            right2 = ImageIO.read(getClass().getResourceAsStream("/Cat/catright2.png"));
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }

    public void update(){

        if(keyH.uppressed == true || keyH.downpressed == true || keyH.leftpressed == true || keyH.rightpressed == true){
            if(keyH.uppressed){
                direction = "up";

            }
            if(keyH.downpressed){
                direction = "down";

            }
            if(keyH.leftpressed){
                direction = "left";

            }
            if(keyH.rightpressed){
                direction = "right";

            }

            //Check tile collision
            collisionOn = false;
            gp.cChecker.checkTile(this);


            //if collision is false player can move
            if(collisionOn == false){
                switch (direction){
                    case "up":
                        worldY -= speed;
                        break;
                    case "down":
                        worldY+=speed;
                        break;
                    case "left":
                        worldX -= speed;
                        break;
                    case "right":
                        worldX += speed;
                        break;
                }
            }


            spriteCounter++;


            if(spriteCounter > 12){
                if(spriteNum ==1){
                    spriteNum = 2;
                }
                else if(spriteNum == 2){
                    spriteNum = 1;
                }
                spriteCounter = 0;
            }
        }

    }
    public void draw(Graphics2D g2){
//        g2.setColor(Color.white);
//        g2.fillRect(x,y,gp.tileSize,gp.tileSize);

        BufferedImage image = null;
        switch (direction){
            case "up":
                if(spriteNum == 1){
                    image = up1;
                }
                if(spriteNum == 2){
                    image = up2;
                }
                break;
            case "down":
                if(spriteNum == 1){
                    image = down1;
                }
                if(spriteNum == 2){
                    image = down2;
                }
                break;
            case "left":
                if(spriteNum == 1){
                    image = left1;
                }
                if(spriteNum == 2){
                    image = left2;
                }
                break;
            case "right":
                if(spriteNum == 1){
                    image = right1;
                }
                if(spriteNum == 2){
                    image = right2;
                }
                break;
            default:
                image = idle;
               break;
        }
        g2.drawImage(image, screenx ,screeny, gp.tileSize, gp.tileSize, null);
    }
}
