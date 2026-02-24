package view;

import controller.DNController;
import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class DNView extends JFrame {

    private JTextField txtUser;
    private JPasswordField txtPass;
    private DNController controller;

    public DNView() {
        controller = new DNController(this);
        initComponents();
    }

    private void initComponents() {
        setTitle("Đăng nhập hệ thống");
        setSize(420, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // === KHUNG CHÍNH ===
        JPanel main = new JPanel();
        main.setLayout(new BorderLayout());
        main.setBackground(new Color(245, 245, 245));
        main.setBorder(new EmptyBorder(20, 20, 20, 20));
        add(main);

        // === TIÊU ĐỀ ===
        JLabel lblTitle = new JLabel("ĐĂNG NHẬP HỆ THỐNG", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTitle.setForeground(new Color(40, 80, 150));
        main.add(lblTitle, BorderLayout.NORTH);

        // === FORM NHẬP ===
        JPanel panelForm = new JPanel();
        panelForm.setLayout(new GridLayout(4, 1, 5, 10));
        panelForm.setBackground(new Color(245, 245, 245));
        main.add(panelForm, BorderLayout.CENTER);

        // User
        JLabel lblUser = new JLabel("Tên đăng nhập:");
        lblUser.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        txtUser = new JTextField();
        txtUser.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        // Pass
        JLabel lblPass = new JLabel("Mật khẩu:");
        lblPass.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        txtPass = new JPasswordField();
        txtPass.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        panelForm.add(lblUser);
        panelForm.add(txtUser);
        panelForm.add(lblPass);
        panelForm.add(txtPass);

        // === NÚT ĐĂNG NHẬP ===
        JButton btnLogin = new JButton("Đăng nhập");
        btnLogin.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setBackground(new Color(40, 80, 150));
        btnLogin.setFocusPainted(false);
        btnLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLogin.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        main.add(btnLogin, BorderLayout.SOUTH);

        // Sự kiện nút
        btnLogin.addActionListener(e -> {
            controller.login(txtUser.getText().trim(),
                             new String(txtPass.getPassword()));
        });
    }

    public void showMessage(String msg) {
        JOptionPane.showMessageDialog(this, msg);
    }
}
