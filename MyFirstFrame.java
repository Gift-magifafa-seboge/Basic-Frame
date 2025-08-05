/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ac.za.tut;

import java.awt.Color;
import javax.swing.JFrame;
import static javax.swing.WindowConstants.EXIT_ON_CLOSE;

/**
 *
 * @author User
 */
public class MyFirstFrame extends JFrame {
    public MyFirstFrame(){
    
    setTitle("My First GUI");
    setDefaultCloseOperation(EXIT_ON_CLOSE);
    setSize(500, 500);
    setForeground(Color.GREEN);
    setResizable(true);
    setVisible(true);
}
    
}
