package com.market.page;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

import com.market.bookitem.Book;
import com.market.bookitem.BookInIt;
import com.market.cart.Cart;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class CartAddItemPage extends JPanel {

    Cart mCart;
    JTable bookTable;
    DefaultTableModel tableModel;
    TableRowSorter<DefaultTableModel> sorter;
    JLabel imageLabel;
    ArrayList<Book> booklist;

    public CartAddItemPage(JPanel panel, Cart cart) {
        Font ft = new Font("함초롬돋움", Font.BOLD, 15);

        setLayout(null);
        Rectangle rect = panel.getBounds();
        setPreferredSize(rect.getSize());
        mCart = cart;

        booklist = BookInIt.getmBookList();

        // 테이블 헤더 및 내용
        Object[] tableHeader = { "도서ID", "도서명", "가격", "저자", "설명", "분야", "출판일" };
        Object[][] content = new Object[booklist.size()][tableHeader.length];
        for (int i = 0; i < booklist.size(); i++) {
            Book bookitem = booklist.get(i);
            content[i][0] = bookitem.getBookId();
            content[i][1] = bookitem.getName();
            content[i][2] = bookitem.getUnitPrice();
            content[i][3] = bookitem.getAuthor();
            content[i][4] = bookitem.getDescription();
            content[i][5] = bookitem.getCategory();
            content[i][6] = bookitem.getReleaseDate();
        }

        // JTable 설정
        tableModel = new DefaultTableModel(content, tableHeader);
        bookTable = new JTable(tableModel);
        sorter = new TableRowSorter<>(tableModel);
        bookTable.setRowSorter(sorter);

        JScrollPane scrollPane = new JScrollPane(bookTable);
        scrollPane.setBounds(350, 50, 620, 400);
        add(scrollPane);

        // 검색 필드
        JLabel searchLabel = new JLabel("검색: ");
        searchLabel.setFont(ft);
        searchLabel.setBounds(20, 10, 50, 30);
        add(searchLabel);

        JTextField searchField = new JTextField();
        searchField.setFont(ft);
        searchField.setBounds(70, 10, 250, 30);
        add(searchField);

        searchField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                String text = searchField.getText();
                if (text.trim().length() == 0) {
                    sorter.setRowFilter(null);
                } else {
                    sorter.setRowFilter(RowFilter.regexFilter("(?i)" + text, 0, 1, 3));
                }
            }
        });

        // 이미지 패널
        JPanel imagePanel = new JPanel();
        imagePanel.setBounds(20, 50, 300, 400);
        imageLabel = new JLabel();
        imagePanel.add(imageLabel);
        add(imagePanel);

        // 테이블 클릭 시 이미지 변경
        bookTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = bookTable.getSelectedRow();
                if (row == -1) return;
                int modelRow = bookTable.convertRowIndexToModel(row);
                String bookId = (String) tableModel.getValueAt(modelRow, 0);

                // 이미지 파일 불러오기
                ImageIcon imageBook = new ImageIcon("./images/" + bookId + ".jpg");
                imageBook.setImage(imageBook.getImage().getScaledInstance(250, 300, Image.SCALE_SMOOTH));
                imageLabel.setIcon(imageBook);
            }
        });

        // 장바구니 담기 버튼
        JButton addButton = new JButton("장바구니에 담기");
        addButton.setFont(ft);
        addButton.setBounds(200, 470, 200, 40);
        add(addButton);

        addButton.addActionListener(e -> {
            int selectedRow = bookTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "책을 선택하세요");
                return;
            }
            int modelRow = bookTable.convertRowIndexToModel(selectedRow);
            Book selectedBook = booklist.get(modelRow);

            if (!mCart.isCartInBook(selectedBook.getBookId())) {
                mCart.insertBook(selectedBook);
                JOptionPane.showMessageDialog(this, "장바구니에 추가되었습니다.");
            } else {
                JOptionPane.showMessageDialog(this, "이미 장바구니에 있습니다.");
            }
        });
    }
}
