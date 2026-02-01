import javax.swing.*;

public class principal {
    public static void main(String[] args)throws Exception {

        int larguraBorda=360;
        int auturaBorda=640;

        JFrame janela= new JFrame("Flappy-Bird");

        janela.setSize(larguraBorda,auturaBorda);
        janela.setLocationRelativeTo(null);//c:
        janela.setResizable(false);//resizable
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        FlappyBird flappyBird=new FlappyBird();
        janela.add(flappyBird);
        janela.pack();//para que a dimensão não conte com a barra branca
        janela.setVisible(true);//b:
    }
}
