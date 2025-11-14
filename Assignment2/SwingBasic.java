/*
import javax.swing.*;

public class SwingBasic
{
    public static void main(String[] args)
    {
        JFrame frame=new JFrame();

        frame.setBounds(100,100,600,600);
        frame.setVisible(true);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
*/
import javax.swing.*;
import java.awt.event.*;

public class SwingBasic {
    public static void main(String[] args) {
        JFrame frame = new JFrame();

        frame.setBounds(100, 100, 600, 600);
        frame.setVisible(true);

        // Add a WindowListener to handle window closing event
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                // Handle window closing event here
                // You can add any additional cleanup code before closing the window
                System.exit(0); // Terminate the program
            }
        });

        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
    }
}
