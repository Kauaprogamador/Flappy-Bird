import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Random;
import javax.swing.*;

public class FlappyBird extends JPanel implements ActionListener, KeyListener {

    int larguraBorda = 360;
    int alturaBorda = 640;

    //Imagens
    Image birdImage;
    Image backgroundImage;
    Image bottomPipeImage;
    Image topPipeImage;

    //Passaro
    int birdX = larguraBorda / 8;
    int birdY = alturaBorda / 2;
    int birdWhidth = 34;//largura do passaro
    int birdHeight = 24;//altura do passaro

    class Bird {
        int x = birdX;
        int y = birdY;
        int whidth = birdWhidth;
        int height = birdHeight;
        Image img;


        Bird(Image img) {
            this.img = img;
        }
    }

    //Canos
    int PipeX = larguraBorda;
    int PipeY = 0;
    int PipeWidth = 64;//Largura do cano
    int PipeHeight = 512;

    class Pipe {
        int x = PipeX;
        int y = PipeY;
        int width = PipeWidth;
        int height = PipeHeight;
        Image img;
        boolean Passed = false;

        Pipe(Image img) {
            this.img = img;
        }
    }

    //logica do jogo
    Bird bird;
    int VelocityX = -4;
    int VelocityY = 0;//alterei,tava 0, qualquer coisa coloca numero negativo dnv
    int Gravity = 1;

    ArrayList<Pipe> pipes;

    Random random=new Random();

    Timer gameLoop;
    Timer placePipesTimer;

    boolean gameOve =false;
    double counter=0;
    FlappyBird() {
        setPreferredSize(new Dimension(larguraBorda, alturaBorda));
        setFocusable(true);
        //setBackground(Color.blue);
        addKeyListener( this);
        //REVISAR


        backgroundImage = new ImageIcon(Objects.requireNonNull(getClass().getResource("./flappyBirdbg.png"))).getImage();
        birdImage = new ImageIcon(Objects.requireNonNull(getClass().getResource("./flappybird.png"))).getImage();
        topPipeImage = new ImageIcon(Objects.requireNonNull(getClass().getResource("./toppipe.png"))).getImage();
        bottomPipeImage = new ImageIcon(Objects.requireNonNull(getClass().getResource("./bottompipe.png"))).getImage();

        bird = new Bird(birdImage);
        pipes = new ArrayList<Pipe>();
        placePipesTimer = new Timer(1500, new ActionListener() {


            @Override
            public void actionPerformed(ActionEvent e) {
                PlacePipes();


            }
        });
            placePipesTimer.start();
        gameLoop = new Timer(1000 / 60, (ActionListener) this);
        gameLoop.start();


    }


    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);

    }

    public void PlacePipes() {
        int randomPipeY=(int)(PipeY-PipeHeight/4-Math.random()*(PipeHeight/2));
        int openingSpace= alturaBorda/4;
        Pipe topPipe = new Pipe(topPipeImage);
        topPipe.y=randomPipeY;
        pipes.add(topPipe);
        Pipe bottomPipe=new Pipe(bottomPipeImage);
        bottomPipe.y=topPipe.y+PipeHeight+openingSpace;
        pipes.add(bottomPipe);
    }

    public void draw(Graphics g) {

        g.drawImage(backgroundImage, 0,0 , larguraBorda, alturaBorda, null);//alterei

        g.drawImage(bird.img, bird.x, bird.y, bird.whidth, bird.height, null);
        for (int i = 0; i < pipes.size(); i++) {
            Pipe pipe = pipes.get(i);
            g.drawImage(pipe.img, pipe.x, pipe.y, pipe.width, pipe.height, null);
        }
        g.setColor(Color.white);
        g.setFont(new Font("Arial",Font.BOLD,20));
        g.drawString(""+(int)counter,10,20);


    }

    public void move() {
        VelocityY += Gravity;
        bird.y += VelocityY;
        bird.y = Math.max(bird.y, 0);
        for (int i = 0; i < pipes.size(); i++) {
            Pipe pipe = pipes.get(i);
            pipe.x += VelocityX;

            if(!pipe.Passed && bird.x >pipe.x + pipe.width){
            pipe.Passed=true;
            counter+=0.5;
            }

            if(bird.y > alturaBorda){
                gameOve= true;
            }
            if (collision(bird,pipe)){
                gameOve=true;
            }
        }



    }
    public boolean collision(Bird a,Pipe b){
        return a.x <b.x + b.width &&
                a.x + a.whidth >b.x &&
                a.y<b.y + b.height &&
                a.y + a.height>b.y;
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        move();
        repaint();
        if(gameOve){
            placePipesTimer.stop();
            gameLoop.stop();
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            VelocityY = -9;
        }
        if(gameOve){
            bird.y=birdY;
            bird.x=birdX;
            bird.y=birdY;
            pipes.clear();
            counter=0;
            gameOve=false;
            placePipesTimer.start();
            gameLoop.start();

        }
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyReleased(KeyEvent e) {
    }
}