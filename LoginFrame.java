import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class LoginFrame extends JFrame {
    private JLabel label1,label2, label3;
    private JTextField textF;
    private JPasswordField passwordF;
    private JButton loginB, clearB;
    private Container container;
    private Font font;

    LoginFrame() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1050, 900);
        setLocationRelativeTo(null);
        setTitle("Login Frame");

        container = this.getContentPane();
        container.setLayout(null);
        container.setBackground(Color.orange);
        font = new Font("Apple Chancery", Font.BOLD, 20);

        label1 = new JLabel("Authority Registered");
        label1.setBounds(400, 20, 400, 50);
        label1.setFont(font);
        container.add(label1);

        label2 = new JLabel("User Name : ");
        label2.setBounds(290, 200, 150, 50);
        label2.setFont(font);
        container.add(label2);

        label3 = new JLabel("Password : ");
        label3.setBounds(290, 270, 200, 50);
        label3.setFont(font);
        container.add(label3);

        textF = new JTextField();
        textF.setFont(font);
        textF.setBounds(400, 200, 300, 50);
        container.add(textF);

        passwordF = new JPasswordField();
        passwordF.setFont(font);
        passwordF.setBounds(400, 270, 300, 50);
        container.add(passwordF);

        loginB = new JButton("Login");
        loginB.setBounds(420, 340, 90, 50);
        loginB.setFont(font);
        container.add(loginB);

        clearB = new JButton("Clear");
        clearB.setBounds(520, 340, 90, 50);
        clearB.setFont(font);
        container.add(clearB);

        clearB.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                textF.setText(" ");
                passwordF.setText("");
            }

        });

        loginB.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String userName = textF.getText();
                String password = passwordF.getText();
                if (userName.equals("Sakib") && password.equals("1100")) {
                    JOptionPane.showMessageDialog(null, "Login Succecfull");
                    Student frame1 = new Student();
                    frame1.setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid Username or Password");
                }


            }


        });


    }
}





