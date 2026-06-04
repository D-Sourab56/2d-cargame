import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        int boardWidth = 360;
        int boardHeight = 640;

        JFrame frame = new JFrame("Car Game");
        // frame.setVisible(true);
        frame.setSize(boardWidth,boardHeight);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Cargame car = new Cargame();
        frame.add(car);
        frame.pack();
        
        frame.setFocusable(true);
        frame.setVisible(true);
        car.requestFocusInWindow();
    }
}