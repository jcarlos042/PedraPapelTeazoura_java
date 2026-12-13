/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View;
import  javax.swing.JFrame;
/**
 *
 * @author dell
 */

public class MainFrame extends JFrame {
    public MainFrame()
    {
                setTitle("||PEDRA PAPEL TESOURA ||@C2B");
                setSize(600, 600);
                setDefaultCloseOperation(EXIT_ON_CLOSE);
                setLocationRelativeTo(null);
                add(new GamePanel());
    }
}
