package com.market.page;

import javax.swing.*;
import javax.swing.table.*;
import com.market.cart.Cart;
import com.market.cart.CartItem;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class CartItemListPage extends JPanel {

    JTable cartTable;
    Object[] tableHeader = { "도서ID", "도서명", "단가", "수량", "총가격", "즐겨찾기" };
    Cart mCart;
    public static int mSelectRow = -1;

    public CartItemListPage(JPanel panel, Cart cart) {
        this.mCart = cart;
        Font ft = new Font("함초롬돋움", Font.BOLD, 15);
        this.setLayout(null);

        Rectangle rect = panel.getBounds();
        this.setPreferredSize(rect.getSize());

        // 책 패널 (JTable)
        JPanel bookPanel = new JPanel();
        bookPanel.setBounds(0, 0, 1000, 400);
        add(bookPanel);

        // JTable 초기 세팅
        cartTable = new JTable();
        JScrollPane scrollPane = new JScrollPane(cartTable);
        scrollPane.setBounds(0, 0, 980, 350);
        bookPanel.setLayout(null);
        bookPanel.add(scrollPane);

        // 총금액 표시
        JPanel totalPricePanel = new JPanel();
        totalPricePanel.setBounds(0, 400, 1000, 50);
        JLabel totalPricelabel = new JLabel();
        totalPricelabel.setFont(ft);
        totalPricePanel.add(totalPricelabel);
        add(totalPricePanel);

        // 버튼 패널
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setBounds(0, 450, 1000, 50);
        add(buttonPanel);

        JButton clearButton = new JButton("장바구니 비우기");
        clearButton.setFont(ft);
        buttonPanel.add(clearButton);

        JButton removeButton = new JButton("선택 항목 삭제");
        removeButton.setFont(ft);
        buttonPanel.add(removeButton);

        JButton refreshButton = new JButton("장바구니 새로 고침");
        refreshButton.setFont(ft);
        buttonPanel.add(refreshButton);

        JButton plusButton = new JButton("+");
        plusButton.setFont(ft);
        buttonPanel.add(plusButton);

        JButton minusButton = new JButton("-");
        minusButton.setFont(ft);
        buttonPanel.add(minusButton);

        JButton favoriteViewButton = new JButton("즐겨찾기 보기");
        favoriteViewButton.setFont(ft);
        buttonPanel.add(favoriteViewButton);

        final boolean[] showingFavorites = {false}; // 즐겨찾기 보기 상태
        favoriteViewButton.addActionListener((ActionEvent e) -> {
            showingFavorites[0] = !showingFavorites[0];
            if (showingFavorites[0]) {
                favoriteViewButton.setText("전체보기");
            } else {
                favoriteViewButton.setText("즐겨찾기 보기");
            }
            refreshTable(totalPricelabel, showingFavorites[0]);
        });

        // JTable 클릭시 선택 행 저장
        cartTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int row = cartTable.getSelectedRow();
                mSelectRow = row;
            }
        });

        // 초기 테이블 업데이트
        refreshTable(totalPricelabel);

        // 장바구니 비우기
        clearButton.addActionListener((ActionEvent e) -> {
            if (mCart.mCartCount == 0) {
                JOptionPane.showMessageDialog(this, "장바구니에 항목이 없습니다");
            } else {
                int confirm = JOptionPane.showConfirmDialog(this, "장바구니의 모든 항목을 삭제하겠습니까?");
                if (confirm == 0) {
                    mCart.deleteBook();
                    refreshTable(totalPricelabel);
                }
            }
        });

        // 선택 항목 삭제
        removeButton.addActionListener((ActionEvent e) -> {
            if (mCart.mCartCount == 0) {
                JOptionPane.showMessageDialog(this, "장바구니에 항목이 없습니다");
            } else if (mSelectRow == -1) {
                JOptionPane.showMessageDialog(this, "삭제할 항목을 선택하세요");
            } else {
                mCart.getmCartItem().remove(mSelectRow);
                mCart.mCartCount--;
                mSelectRow = -1;
                refreshTable(totalPricelabel, showingFavorites[0]);
            }
        });

        // 새로 고침
        refreshButton.addActionListener((ActionEvent e) -> refreshTable(totalPricelabel, showingFavorites[0]));

        // 수량 증가
        plusButton.addActionListener((ActionEvent e) -> {
            if (mSelectRow == -1) {
                JOptionPane.showMessageDialog(this, "수량을 변경할 항목을 선택하세요");
                return;
            }
            CartItem item = mCart.getmCartItem().get(mSelectRow);
            item.setQuantity(item.getQuantity() + 1);
            refreshTable(totalPricelabel, showingFavorites[0]);
        });

        // 수량 감소
        minusButton.addActionListener((ActionEvent e) -> {
            if (mSelectRow == -1) {
                JOptionPane.showMessageDialog(this, "수량을 변경할 항목을 선택하세요");
                return;
            }
            CartItem item = mCart.getmCartItem().get(mSelectRow);
            if (item.getQuantity() > 1) {
                item.setQuantity(item.getQuantity() - 1);
            } else {
                JOptionPane.showMessageDialog(this, "수량은 최소 1입니다");
            }
            refreshTable(totalPricelabel, showingFavorites[0]);
        });
    }

    private void refreshTable(JLabel totalPricelabel) {
        refreshTable(totalPricelabel, false);
    }

    private void refreshTable(JLabel totalPricelabel, boolean onlyFavorites) {
        ArrayList<CartItem> cartItem = mCart.getmCartItem();
        ArrayList<CartItem> displayList = new ArrayList<>();

        for (CartItem item : cartItem) {
            if (!onlyFavorites || item.isFavorite()) {
                displayList.add(item);
            }
        }

        Object[][] content = new Object[displayList.size()][tableHeader.length];
        int totalPrice = 0;
        for (int i = 0; i < displayList.size(); i++) {
            CartItem item = displayList.get(i);
            content[i][0] = item.getBookID();
            content[i][1] = item.getItemBook().getName();
            content[i][2] = item.getItemBook().getUnitPrice();
            content[i][3] = item.getQuantity();
            content[i][4] = item.getTotalPrice();
            content[i][5] = item.isFavorite() ? "♥" : "♡"; // 즐겨찾기 표시
            totalPrice += item.getTotalPrice();
        }

        DefaultTableModel tableModel = new DefaultTableModel(content, tableHeader) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 5; // 즐겨찾기 컬럼만 편집 가능
            }
        };

        cartTable.setModel(tableModel);
        cartTable.getColumn("즐겨찾기").setCellRenderer(new ButtonRenderer());
        cartTable.getColumn("즐겨찾기").setCellEditor(new ButtonEditor(new JCheckBox(), mCart, totalPricelabel));

        totalPricelabel.setText("총금액: " + totalPrice + " 원");
    }

    // 버튼 렌더러
    class ButtonRenderer extends JButton implements TableCellRenderer {
        public ButtonRenderer() {
            setOpaque(true);
        }
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                                                       boolean hasFocus, int row, int column) {
            setText((value == null) ? "♡" : value.toString());
            setFont(new Font("함초롬돋움", Font.BOLD, 18));
            setBorderPainted(false);
            setContentAreaFilled(false);
            return this;
        }
    }

    // 버튼 에디터
    class ButtonEditor extends DefaultCellEditor {
        protected JButton button;
        private boolean isPushed;
        private Cart mCart;
        private JLabel totalPriceLabel;
        private int row;

        public ButtonEditor(JCheckBox checkBox, Cart cart, JLabel totalPriceLabel) {
            super(checkBox);
            this.mCart = cart;
            this.totalPriceLabel = totalPriceLabel;
            button = new JButton();
            button.setOpaque(true);
            button.setFont(new Font("함초롬돋움", Font.BOLD, 18));
            button.setBorderPainted(false);
            button.setContentAreaFilled(false);
            button.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    fireEditingStopped();
                    CartItem item = mCart.getmCartItem().get(row);
                    item.setFavorite(!item.isFavorite()); // 토글
                    refreshTable(totalPriceLabel);
                }
            });
        }

        @Override
        public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
            this.row = row;
            button.setText((value == null) ? "♡" : value.toString());
            isPushed = true;
            return button;
        }

        @Override
        public Object getCellEditorValue() {
            isPushed = false;
            return button.getText();
        }
    }

    public static void main(String[] args) {
        // 샘플 데이터 추가
        Cart mCart = new Cart();
        JFrame frame = new JFrame();
        frame.setBounds(0, 0, 1000, 750);
        frame.setLayout(null);

        JPanel mPagePanel = new JPanel();
        mPagePanel.setBounds(0, 0, 1000, 750);
        frame.add(mPagePanel);

        mPagePanel.add(new CartItemListPage(mPagePanel, mCart));
        frame.setVisible(true);
    }
}
