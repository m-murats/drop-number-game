package drop_number_game.NA;
public class MultiLinkedList {
    private Node head;

    public MultiLinkedList() {
        this.head = null;
    }

    public Node getHead() {
        return head;
    }
    
    // istenen sütunun en tepesindeki taşı bulur
    public Node getColumnHead(int colIndex) {
        Node current = head;
        
        //sadece next işaretçileri ile sütunlar arası tara 
        while (current != null) {
            if (current.col == colIndex) {
                return current;
            }
            current = current.next;
        }
        return null; // sütun hiç yoksa null döner
    }
    
    // taşın düşeceği satırı hesaplar
    public int calculateDropRow(int col) {
        int dropRow = 6; // varsayılan olarak en alt-zemini tuttuk 6.satır
        Node current = getColumnHead(col);
        
        //sadece dolu taşları down ile tara
        while (current != null) {
            if (current.row <= dropRow) {
                dropRow = current.row - 1; // bir üst satırı al
            }
            current = current.down; // bir alttaki taşa bak
        }
        return dropRow;
    }

    public Node addNode(int value, int row, int col) {
        Node newNode = new Node(value, row, col);
        
        //grid boşsa ilk taşı ekle
        if (head == null) {
            head = newNode;
            return newNode;
        }

        Node colHead = getColumnHead(col);
        
        //o sğtunda hiç taş yoksa
        if (colHead == null) {
            insertColumnHead(newNode);
        } else {
            insertIntoColumn(colHead, newNode);
        }
        return newNode;
    }

    private void insertColumnHead(Node newNode) {
        if (head == null || newNode.col < head.col) {
            newNode.next = head;
            head = newNode;
            return;
        }

        Node current = head;
        while (current.next != null && current.next.col < newNode.col) {
            current = current.next;
        }

        newNode.next = current.next;
        current.next = newNode;
    }

    private void insertIntoColumn(Node colHead, Node newNode) {
        if (newNode.row < colHead.row) {
            newNode.down = colHead;
            newNode.next = colHead.next;

            if (head == colHead) {
                head = newNode;
            } else {
                Node prevCol = head;
                while (prevCol.next != null && prevCol.next != colHead) {
                    prevCol = prevCol.next;
                }
                if (prevCol != null) {
                    prevCol.next = newNode;
                }
            }
            colHead.next = null;
            return;
        }

        Node current = colHead;
        while (current.down != null && current.down.row < newNode.row) {
            current = current.down;
        }

        newNode.down = current.down;
        current.down = newNode;
    }

    public boolean mergeIfPossible(Node node) {
        if (node != null && node.down != null && node.value == node.down.value) {
            
            node.value *= 2; // kendi değerini 2 ye katla
            
            Node toDelete = node.down; // silinecek taş belirle
            node.row = toDelete.row; // işaretçiyi silinenin bir altına uzat
            node.down = toDelete.down; // silinen taşın olduğu satıra in
            
            return true; //birleşme başarılı
        }
        return false;
    }
}
