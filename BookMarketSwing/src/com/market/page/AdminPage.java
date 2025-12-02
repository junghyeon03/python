package com.market.page;

import javax.swing.*;
import java.awt.*;
import java.io.FileWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.ArrayList;
import com.market.bookitem.BookInIt;
import com.market.bookitem.Book;

public class AdminPage extends JPanel {

    public AdminPage(JPanel panel) {

        Font ft = new Font("함초롬돋움", Font.BOLD, 15);

        setLayout(null);

        Rectangle rect = panel.getBounds();
        setPreferredSize(rect.getSize());

        Date date = new Date();
        SimpleDateFormat formatter = new SimpleDateFormat("yyMMddhhmmss");
        String strDate = formatter.format(date);

        // ISBN 패널
        JPanel idPanel = new JPanel();
        idPanel.setBounds(100, 0, 700, 50);
        JLabel idLabel = new JLabel("도서ID : ");
        idLabel.setFont(ft);
        JLabel idTextField = new JLabel("ISBN" + strDate);
        idTextField.setFont(ft);
        idTextField.setPreferredSize(new Dimension(290, 50));
        idPanel.add(idLabel);
        idPanel.add(idTextField);
        add(idPanel);

        // 도서명
        JPanel namePanel = new JPanel();
        namePanel.setBounds(100, 50, 700, 50);
        JLabel nameLabel = new JLabel("도서명 : ");
        nameLabel.setFont(ft);
        JTextField nameTextField = new JTextField(20);
        nameTextField.setFont(ft);
        namePanel.add(nameLabel);
        namePanel.add(nameTextField);
        add(namePanel);

        // 가격
        JPanel pricePanel = new JPanel();
        pricePanel.setBounds(100, 100, 700, 50);
        JLabel priceLabel = new JLabel("가격 : ");
        priceLabel.setFont(ft);
        JTextField priceTextField = new JTextField(20);
        priceTextField.setFont(ft);
        pricePanel.add(priceLabel);
        pricePanel.add(priceTextField);
        add(pricePanel);

        // 저자
        JPanel authorPanel = new JPanel();
        authorPanel.setBounds(100, 150, 700, 50);
        JLabel authorLabel = new JLabel("저자 : ");
        authorLabel.setFont(ft);
        JTextField authorTextField = new JTextField(20);
        authorTextField.setFont(ft);
        authorPanel.add(authorLabel);
        authorPanel.add(authorTextField);
        add(authorPanel);

        // 설명
        JPanel descPanel = new JPanel();
        descPanel.setBounds(100, 200, 700, 50);
        JLabel descLabel = new JLabel("설명 : ");
        descLabel.setFont(ft);
        JTextField descTextField = new JTextField(20);
        descTextField.setFont(ft);
        descPanel.add(descLabel);
        descPanel.add(descTextField);
        add(descPanel);

        // 분야
        JPanel categoryPanel = new JPanel();
        categoryPanel.setBounds(100, 250, 700, 50);
        JLabel categoryLabel = new JLabel("분야 : ");
        categoryLabel.setFont(ft);
        JTextField categoryTextField = new JTextField(20);
        categoryTextField.setFont(ft);
        categoryPanel.add(categoryLabel);
        categoryPanel.add(categoryTextField);
        add(categoryPanel);

        // 출판일
        JPanel datePanel = new JPanel();
        datePanel.setBounds(100, 300, 700, 50);
        JLabel dateLabel = new JLabel("출판일 : ");
        dateLabel.setFont(ft);
        JTextField dateTextField = new JTextField(20);
        dateTextField.setFont(ft);
        datePanel.add(dateLabel);
        datePanel.add(dateTextField);
        add(datePanel);

        // 버튼 패널
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBounds(100, 350, 700, 50);
        add(buttonPanel);

        JButton okButton = new JButton("추가");
        okButton.setFont(ft);
        buttonPanel.add(okButton);

        JButton noButton = new JButton("취소");
        noButton.setFont(ft);
        buttonPanel.add(noButton);

        // 추가 버튼 클릭
        okButton.addActionListener(e -> {
            String id = idTextField.getText();
            ArrayList<Book> bookList = BookInIt.getmBookList();

            // 중복 ISBN 체크
            boolean isDuplicate = false;
            for (Book b : bookList) {
                if (b.getBookId().equals(id)) {
                    isDuplicate = true;
                    break;
                }
            }

            if (isDuplicate) {
                JOptionPane.showMessageDialog(okButton, "중복된 ISBN입니다.");
                return;
            }

            try {
                FileWriter fw = new FileWriter("book.txt", true);
                fw.write(id.trim() + "\n");
                fw.write(nameTextField.getText().trim() + "\n");
                fw.write(priceTextField.getText().trim() + "\n");
                fw.write(authorTextField.getText().trim() + "\n");
                fw.write(descTextField.getText().trim() + "\n");
                fw.write(categoryTextField.getText().trim() + "\n");
                fw.write(dateTextField.getText().trim() + "\n");
                fw.close();

                JOptionPane.showMessageDialog(okButton, "새 도서 정보가 저장되었습니다");

                // 초기화 및 ISBN 재생성
                String newDate = formatter.format(new Date());
                idTextField.setText("ISBN" + newDate);
                nameTextField.setText("");
                priceTextField.setText("");
                authorTextField.setText("");
                descTextField.setText("");
                categoryTextField.setText("");
                dateTextField.setText("");

            } catch (Exception ex) {
                System.out.println(ex);
            }
        });

        // 취소 버튼 클릭
        noButton.addActionListener(e -> {
            nameTextField.setText("");
            priceTextField.setText("");
            authorTextField.setText("");
            descTextField.setText("");
            categoryTextField.setText("");
            dateTextField.setText("");
        });
    }
}
