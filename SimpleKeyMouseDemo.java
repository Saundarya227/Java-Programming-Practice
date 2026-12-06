import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class SimpleKeyMouseDemo extends JFrame implements KeyListener,MouseListener{
JLabel label;

SimpleKeyMouseDemo(){

label=new JLabel("Perform any key and mouse action",JLabel.CENTER);

add(label);

setTitle("Key and Mouse Event Demo");
setSize(400,300);
setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
setVisible(true);

addKeyListener(this);
addMouseListener(this);
setFocusable(true);
requestFocusInWindow();
}

public void keyPressed(KeyEvent e){
label.setText("Key Pressed:"+e.getKeyChar());
}

public void keyReleased(KeyEvent e){
label.setText("Key Released:"+e.getKeyChar());
}

public void keyTyped(KeyEvent e){
label.setText("Key Typed:"+e.getKeyChar());
}

public void mouseClicked(MouseEvent e){
label.setText("Mouse Clicked at:"+e.getX()+","+e.getY());
}

public void mousePressed(MouseEvent e){}

public void mouseReleased(MouseEvent e){}

public void mouseEntered(MouseEvent e){
label.setText("Mouse Entered Window");
}

public void mouseExited(MouseEvent e){
label.setText("Mouse Exited Window");
}

public static void main(String [] args){
 new SimpleKeyMouseDemo();
}
}







