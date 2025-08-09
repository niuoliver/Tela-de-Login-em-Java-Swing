package login;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;

import javax.swing.*;

public class loginScreen implements ActionListener{

    JFrame frame = new JFrame();
    JButton login_btn = new JButton("LOGIN");
    JButton reset_btn = new JButton("RESET");
    JTextField user = new JTextField();
    JPasswordField password = new JPasswordField();

    JLabel userID = new JLabel("User ID:");
    JLabel userPassWord = new JLabel("User PassWord:");
    JLabel message = new JLabel();

    HashMap<String, String> log_copy = new HashMap<String, String>();

    public loginScreen(HashMap<String, String> loginInfo){
        log_copy = loginInfo;

        userID.setBounds(50, 100, 75, 25);
        userPassWord.setBounds(50, 150, 75, 25);
        frame.add(userID);
        frame.add(userPassWord);

        message.setBounds(125, 250, 250, 35);
        frame.add(message);

        user.setBounds(125, 100, 250, 25);
        password.setBounds(125, 150, 250, 25);
        frame.add(user);
        frame.add(password);

        login_btn.setBounds(125, 200, 100, 25);
        login_btn.addActionListener(this);
        login_btn.setFocusable(false);
    
        reset_btn.setBounds(225, 200, 100, 25);
        reset_btn.addActionListener(this);
        reset_btn.setFocusable(false);

        frame.add(login_btn);
        frame.add(reset_btn);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(420, 420);
        frame.setLayout(null);
        frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == reset_btn){
            user.setText("");
            password.setText("");
        }
        if(e.getSource() == login_btn){
            String user_copy = user.getText();
            String password_copy = String.valueOf(password.getPassword());

            if(log_copy.containsKey(user_copy)){
                if(log_copy.get(user_copy).equals(password_copy)){
                    message.setText("Login successful.");
                    frame.dispose();
                    hello_world hWorld = new hello_world();
                }else{
                    message.setText("Wrong password.");
                }
            }else{
                message.setText("User name not found.");
            }
        }
    }
}
