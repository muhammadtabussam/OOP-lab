
import javax.swing.*;
import java.awt.event.*;
public class form {
    public static void main(String[] args) {
      JMenuBar mb = new JMenuBar();
      JMenu m1 = new JMenu("File");
        JMenu m2 = new JMenu("Edit");
        JMenu m3 = new JMenu("source");
        JMenu m4 = new JMenu("selection");
        JMenu m5 = new JMenu("run");
        JMenuItem item1 = new JMenuItem("new");
        JMenuItem item2 = new JMenuItem("open");
        JMenuItem item3 = new JMenuItem("save");
        JMenuItem item4 = new JMenuItem("save as");
        JMenuItem item5 = new JMenuItem("exit");
        JMenuItem item6 = new JMenuItem("cut");
        JMenuItem item7 = new JMenuItem("copy");
        JMenuItem item8 = new JMenuItem("paste");
        JMenuItem item9 = new JMenuItem("select all");
        JMenuItem item10 = new JMenuItem("find");
        m1.add(item1);
        m1.add(item2);  
        m1.add(item3);
        m1.add(item4);
        m3.add(item5);
        m2.add(item6);
        m2.add(item7);  
        m2.add(item8);
        m4.add(item9);
        m4.add(item10);
    
        JFrame f = new JFrame("menu bar example");
        mb.add(m1);
        mb.add(m2);
        mb.add(m3);
        mb.add(m4);
        mb.add(m5);
        f.setJMenuBar(mb);
        f.setSize(400, 400);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    

        
    }
    
}
