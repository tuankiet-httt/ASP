package view;

import controller.DoanhThuController;
import controller.HoaDonController;
import java.awt.*;
import javax.swing.*;

public class MainView extends JFrame {

    private String username;
    private String role;

    private JPanel mainContent;

    private HoaDonView hoaDonView;
    private HoaDonController hoaDonController;

    public MainView(String username, String role) {
        this.username = username;
        this.role = role;
        initComponents();
    }

    private void initComponents() {

        // ====== TITLE BAR (HIỆN "XIN CHÀO" TRÊN THANH TIÊU ĐỀ) ======
        setTitle("Hệ thống Quản lý Bánh Ngọt  |  Xin chào: " 
                + username + " (" + role + ")");
        setSize(1150, 720);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());


        // =============== HEADER (THANH TIÊU ĐỀ TRONG GIAO DIỆN) ===============
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(235, 242, 255));
        header.setBorder(BorderFactory.createEmptyBorder(18, 20, 18, 20));

        JLabel title = new JLabel("HỆ THỐNG QUẢN LÝ BÁNH NGỌT");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(new Color(40, 60, 120));
        title.setHorizontalAlignment(JLabel.LEFT);

        header.add(title, BorderLayout.WEST);
        add(header, BorderLayout.NORTH);


        // =============== MENU BAR ===============
        JMenuBar menuBar = new JMenuBar();
        menuBar.setBackground(Color.white);

        menuBar.add(createMenuQL());
        menuBar.add(createMenuTK());
        menuBar.add(createMenuHT());
        setJMenuBar(menuBar);


        // =============== TOOLBAR ===============
        JToolBar tb = new JToolBar();
        tb.setFloatable(false);
        tb.setBackground(new Color(245, 248, 255));

        tb.add(createToolButton("Đăng xuất"));
        tb.add(createToolButton("Ghi chú"));
        tb.add(createToolButton("Sản phẩm"));
        tb.add(createToolButton("Hóa đơn"));
        tb.add(createToolButton("Doanh thu"));
        tb.add(createToolButton("Thoát"));

        add(tb, BorderLayout.BEFORE_FIRST_LINE);


        // =============== MAIN CONTENT AREA ===============
        mainContent = new JPanel(new BorderLayout());
        mainContent.setBackground(Color.white);

        showHome();
        add(mainContent, BorderLayout.CENTER);
    }


    // =============== TOOLBAR BUTTON CREATOR ===============
    private JButton createToolButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        btn.setBorder(BorderFactory.createEmptyBorder(8, 18, 8, 18));

        btn.addActionListener(e -> {
            switch (text) {
                case "Đăng xuất" -> logout();
                case "Thoát" -> System.exit(0);
                case "Hóa đơn" -> openHoaDon();
                case "Sản phẩm" -> openSanPham();
                case "Doanh thu" -> openDoanhThu();
            }
        });

        return btn;
    }


    // =============== MENU CREATION ===============
    private JMenu createMenuQL() {
        JMenu m = new JMenu("QUẢN LÝ");
        m.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        JMenuItem nv = new JMenuItem("Nhân viên");
        JMenuItem kh = new JMenuItem("Khách hàng");
        JMenuItem sp = new JMenuItem("Sản phẩm");

        nv.addActionListener(e -> openNhanVien());
        kh.addActionListener(e -> openKhachHang());
        sp.addActionListener(e -> openSanPham());

        m.add(nv);
        m.add(kh);
        m.add(sp);

        return m;
    }

    private JMenu createMenuTK() {
        JMenu m = new JMenu("THỐNG KÊ");
        m.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        JMenuItem hd = new JMenuItem("Hóa đơn");
        JMenuItem dt = new JMenuItem("Doanh thu");

        hd.addActionListener(e -> openHoaDon());
        dt.addActionListener(e -> openDoanhThu());

        m.add(hd);
        m.add(dt);

        return m;
    }

    private JMenu createMenuHT() {
        JMenu m = new JMenu("HỆ THỐNG");
        m.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        JMenuItem dx = new JMenuItem("Đăng xuất");
        JMenuItem thoat = new JMenuItem("Thoát");

        dx.addActionListener(e -> logout());
        thoat.addActionListener(e -> System.exit(0));

        m.add(dx);
        m.add(thoat);

        return m;
    }


    // =============== ACTION HANDLERS ===============
    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Bạn có chắc chắn muốn đăng xuất?",
                "Xác nhận",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            dispose();
            new DNView().setVisible(true);
        }
    }

    private void openNhanVien() {
        mainContent.removeAll();
        mainContent.add(new NhanVienView(this));
        refreshContent();
    }

    private void openKhachHang() {
        mainContent.removeAll();
        mainContent.add(new KhachHangView(this));
        refreshContent();
    }

    private void openSanPham() {
        mainContent.removeAll();
        mainContent.add(new SanPhamView(this));
        refreshContent();
    }


    // =============== HÓA ĐƠN ===============
    private void openHoaDon() {
        mainContent.removeAll();

        hoaDonView = new HoaDonView();
        hoaDonController = new HoaDonController(hoaDonView);

        hoaDonView.setExitAction(this::showHome);
        hoaDonController.loadData();

        mainContent.add(hoaDonView, BorderLayout.CENTER);
        refreshContent();
    }


    // =============== DOANH THU ===============
    private void openDoanhThu() {
        mainContent.removeAll();
        mainContent.add(new DoanhThuView(), BorderLayout.CENTER);
        refreshContent();
    }


    // =============== HOME ===============
    public void showHome() {
        mainContent.removeAll();
        refreshContent();
    }


    // =============== UTILITIES ===============
    public void refreshContent() {
        mainContent.revalidate();
        mainContent.repaint();
    }

    public String getRole() {
        return role;
    }

    public void updateHoaDonData() {
        if (hoaDonController != null) {
            hoaDonController.loadData();
        }
    }
}
