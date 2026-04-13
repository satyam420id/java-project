import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class FeedbackSystem {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Student Feedback Portal");
        frame.setSize(400,400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout());

        JLabel title = new JLabel("Student Feedback Form");

        JLabel nameLabel = new JLabel("Name:");
        JTextField nameField = new JTextField(20);

        JLabel emailLabel = new JLabel("Email:");
        JTextField emailField = new JTextField(20);

        JLabel feedbackLabel = new JLabel("Feedback:");
        JTextArea feedbackArea = new JTextArea(5,20);

        JButton submitButton = new JButton("Submit Feedback");
        JButton viewButton = new JButton("View Feedback");

        frame.add(title);
        frame.add(nameLabel);
        frame.add(nameField);
        frame.add(emailLabel);
        frame.add(emailField);
        frame.add(feedbackLabel);
        frame.add(feedbackArea);
        frame.add(submitButton);
        frame.add(viewButton);

        submitButton.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                try{
                    FileWriter fw = new FileWriter("feedback.txt", true);

                    fw.write(nameField.getText()+" | "+
                             emailField.getText()+" | "+
                             feedbackArea.getText()+"\n");

                    fw.close();

                    JOptionPane.showMessageDialog(frame,"Feedback Saved!");

                    nameField.setText("");
                    emailField.setText("");
                    feedbackArea.setText("");

                }catch(Exception ex){
                    System.out.println(ex);
                }
            }
        });

        viewButton.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                try{
                    BufferedReader br = new BufferedReader(new FileReader("feedback.txt"));

                    String line;
                    String data="";

                    while((line=br.readLine())!=null){
                        data += line+"\n";
                    }

                    br.close();

                    JTextArea area = new JTextArea(data);
                    JOptionPane.showMessageDialog(frame,new JScrollPane(area),"All Feedback",JOptionPane.INFORMATION_MESSAGE);

                }catch(Exception ex){
                    System.out.println(ex);
                }
            }
        });

        frame.setVisible(true);
    }
}