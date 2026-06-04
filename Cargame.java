import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import javax.swing.*;

public class Cargame extends JPanel implements ActionListener, KeyListener{
    int boardWidth = 360;
    int boardHeight = 640;

    //played timer
    long startTime;
    long finalTime;

    //Images
    Image backgroundImg;
    Image leftcarImg;
    Image middlecarImg;
    Image owncarImg;


    //Own car
    int owncarX = 145;
    int owncarY = 505;
    int owncarWidth = 80;
    int owncarHeight = 120;

    

    class ownCar{
        int x = owncarX;
        int y = owncarY;
        int width = owncarWidth;
        int height = owncarHeight;
        Image img;


        ownCar(Image img) {
            this.img = img;
        }
    }


    //othercar
    int othercarX = 145;
    int othercarY = -100;
    int widthx = 80;
    int heightx = 120;
    

    class otherCar{
        int x = othercarX;
        int y = othercarY;
        int width = widthx;
        int height = heightx;
        Image img;

        otherCar(Image img){
            this.img = img;
        }
    }

    //Game logic
    ownCar car;
    int speedY = 4;
    
    ArrayList<otherCar> othercars;

    Timer gameLoop;
    Timer placeOtherCarTimer;

    //end game
        boolean gameOver = false;

    //Our car lane 
    int[] lanes = {35, 145, 250};
    int currentLane = 1;

    @SuppressWarnings("Convert2Diamond")
    Cargame() {
        setPreferredSize(new Dimension(boardWidth,boardHeight));
        setFocusable(true);
        addKeyListener(this);        
        
        //load images
        backgroundImg = new ImageIcon(getClass().getResource("./background.jpg")).getImage();
        leftcarImg = new ImageIcon(getClass().getResource("./othercar.png")).getImage();
        middlecarImg = new ImageIcon(getClass().getResource("./othercar1.png")).getImage();
        owncarImg = new ImageIcon(getClass().getResource("./mycar2.png")).getImage();
        

        //Car
        car = new ownCar(owncarImg);
        othercars = new ArrayList<>();


        //othercar
         

        //game timer
        gameLoop = new Timer(900/60, this);
        gameLoop.start();


        //place othercar timer
        placeOtherCarTimer = new Timer(2000, (ActionEvent e) -> {
            placeCars();
        });
        placeOtherCarTimer.start();

        //played timer
        startTime = System.currentTimeMillis();

    }


    

    //place othercar
    public void placeCars() {
    Image img = Math.random() < 0.5 ? leftcarImg : middlecarImg;

    otherCar car = new otherCar(img);

    int[] lanes = {25, 145, 265};
    car.x = lanes[(int)(Math.random() * 3)];
    car.y = -120;

    othercars.add(car);
}

    @Override
    public void paintComponent (Graphics g) {
        super.paintComponent(g);
        draw(g);
    }
    public void draw(Graphics g){

        //background
        g.drawImage(backgroundImg, 0, 0, boardWidth,boardHeight, null);


        //owncar
        g.drawImage(this.car.img,this.car.x, this.car.y,this.car.width, this.car.height, null);

        //othercar
        for (otherCar car: othercars) {
        g.drawImage(car.img, car.x, car.y, car.width, car.height, null);
        }

        //End game
        g.setColor(Color.blue);
        g.setFont(new Font("Arial", Font.PLAIN,20));

        //played timer
        if (!gameOver){
        long elapsedMillis = System.currentTimeMillis() - startTime;

        int totalSeconds = (int)(elapsedMillis / 1000);
        int minutes = totalSeconds / 60;
        int seconds = totalSeconds % 60;
        String timeText = String.format("%02d:%02d", minutes, seconds);
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Time: " + timeText, 10, 30);
        }

        //end game view
        if (gameOver){
            long elapsedMillis = finalTime;

            int totalSeconds = (int)(elapsedMillis / 1000);
            int minutes = totalSeconds / 60;
            int seconds = totalSeconds % 60;

            String timeText = String.format("%02d:%02d", minutes, seconds);
            g.setColor(Color.black);
            g.fillRect(10, 0, 270, 90);
            g.setColor(Color.RED);
            g.drawString("Game Over!", 130, 25);
            g.setColor(Color.WHITE);
            g.drawString("Survived: " + timeText, 115, 50);
            g.drawString("Press ENTER to Restart", 70, 75);
        }
    }

    public void move() {
    for (int i = othercars.size() - 1; i >= 0; i--) {
        otherCar car = othercars.get(i);

        car.y += speedY;

        if (car.y > boardHeight) {
            othercars.remove(i);
            continue;
        }

        if (!gameOver && collision(this.car, car)) {
            gameOver = true;
            finalTime = System.currentTimeMillis() - startTime;
        }

        car.y = Math.max(car.y, 0);
    }
}
        public boolean collision(ownCar a, otherCar b) {
            return a.x < b.x + b.width &&
                a.x + a.width > b.x &&
                a.y < b.y + b.height &&
                a.y + a.height > b.y;
        }

    @Override
    public void actionPerformed(ActionEvent e) {
        move();
        repaint();
        if (gameOver) {
            placeOtherCarTimer.stop();
            gameLoop.stop();
            
        }
    }
    @Override
public void keyPressed(KeyEvent e) {

    if (e.getKeyCode() == KeyEvent.VK_LEFT) {
        if (currentLane > 0) {
            currentLane--;
            car.x = lanes[currentLane];
        }
    }

    if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
        if (currentLane < 2) {
            currentLane++;
            car.x = lanes[currentLane];
        }
    }
    if (e.getKeyCode() == KeyEvent.VK_ENTER) {
        if (gameOver){
            gameOver = false;
            currentLane = 1;
            car.x = lanes[currentLane];
            car.y = owncarY;
            
            othercars.clear();
            speedY = 4;

            startTime = System.currentTimeMillis();
            
            gameLoop.start();
            placeOtherCarTimer.start();
        }
    }
}

@Override
public void keyReleased(KeyEvent e) {}

@Override
public void keyTyped(KeyEvent e) {}
    
}