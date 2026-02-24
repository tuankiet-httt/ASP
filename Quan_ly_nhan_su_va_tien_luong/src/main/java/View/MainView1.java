/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View;

import java.awt.*;
import java.awt.event.ActionListener;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.text.SimpleDateFormat;
import java.util.Date;

public class MainView1 extends javax.swing.JFrame {

    public MainView1() {
        initComponentsCustom();
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Cập nhật đồng hồ thời gian thực
        Timer timer = new Timer(1000, e -> updateTime());
        timer.start();
    }

    private void initComponentsCustom() {
        setTitle("HỆ THỐNG QUẢN TRỊ NHÂN SỰ & TIỀN LƯƠNG");
        setSize(1200, 800);
        setLayout(new BorderLayout());

        // --- 1. SIDEBAR (Bên trái) ---
        JPanel pnlSidebar = new JPanel();
        pnlSidebar.setPreferredSize(new Dimension(280, 0));
        pnlSidebar.setBackground(new Color(28, 35, 41)); // Dark Navy
        pnlSidebar.setLayout(new GridLayout(10, 1, 0, 0));

        JLabel lblLogo = new JLabel("HR MANAGER", SwingConstants.CENTER);
        lblLogo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblLogo.setForeground(new Color(52, 152, 219));
        lblLogo.setBorder(new EmptyBorder(20, 0, 20, 0));
        pnlSidebar.add(lblLogo);

        // Các nút điều hướng
        mniNhanVien = createNavButton(" QUẢN LÝ NHÂN VIÊN");
        mniPhongBan = createNavButton(" DANH MỤC PHÒNG BAN");
        mniLuongNhanVien = createNavButton(" QUẢN LÝ BẢNG LƯƠNG");
        mniThongKeTheoLuongPhong = createNavButton(" BÁO CÁO THỐNG KÊ");
        mniDangXuat = createNavButton(" ĐĂNG XUẤT");
        mniKetThuc = createNavButton(" THOÁT HỆ THỐNG");
        mniKetThuc.setForeground(new Color(231, 76, 60));

        pnlSidebar.add(mniNhanVien);
        pnlSidebar.add(mniPhongBan);
        pnlSidebar.add(mniLuongNhanVien);
        pnlSidebar.add(mniThongKeTheoLuongPhong);
        pnlSidebar.add(mniDangXuat);
        pnlSidebar.add(mniKetThuc);

        // --- 2. HEADER BAR (Phía trên) ---
        JPanel pnlHeader = new JPanel(new BorderLayout());
        pnlHeader.setPreferredSize(new Dimension(0, 70));
        pnlHeader.setBackground(Color.WHITE);
        pnlHeader.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(230, 230, 230)));

        lblWelcome = new JLabel(" Xin chào, " + (Service.AuthService.userLogin != null ? Service.AuthService.userLogin.getTenDangNhap() : "Admin"));
        lblWelcome.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblWelcome.setBorder(new EmptyBorder(0, 20, 0, 0));

        lblClock = new JLabel();
        lblClock.setFont(new Font("Segoe UI", Font.ITALIC, 14));
        lblClock.setBorder(new EmptyBorder(0, 0, 0, 20));

        pnlHeader.add(lblWelcome, BorderLayout.WEST);
        pnlHeader.add(lblClock, BorderLayout.EAST);

        // --- 3. DASHBOARD CONTENT (Khu vực chính) ---
        JPanel pnlContent = new JPanel(null);
        pnlContent.setBackground(new Color(245, 246, 250));
        

        // Vẽ các thẻ Card thông tin (Ví dụ: Tổng NV, Tổng quỹ lương...)
        JPanel card1 = createInfoCard("TỔNG NHÂN VIÊN", "125", new Color(52, 152, 219));
        card1.setBounds(50, 50, 250, 120);

        JPanel card2 = createInfoCard("PHÒNG BAN", "08", new Color(46, 204, 113));
        card2.setBounds(330, 50, 250, 120);

        JPanel card3 = createInfoCard("PHIÊN BẢN", "v1.0-SNAPSHOT", new Color(155, 89, 182));
        card3.setBounds(610, 50, 250, 120);

        pnlContent.add(card1);
        pnlContent.add(card2);
        pnlContent.add(card3);

        add(pnlSidebar, BorderLayout.WEST);
        add(pnlHeader, BorderLayout.NORTH);
        add(pnlContent, BorderLayout.CENTER);
    }

    private JButton createNavButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        btn.setForeground(new Color(200, 200, 200));
        btn.setBackground(new Color(28, 35, 41));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setMargin(new Insets(0, 20, 0, 0));

        // Hiệu ứng hover
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(41, 128, 185));
                btn.setForeground(Color.WHITE);
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(28, 35, 41));
                btn.setForeground(new Color(200, 200, 200));
            }
        });
        return btn;
    }

    private JPanel createInfoCard(String title, String value, Color color) {
        JPanel card = new JPanel(new GridLayout(2, 1));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createMatteBorder(0, 5, 0, 0, color));

        JLabel lblTitle = new JLabel("  " + title);
        lblTitle.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblTitle.setForeground(Color.GRAY);

        JLabel lblValue = new JLabel("  " + value);
        lblValue.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblValue.setForeground(color);

        card.add(lblTitle);
        card.add(lblValue);
        return card;
    }

    private void updateTime() {
        SimpleDateFormat sdf = new SimpleDateFormat("EEEE, dd/MM/yyyy | HH:mm:ss");
        lblClock.setText(sdf.format(new Date()));
    }

    // Các biến thành phần để Controller kết nối
    private JButton mniNhanVien, mniPhongBan, mniLuongNhanVien, mniThongKeTheoLuongPhong, mniDangXuat, mniKetThuc;
    private JLabel lblWelcome, lblClock;

    // --- CÁC HÀM GETTER & ACTION CHO CONTROLLER (Giữ nguyên tên cũ của bạn) ---
    public void mniNhanVienAction(ActionListener e) {
        mniNhanVien.addActionListener(e);
    }

    public void mniPhongBanAction(ActionListener e) {
        mniPhongBan.addActionListener(e);
    }

    public void mniLuongNhanVienAction(ActionListener e) {
        mniLuongNhanVien.addActionListener(e);
    }

    public void mniThongKeAction(ActionListener e) {
        mniThongKeTheoLuongPhong.addActionListener(e);
    }

    public void mniDangXuatAction(ActionListener e) {
        mniDangXuat.addActionListener(e);
    }

    public void mniKetThucAction(ActionListener e) {
        mniKetThuc.addActionListener(e);
    }

    public boolean xacNhan(String message, String title) {
        return JOptionPane.showConfirmDialog(this, message, title, JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }
}
