package com.market.page;

import com.market.member.Admin;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class AdminLoginDialog extends JDialog {

    JTextField pwField, idField;
    public boolean isLogin = false;

    public AdminLoginDialog(JFrame frame, String str) {
        super(frame, "관리자 로그인", true);

        Font ft = new Font("함초롬돋움", Font.BOLD, 15);

        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        setLocation((screenSize.width - 400) / 2, (screenSize.height - 300) / 2);
        setSize(400, 300);
        setLayout(null);

        JPanel titlePanel = new JPanel();
        titlePanel.setBounds(0, 20, 400, 50);
        add(titlePanel);
        JLabel titleLabel = new JLabel("관리자 로그인");
        titleLabel.setFont(new Font("함초롬돋움", Font.BOLD, 20));
        titlePanel.add(titleLabel);

        JPanel idPanel = new JPanel();
        idPanel.setBounds(0, 70, 400, 50);
        add(idPanel);
        JLabel idLabel = new JLabel("아이디 : ");
        idLabel.setFont(ft);
        idField = new JTextField(10);
        idField.setFont(ft);
        idPanel.add(idLabel);
        idPanel.add(idField);

        JPanel pwPanel = new JPanel();
        pwPanel.setBounds(0, 120, 400, 50);
        add(pwPanel);
        JLabel pwLabel = new JLabel("비밀번호 : ");
        pwLabel.setFont(ft);
        pwField = new JTextField(10);
        pwField.setFont(ft);
        pwPanel.add(pwLabel);
        pwPanel.add(pwField);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBounds(0, 170, 400, 50);
        add(buttonPanel);
        JButton okButton = new JButton("확인");
        okButton.setFont(ft);
        buttonPanel.add(okButton);

        JButton cancelBtn = new JButton("취소");
        cancelBtn.setFont(ft);
        buttonPanel.add(cancelBtn);

        okButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                Admin admin = new Admin("", -1); // 실제 admin 데이터는 필요에 따라 수정
                if (admin.getId().equals(idField.getText()) && admin.getPassword().equals(pwField.getText())) {
                    isLogin = true;
                    dispose();
                } else
                    JOptionPane.showMessageDialog(okButton, "아이디 또는 비밀번호가 잘못되었습니다");
            }
        });

        cancelBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                isLogin = false;
                dispose();
            }
        });
    }
}
