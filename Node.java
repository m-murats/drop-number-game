/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package drop_number_game.NA;


/**
 *
 * @author muratsanli
 */
public class MAHMUT_MURAT_SANLI_Node {
    int value;
    int row;
    int col;
    
    MAHMUT_MURAT_SANLI_Node next; // sütunların en tepesindeki node'ları soldan sağa bağlar
    MAHMUT_MURAT_SANLI_Node down; // aynı sütundaki node'ları yukarıdan aşağıya bağlar
    
    public MAHMUT_MURAT_SANLI_Node(int value,int row,int col){
        this.value = value;
        this.row=row;
        this.col = col;
        
        this.next=null;
        this.down=null;
    }
}
