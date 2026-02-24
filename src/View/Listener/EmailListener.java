package View.Listener;

import Business.EmailBusiness;
import View.Panel.MainFrame;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class EmailListener implements ActionListener {

    public final static String SEND_BTN = "send_btn";

    private MainFrame frame;

    private JTextField fieldSubject;

    private JTextArea textAreaMessage;

    private JComboBox comboBoxTo;

    public EmailListener(MainFrame frame, JComboBox comboBoxTo, JTextField fieldSubject, JTextArea textAreaMessage) {
        this.frame = frame;
        this.comboBoxTo = comboBoxTo;
        this.fieldSubject = fieldSubject;
        this.textAreaMessage = textAreaMessage;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String action = e.getActionCommand();
        if (SEND_BTN.equals(action)) {
            String to = (String) comboBoxTo.getSelectedItem();
            String subject = fieldSubject.getText();
            String body = textAreaMessage.getText();
            System.out.println(to);
            System.out.println(subject);
            System.out.println(body);
            EmailBusiness emailBusiness = new EmailBusiness(to, subject, body);
            emailBusiness.sendEmail();
        }
    }
}
