package drop_number_game.NA;
import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
     
        JFrame frame = new JFrame("Drop Number Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        frame.setSize(380, 620); 
        frame.setLayout(new BorderLayout());

        DropNumberGame game = new DropNumberGame();
        frame.add(game, BorderLayout.CENTER);
        
        System.out.println("Oyun Başlıyor...");
        game.printGrid();

        JButton nextButton = new JButton("Sonraki Adımı Oyna");
        nextButton.setFont(new Font("Arial", Font.BOLD, 16));
        nextButton.setFocusPainted(false);
        
        nextButton.addActionListener(e -> game.playNextTestMove()); 
        
        frame.add(nextButton, BorderLayout.SOUTH);
        frame.setVisible(true);

        game.queueMove(2, 0);
        game.queueMove(2, 3);
        game.queueMove(4, 1);
        game.queueMove(2, 2);
        game.queueMove(4, 4);
        game.queueMove(2, 1);
        game.queueMove(4, 4);
        game.queueMove(8, 0);
        game.queueMove(8, 0);
        game.queueMove(32, 1);
        game.queueMove(2, 2);
        game.queueMove(64, 2);
        game.queueMove(16, 3);
        game.queueMove(64, 1);
        game.queueMove(32, 2);
        game.queueMove(16, 0);
        game.queueMove(16, 4);
        game.queueMove(32, 2);
        game.queueMove(64, 1);
        game.queueMove(8, 3);
        game.queueMove(4, 3);
        game.queueMove(2, 3);
        game.queueMove(2, 3);
        game.queueMove(2, 1);
        game.queueMove(64, 2);
        game.queueMove(32, 2);
        game.queueMove(16, 2);
        game.queueMove(8, 2);
        game.queueMove(8, 2);
        game.queueMove(4, 1);
        game.queueMove(8, 1);
        game.queueMove(4, 1);


    }
}
