package drop_number_game.NA;
import javax.swing.*;
import java.awt.*;

public class DropNumberGame extends JPanel {
    
    private MultiLinkedList board;
    private Node testQueueHead = null; //test adımlarını tutan bağlı liste

    public DropNumberGame() {
        this.board = new MultiLinkedList();
    }

    public void queueMove(int value, int col) { // test için adımları liste sonuna ekler.
        Node newMove = new Node(value, -1, col); // sadece test verisi olduğunda row önemsizdir (-1)
        if (testQueueHead == null) {
            testQueueHead = newMove;
        } else {
            //listenin sonuna kadar git ve yeni düğümü ekle
            Node temp = testQueueHead;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newMove;
        }
    }

    public void playNextTestMove() { // butona basıldığında çalışacak 
        if (testQueueHead != null) {
            int val = testQueueHead.value;
            int col = testQueueHead.col;
            testQueueHead = testQueueHead.next; // oynanan taşı listeden çıkar

            drop(val, col); // taşı düşür
            
            // test adımları bittiyse kullanıcıya bildir
            if (testQueueHead == null) {
                System.out.println("Tüm test adımları başarıyla tamamlandı!");
                JOptionPane.showMessageDialog(this, "Tüm test adımları başarıyla bitti!", "Oyun Bitti", JOptionPane.INFORMATION_MESSAGE);
            }
            
        } else {
            JOptionPane.showMessageDialog(this, "Oyun zaten bitti!", "Bilgi", JOptionPane.WARNING_MESSAGE);
        }
    }

    public void drop(int value, int col) { // taşı düşürür ve merge'ü kontrol eder
        
        int dropRow = board.calculateDropRow(col); // taş nereye düşssün hesapla
        
        if (dropRow < 0) {
            System.out.println("Bu sütun dolu! Oyun bitti.");
            return;
        }

        Node insertedNode = board.addNode(value, dropRow, col); // taşı listeye ekle
        System.out.println(">>> " + value + " taşı " + col + ". sütuna bırakıldı.");

        printGrid();

        // merge işlemi bitene kadar devam et.
        while (board.mergeIfPossible(insertedNode)) { 
            System.out.println("--- Birleşme gerçekleşti! Yeni değer: " + insertedNode.value);

            printGrid(); 
        }
        
        // işlem bitince ekranı güncelle
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        //arkaplan ızgarayı çizdiriyoruz
        for (int r = 0; r < 7; r++) {
            for (int c = 0; c < 5; c++) {
                g2.setColor(Color.LIGHT_GRAY);
                g2.drawRoundRect(c * 65 + 20, r * 65 + 50, 60, 60, 15, 15);
            }
        }
        
        // tüm nodeları ekrana çiz
        Node colHead = board.getHead();
        while (colHead != null) {
            Node current = colHead;
            
            //colHead den aşağıya doğru down pointer ile gezerek çiz
            while (current != null) {
                drawTile(g2, current.value, current.col * 65 + 20, current.row * 65 + 50);
                current = current.down;
            }
            
            //diğer sütuna geç
            colHead = colHead.next;
        }
    }
    
    // taşın rengini ve içindeki sayıyı ayarlar
    private void drawTile(Graphics2D g2, int value, int x, int y) {
        g2.setColor(getTileColor(value));
        g2.fillRoundRect(x, y, 60, 60, 15, 15);
        g2.setColor(Color.DARK_GRAY);
        g2.setFont(new Font("Arial", Font.BOLD, 20));
        
        String str = String.valueOf(value);
        FontMetrics fm = g2.getFontMetrics();
        
        g2.drawString(str, x + (60 - fm.stringWidth(str)) / 2, y + 35);
    }
    
    //grid'i konsola matris formatında yazdırır
    public void printGrid() {
        
        System.out.println("-------------------------");
        
        for (int r = 0; r < 7; r++) {
            for (int c = 0; c < 5; c++) {
                boolean found = false;
                
                //ilgili sütun başına git
                Node colHead = board.getColumnHead(c);
                Node current = colHead;
                
                //o sütunda o satıra ait bir node var mı diye aşağı doğru ara.
                while (current != null) {
                    if (current.row == r) {
                        System.out.print(current.value + "\t");
                        found = true;
                        break;
                    }
                    current = current.down;
                }
                if (!found){ // boş hücreler tutulmadığında boş yerlere 0 yaz ve bir tab boşluk bırak
                    System.out.print("0\t");
                }
            }
            System.out.println();
        }
        System.out.println("-------------------------");
    }

    private Color getTileColor(int value) { // sayılara göre renk döndürür
        switch (value) {
            case 2: return new Color(255, 255, 204); 
            case 4: return new Color(255, 204, 153); 
            case 8: return new Color(204, 255, 204); 
            case 16: return new Color(255, 102, 255); 
            case 32: return new Color(153, 255, 255); 
            case 64: return new Color(204, 153, 255); 
            case 128: return new Color(255, 153, 204); 
            case 256: return new Color(255, 182, 193); 
            default: return Color.WHITE;
        }
    }
}
