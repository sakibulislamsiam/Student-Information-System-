import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Student extends JFrame implements ActionListener {
    private JLabel label1, label2, label3, label4, label5;
    private  JTextField textF1, textF2, textF3, textF4;
    private JButton abbB,updateB, deleteB, clearB,saveB,historyB,deleteHistoryB;
    private Container container;
    private JTable table1,table2;
    private DefaultTableModel tModel1,tModel2;
    private JScrollPane scroll1,scroll2;
    private  Font font1,font2,font3;

    private String[] col={"Name","ID","Phone","CGPA"};
    private String[] rows=new String[4];


    Student(){
        components();
    }

    public void components(){
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1050,900);
        setLocationRelativeTo(null);
        setTitle("Student Information Table");


        container =this.getContentPane();
        container.setLayout(null);
        container.setBackground(Color.ORANGE);

        font1=new Font("Apple Chancery",Font.BOLD,30);
        font2=new Font("Apple Chancery",Font.BOLD,18);
        font3=new Font("Arial",Font.BOLD,20);

        label1 =new JLabel("Student Information");
        label1.setBounds(400,20,400,50);
        label1.setFont(font1);
        container.add(label1);

        label2 =new JLabel("Name");
        label2.setBounds(10,100,50,50);
        label2.setFont(font2);
        container.add(label2);

        textF1 =new JTextField();
        textF1.setBounds(70,100,200,50);
        textF1.setFont(font3);
        container.add(textF1);

        abbB =new JButton("Add");
        abbB.setBounds(300,100,80,40);
        abbB.setFont(font3);
        container.add(abbB);

        label3 =new JLabel("ID");
        label3.setBounds(10,160,50,50);
        label3.setFont(font2);
        container.add(label3);

        textF2 =new JTextField();
        textF2.setBounds(70,160,200,50);
        textF2.setFont(font3);
        container.add(textF2);

        updateB =new JButton("Update");
        updateB.setBounds(300,145,80,40);
        updateB.setFont(font3);
        container.add(updateB);

        label4 =new JLabel("Phone");
        label4.setBounds(10,220,50,50);
        label4.setFont(font2);
        container.add(label4);

        textF3 =new JTextField();
        textF3.setBounds(70,220,200,50);
        textF3.setFont(font3);
        container.add(textF3);

        deleteB =new JButton("Delete");
        deleteB.setBounds(300,190,80,40);
        deleteB.setFont(font3);
        container.add(deleteB);

        label5 =new JLabel("CGPA");
        label5.setBounds(10,280,50,50);
        label5.setFont(font2);
        container.add(label5);

        textF4 =new JTextField();
        textF4.setBounds(70,280,200,50);
        textF4.setFont(font3);
        container.add(textF4);

        clearB =new JButton("Clear");
        clearB.setBounds(300,235,80,40);
        clearB.setFont(font3);
        container.add(clearB);

        saveB = new JButton("Save");
        saveB.setBounds(300, 280, 80, 40);
        saveB.setFont(font3);
        container.add(saveB);

        historyB = new JButton("History");
        historyB.setBounds(550, 330, 80, 40);
        historyB.setFont(font3);
        container.add(historyB);

        deleteHistoryB = new JButton("Delete");
        deleteHistoryB.setBounds(630, 330, 130, 40);
        deleteHistoryB.setFont(font3);
        container.add(deleteHistoryB);


        table1 = new JTable();
        tModel1 =new DefaultTableModel();
        tModel1.setColumnIdentifiers(col);
        table1.setModel(tModel1);
        table1.setSelectionBackground(Color.BLUE);
        table1.setBackground(Color.pink);
        table1.setRowHeight(30);

        scroll1 = new JScrollPane(table1);
        scroll1.setBounds(20, 380, 500, 470);
        container.add(scroll1);

        table2 = new JTable();
        tModel2 =new DefaultTableModel();
        tModel2.setColumnIdentifiers(col);
        table2.setModel(tModel2);
        table2.setSelectionBackground(Color.green);
        table2.setBackground(Color.pink);
        table2.setRowHeight(30);

        scroll2 = new JScrollPane(table2);
        scroll2.setBounds(540, 380, 500, 470);
        container.add(scroll2);

        abbB.addActionListener(this);
        clearB.addActionListener(this);
        deleteB.addActionListener(this);
        updateB.addActionListener(this);
        saveB.addActionListener(this);
        historyB.addActionListener(this);
        deleteHistoryB.addActionListener(this);


        table1.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent me) {
                int num = table1.getSelectedRow();
                String t11= tModel1.getValueAt(num,0).toString();
                String t22= tModel1.getValueAt(num,1).toString();
                String t33= tModel1.getValueAt(num,2).toString();
                String t44= tModel1.getValueAt(num,3).toString();

                textF1.setText(t11);
                textF2.setText(t22);
                textF3.setText(t33);
                textF4.setText(t44);
            }
        });

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()== abbB){
            rows[0]= textF1.getText();
            rows[1]= textF2.getText();
            rows[2]= textF3.getText();
            rows[3]= textF4.getText();

            tModel1.addRow(rows);
        }
        else if(e.getSource()== clearB){
            textF1.setText("");
            textF2.setText("");
            textF3.setText("");
            textF4.setText("");
        }
        else if(e.getSource()== deleteB){
            int num=table1.getSelectedRow();
            if(num>=0){
                tModel1.removeRow(num);}
            else{JOptionPane.showMessageDialog(null,"No row selected or existed");}

        }
        else if(e.getSource()== updateB){
            int num1=table1.getSelectedRow();

            String name1= textF1.getText();
            String id1= textF2.getText();
            String phn1= textF3.getText();
            String cgpa1= textF4.getText();

            tModel1.setValueAt(name1,num1,0);
            tModel1.setValueAt(id1,num1,1);
            tModel1.setValueAt(phn1,num1,2);
            tModel1.setValueAt(cgpa1,num1,3);

        }
        else if(e.getSource() == saveB){
            try {
                java.io.PrintWriter writer = new java.io.PrintWriter("students.txt");
                for (int i = 0; i < tModel1.getRowCount(); i++) {
                    for (int j = 0; j < tModel1.getColumnCount(); j++) {
                        writer.print(tModel1.getValueAt(i, j));
                        if (j < tModel1.getColumnCount() - 1) writer.print(",");
                    }
                    writer.println();
                }
                writer.close();
                JOptionPane.showMessageDialog(this, "Saved to file.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error saving file.");
            }
        }
        else if(e.getSource() == historyB){
            try {
                java.util.Scanner scanner = new java.util.Scanner(new java.io.File("students.txt"));
                tModel2.setRowCount(0); // Clear table
                while (scanner.hasNextLine()) {
                    String line = scanner.nextLine();
                    String[] data = line.split(",");
                    tModel2.addRow(data);
                }
                scanner.close();
                JOptionPane.showMessageDialog(this, "History loaded.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "No saved file found.");
            }
        }
        else if (e.getSource() == deleteHistoryB) {
            int selectedRow = table2.getSelectedRow();

            if (selectedRow >= 0) {
                tModel2.removeRow(selectedRow);
                try {
                    java.io.PrintWriter writer = new java.io.PrintWriter("students.txt");
                    for (int i = 0; i < tModel2.getRowCount(); i++) {
                        for (int j = 0; j < tModel2.getColumnCount(); j++) {
                            writer.print(tModel2.getValueAt(i, j));
                            if (j < tModel2.getColumnCount() - 1) writer.print(",");
                        }
                        writer.println();
                    }
                    writer.close();
                    JOptionPane.showMessageDialog(this, "Row deleted from history.");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Error updating file.");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Please select a row from the history table.");
            }
        }

    }

}

