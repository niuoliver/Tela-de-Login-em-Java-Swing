package login;

import javax.swing.*;

public class hello_world {
    JFrame frame = new JFrame();
    JLabel label = new JLabel("Hello World!");

    public hello_world(){
        label.setBounds(210, 210, 200, 35);
        frame.add(label);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(420, 420);
        frame.setLayout(null);
        frame.setVisible(true);
    }
}
