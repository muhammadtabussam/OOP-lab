
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.table.DefaultTableModel;
import java.io.*;
public class Ticket {
    private String name;
    private String address;
    private String mobileNumber;
    private String email;
    private String time;
    private String date;
    private String ticketNumber;
    public Ticket(String name, String address, String mobileNumber, String email, String time, String date,String ticketNumber) {
        this.name = name;
        this.address = address;
        this.mobileNumber = mobileNumber;
        this.email = email;
        this.time = time;
        this.date = date;
        this.ticketNumber = ticketNumber;
    }

    @Override
    public String toString() {
        return "Name: " + name + "\nAddress: " + address + "\nMobile Number: " + mobileNumber +
               "\nEmail: " + email + "\nTime: " + time + "\nDate: " + date + "\nTicket Number: " + ticketNumber;
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ticket Management");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(350, 350);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(9, 3));

        JLabel nameLabel = new JLabel("Name:");
        JTextField nameField = new JTextField();

        JLabel addressLabel = new JLabel("Address:");
        JTextField addressField = new JTextField();

        JLabel mobileNumberLabel = new JLabel("Mobile Number:");
        JTextField mobileNumberField = new JTextField();

        JLabel emailLabel = new JLabel("Email:");
        JTextField emailField = new JTextField();

        JLabel timeLabel = new JLabel("Time:");
        JTextField timeField = new JTextField();

        JLabel dateLabel = new JLabel("Date:");
        JTextField dateField = new JTextField();
        JLabel ticketNumberLabel = new JLabel("Ticket Number:");
        JTextField ticketNumberField = new JTextField();
        JButton submitButton = new JButton("Submit");
        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = nameField.getText();
                String address = addressField.getText();
                String mobileNumber = mobileNumberField.getText();
                String email = emailField.getText();
                String time = timeField.getText();
                String date = dateField.getText();


                String ticketNumber = ticketNumberField.getText();
                Ticket ticket = new Ticket(name, address, mobileNumber, email, time, date, ticketNumber);
                JOptionPane.showMessageDialog(frame, "Ticket Created:\n" + ticket.toString());
            }
        });

        panel.add(nameLabel);
        panel.add(nameField);
        panel.add(addressLabel);
        panel.add(addressField);
        panel.add(mobileNumberLabel);
        panel.add(mobileNumberField);
        panel.add(emailLabel);
        panel.add(emailField);
        panel.add(timeLabel);
        panel.add(timeField);
        panel.add(dateLabel);
        panel.add(dateField);
        panel.add(ticketNumberLabel);
        panel.add(ticketNumberField);
        panel.add(submitButton);

        frame.add(panel);
        frame.setVisible(true);
    }
}


