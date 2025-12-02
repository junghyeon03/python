package com.market.main;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;

import com.market.member.UserInIt;

public class GuestWindow extends JFrame {

    private JTextField nameField;
    private JTextField phoneField;
    private BufferedImage backgroundImage;

    // UI 컴포넌트
    private JLabel nameLabel, phoneLabel, logoLabel;
    private JButton enterButton;

    // 크기
    private final int fieldWidth = 350;
    private final int fieldHeight = 35;

    public GuestWindow(String title, int x, int y, int width, int height) {

        // 기본 설정
        setTitle("고객 정보 입력");
        setBounds(x, y, width, height);
        setResizable(true);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        try {
            backgroundImage = ImageIO.read(new File("./images/shop.png"));
            setIconImage(new ImageIcon("./images/shop.png").getImage());
        } catch (IOException e) {
            System.err.println("이미지를 불러올 수 없습니다.");
        }

        // 배경 패널
        BackgroundPanel bgPanel = new BackgroundPanel();
        bgPanel.setLayout(null);
        setContentPane(bgPanel);

        Font font = new Font("함초롬돋움", Font.BOLD, 18);

        // 로고
        logoLabel = new JLabel("BookMarket");
        logoLabel.setFont(new Font("함초롬돋움", Font.BOLD, 34));
        logoLabel.setForeground(Color.BLACK);
        bgPanel.add(logoLabel);

        // 이름
        nameLabel = new JLabel("이름");
        nameLabel.setFont(font);
        nameField = new JTextField();
        nameField.setFont(font);

        // 전화번호
        phoneLabel = new JLabel("전화번호");
        phoneLabel.setFont(font);
        phoneField = new JTextField();
        phoneField.setFont(font);

        // 쇼핑하기 버튼 (기존 디자인 유지)
        enterButton = new JButton(" 쇼핑하기");
        enterButton.setFont(new Font("함초롬돋움", Font.BOLD, 20));
        enterButton.setBackground(new Color(235, 235, 235));

        ImageIcon moneyIcon = new ImageIcon("./images/money.png");
        Image scaledMoney = moneyIcon.getImage().getScaledInstance(28, 28, Image.SCALE_SMOOTH);
        enterButton.setIcon(new ImageIcon(scaledMoney));

        // 컴포넌트 추가
        bgPanel.add(nameLabel);
        bgPanel.add(nameField);
        bgPanel.add(phoneLabel);
        bgPanel.add(phoneField);
        bgPanel.add(enterButton);

        // 버튼 동작
        enterButton.addActionListener(startShoppingListener());

        // 창 크기 변화 감지 → UI 재배치
        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                repositionComponents();
            }
        });

        repositionComponents();
        setVisible(true);
    }

    /** 화면 크기에 따라 UI 자동 배치 */
    private void repositionComponents() {

        int windowWidth = getWidth();
        int windowHeight = getHeight();

        int centerX = windowWidth / 2 - (fieldWidth / 2);
        int centerY = windowHeight / 2 - 140 + 70;

        // 로고 상단 중앙
        logoLabel.setBounds(windowWidth / 2 - 120, centerY - 150, 300, 50);

        // 입력 폼 배치
        nameLabel.setBounds(centerX, centerY, 300, 30);
        nameField.setBounds(centerX, centerY + 35, fieldWidth, fieldHeight);

        phoneLabel.setBounds(centerX, centerY + 90, 300, 30);
        phoneField.setBounds(centerX, centerY + 125, fieldWidth, fieldHeight);

        enterButton.setBounds(centerX + 80, centerY + 200, 190, 50);
    }

    /** 배경 이미지 패널 */
    class BackgroundPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (backgroundImage != null) {
                g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), null);
            }
        }
    }

    /** 버튼 클릭 시 동작 */
    private ActionListener startShoppingListener() {
        return e -> {

            if (nameField.getText().trim().isEmpty() ||
                    phoneField.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(this,
                        "모든 정보를 입력해주세요.",
                        "입력 오류", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                Integer.parseInt(phoneField.getText().trim());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "전화번호는 숫자만 입력 가능합니다.",
                        "입력 오류", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // 고객 정보 저장
            UserInIt.init(
                    nameField.getText(),
                    Integer.parseInt(phoneField.getText().trim())
            );

            // GuestWindow 닫고 MainWindow 실행
            dispose();
            new MainWindow("온라인 서점", 0, 0, 1000, 750);
        };
    }
}
