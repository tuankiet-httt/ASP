/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View;

import Model.NhanVien;
import Model.PhongBan;
import java.awt.*;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;

/**
 * @author Admin (Designed with Modern UI)
 */
public class NhanVienView1 extends javax.swing.JFrame {

    private DefaultTableModel model;
    private String tenFileAnh = "";

    // Các thành phần giao diện
    private JLabel lbHinhNhanVien;
    private JTextField txtMaNhanVien, txtHoTen, txtNgaySinh, txtMaPhongBan, txtTimKiem, txtHinhAnh;
    private JButton btnThem, btnSua, btnXoa, btnLamMoi, btnChonAnh, btnInPDF, btnQuayLai;
    private JRadioButton rdNam, rdNu;
    private JComboBox<String> cbxPhongBan;
    private JTable tblNhanVien;

    public NhanVienView1() {
        initComponentsCustom();
        customAppearance();
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    }

    private void initComponentsCustom() {
        setTitle("HỆ THỐNG QUẢN TRỊ NHÂN VIÊN");
        setSize(1200, 750);
        setLayout(new BorderLayout(0, 0));

        // --- 1. SIDEBAR TRÁI (320px) ---
        JPanel pnlSidebar = new JPanel();
        pnlSidebar.setPreferredSize(new Dimension(320, 0));
        pnlSidebar.setBackground(new Color(34, 45, 50)); // Màu Charcoal tối sang trọng
        pnlSidebar.setLayout(new BoxLayout(pnlSidebar, BoxLayout.Y_AXIS));
        pnlSidebar.setBorder(new EmptyBorder(25, 20, 25, 20));

        // Khung ảnh nhân viên
        lbHinhNhanVien = new JLabel("Chưa có ảnh", SwingConstants.CENTER);
        lbHinhNhanVien.setPreferredSize(new Dimension(160, 200));
        lbHinhNhanVien.setMaximumSize(new Dimension(160, 200));
        lbHinhNhanVien.setBorder(BorderFactory.createLineBorder(new Color(57, 72, 79), 2));
        lbHinhNhanVien.setForeground(Color.LIGHT_GRAY);
        lbHinhNhanVien.setAlignmentX(Component.CENTER_ALIGNMENT);

        btnChonAnh = createModernButton(" CHỌN ẢNH ", new Color(52, 152, 219));
        btnChonAnh.setMargin(new Insets(5, 20, 5, 20));

        // Form nhập liệu (GridLayout)
        JPanel pnlForm = new JPanel(new GridLayout(5, 1, 0, 10));
        pnlForm.setOpaque(false);
        pnlForm.setMaximumSize(new Dimension(280, 300));

        txtMaNhanVien = createStyledTextField("Mã nhân viên");
        txtHoTen = createStyledTextField("Họ và tên");
        txtNgaySinh = createStyledTextField("Ngày sinh (yyyy-mm-dd)");
        txtMaPhongBan = createStyledTextField("Mã phòng ban");
        txtHinhAnh = createStyledTextField("Tên tệp ảnh");
        txtHinhAnh.setEditable(false); // Chỉ hiển thị tên tệp sau khi chọn

        pnlForm.add(txtMaNhanVien);
        pnlForm.add(txtHoTen);
        pnlForm.add(txtNgaySinh);
        pnlForm.add(txtMaPhongBan);
        pnlForm.add(txtHinhAnh);

        // Giới tính
        JPanel pnlGender = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pnlGender.setOpaque(false);
        rdNam = new JRadioButton("Nam");
        rdNu = new JRadioButton("Nữ");
        rdNam.setForeground(Color.WHITE); rdNu.setForeground(Color.WHITE);
        rdNam.setOpaque(false); rdNu.setOpaque(false);
        ButtonGroup bg = new ButtonGroup(); bg.add(rdNam); bg.add(rdNu);
        pnlGender.add(new JLabel("<html><font color='white'>Giới tính: </font></html>"));
        pnlGender.add(rdNam); pnlGender.add(rdNu);

        // Nút chức năng chính
        JPanel pnlActions = new JPanel(new GridLayout(2, 2, 10, 10));
        pnlActions.setOpaque(false);
        pnlActions.setMaximumSize(new Dimension(280, 100));
        btnThem = createModernButton("THÊM", new Color(46, 204, 113));
        btnSua = createModernButton("SỬA", new Color(241, 196, 15));
        btnXoa = createModernButton("XÓA", new Color(231, 76, 60));
        btnLamMoi = createModernButton("MỚI", new Color(149, 165, 166));
        pnlActions.add(btnThem); pnlActions.add(btnSua);
        pnlActions.add(btnXoa); pnlActions.add(btnLamMoi);

        pnlSidebar.add(lbHinhNhanVien);
        pnlSidebar.add(Box.createVerticalStrut(10));
        pnlSidebar.add(btnChonAnh);
        pnlSidebar.add(Box.createVerticalStrut(25));
        pnlSidebar.add(pnlForm);
        pnlSidebar.add(pnlGender);
        pnlSidebar.add(Box.createVerticalGlue());
        pnlSidebar.add(pnlActions);

        // --- 2. NỘI DUNG CHÍNH (PHẢI) ---
        JPanel pnlContent = new JPanel(new BorderLayout(15, 15));
        pnlContent.setBackground(Color.WHITE);
        pnlContent.setBorder(new EmptyBorder(20, 20, 20, 20));

        // Thanh Tìm kiếm và Lọc
        JPanel pnlHeader = new JPanel(new BorderLayout());
        pnlHeader.setOpaque(false);
        
        txtTimKiem = new JTextField();
        txtTimKiem.setPreferredSize(new Dimension(300, 40));
        txtTimKiem.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY), "Tìm kiếm nhanh theo tên..."));
        
        cbxPhongBan = new JComboBox<>(new String[]{"-- Tất cả phòng ban --"});
        cbxPhongBan.setPreferredSize(new Dimension(200, 40));

        pnlHeader.add(txtTimKiem, BorderLayout.WEST);
        pnlHeader.add(cbxPhongBan, BorderLayout.EAST);

        // Bảng dữ liệu
        String[] header = {"Mã NV", "Họ tên", "Ngày sinh", "Giới tính", "Hình ảnh", "Mã PB"};
        model = new DefaultTableModel(null, header);
        tblNhanVien = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(tblNhanVien);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(240, 240, 240)));

        // Nút Bottom
        JPanel pnlBottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        pnlBottom.setOpaque(false);
        btnQuayLai = new JButton("Quay lại trang chủ");
        btnInPDF = createModernButton(" XUẤT CHI TIẾT PDF ", new Color(155, 89, 182));
        btnInPDF.setPreferredSize(new Dimension(250, 45));
        pnlBottom.add(btnQuayLai);
        pnlBottom.add(btnInPDF);

        pnlContent.add(pnlHeader, BorderLayout.NORTH);
        pnlContent.add(scrollPane, BorderLayout.CENTER);
        pnlContent.add(pnlBottom, BorderLayout.SOUTH);

        add(pnlSidebar, BorderLayout.WEST);
        add(pnlContent, BorderLayout.CENTER);

        // Sự kiện chọn ảnh
        btnChonAnh.addActionListener(e -> moHopThoaiChonAnh());
    }

    private void customAppearance() {
        tblNhanVien.setRowHeight(35);
        tblNhanVien.setIntercellSpacing(new Dimension(10, 0));
        tblNhanVien.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        tblNhanVien.getTableHeader().setBackground(new Color(245, 245, 245));
        tblNhanVien.setSelectionBackground(new Color(52, 152, 219));
        tblNhanVien.setSelectionForeground(Color.WHITE);
        tblNhanVien.setShowVerticalLines(false);
        tblNhanVien.setFont(new Font("Segoe UI", Font.PLAIN, 13));
    }

    private JButton createModernButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        return btn;
    }

    private JTextField createStyledTextField(String title) {
        JTextField txt = new JTextField();
        txt.setBackground(new Color(45, 59, 66));
        txt.setForeground(Color.WHITE);
        txt.setCaretColor(Color.WHITE);
        txt.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(70, 85, 92)), 
                title, TitledBorder.LEFT, TitledBorder.TOP, 
                new Font("Segoe UI", Font.PLAIN, 11), Color.GRAY));
        return txt;
    }

    // --- CÁC PHƯƠNG THỨC MÀ CONTROLLER CẦN GỌI ---
    public String getTxtMaNhanVien() { return txtMaNhanVien.getText().trim(); }
    public String getTxtHoTen() { return txtHoTen.getText().trim(); }
    public String getTxtNgaySinh() { return txtNgaySinh.getText().trim(); }
    public String getTxtMaPhongBan() { return txtMaPhongBan.getText().trim(); }
    public String getTenFileAnh() { return tenFileAnh; }
    public String getTxtTimKiem() { return txtTimKiem.getText().trim(); }
    public boolean isNam() { return rdNam.isSelected(); }
    public JTable getTblNhanVien() { return tblNhanVien; }
    public JComboBox<String> getCbxPhongBan() { return cbxPhongBan; }
    public String getCbxPhongBanSelectedItem() { return cbxPhongBan.getSelectedItem().toString(); }

    public void addBtnThemListener(ActionListener e) { btnThem.addActionListener(e); }
    public void addBtnSuaListener(ActionListener e) { btnSua.addActionListener(e); }
    public void addBtnXoaListener(ActionListener e) { btnXoa.addActionListener(e); }
    public void addBtnLamMoiListener(ActionListener e) { btnLamMoi.addActionListener(e); }
    public void addBtnQuayLaiListener(ActionListener e) { btnQuayLai.addActionListener(e); }
    public void addBtnInPDFListener(ActionListener e) { btnInPDF.addActionListener(e); }
    public void addCbxPhongBanListener(ActionListener e) { cbxPhongBan.addActionListener(e); }
    public void addTimKiemListener(javax.swing.event.DocumentListener listener) {
        txtTimKiem.getDocument().addDocumentListener(listener);
    }

    public void hienThiThongBao(String noiDung) { JOptionPane.showMessageDialog(this, noiDung); }
    
    public void hienThiDSNhanVien(List<NhanVien> ds) {
        model.setRowCount(0);
        for (NhanVien nv : ds) {
            model.addRow(new Object[]{
                nv.getMaNV(), nv.getHoTen(), nv.getNgaySinh(),
                nv.isGioiTinh() ? "Nam" : "Nữ", nv.getHinhAnh(), nv.getMaPB()
            });
        }
    }

    public void hien_thi_DS_PhongBan(List<PhongBan> dsPB) {
        for (PhongBan pb : dsPB) cbxPhongBan.addItem(pb.getTenPB());
    }

    public void hienThiLenForm(NhanVien nv) {
        txtMaNhanVien.setText(String.valueOf(nv.getMaNV()));
        txtHoTen.setText(nv.getHoTen());
        txtNgaySinh.setText(nv.getNgaySinh());
        txtMaPhongBan.setText(String.valueOf(nv.getMaPB()));
        txtHinhAnh.setText(nv.getHinhAnh());
        if (nv.isGioiTinh()) rdNam.setSelected(true); else rdNu.setSelected(true);
        loadAnh(nv.getHinhAnh());
    }

    public void xoaTrangForm() {
        txtMaNhanVien.setText(""); txtHoTen.setText(""); txtNgaySinh.setText("");
        txtMaPhongBan.setText(""); txtHinhAnh.setText(""); tenFileAnh = "";
        lbHinhNhanVien.setIcon(null); lbHinhNhanVien.setText("Chưa có ảnh");
    }

    public int getMaNVSelected() {
        int r = tblNhanVien.getSelectedRow();
        return (r == -1) ? -1 : (int) tblNhanVien.getValueAt(r, 0);
    }

    public boolean xacNhan(String msg, String title) {
        return JOptionPane.showConfirmDialog(this, msg, title, JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }

    public void loadAnh(String tenFile) {
        if (tenFile == null || tenFile.isEmpty()) {
            lbHinhNhanVien.setIcon(null); lbHinhNhanVien.setText("No Image");
        } else {
            String fullPath = tenFile.startsWith("images/") ? tenFile : "images/" + tenFile;
            File file = new File(fullPath);
            if (file.exists()) {
                ImageIcon icon = new ImageIcon(fullPath);
                Image img = icon.getImage().getScaledInstance(150, 180, Image.SCALE_SMOOTH);
                lbHinhNhanVien.setIcon(new ImageIcon(img));
                lbHinhNhanVien.setText("");
                this.tenFileAnh = tenFile;
            } else {
                lbHinhNhanVien.setIcon(null); lbHinhNhanVien.setText("Ảnh lỗi");
            }
        }
    }

    private void moHopThoaiChonAnh() {
        JFileChooser fc = new JFileChooser();
        fc.setFileFilter(new FileNameExtensionFilter("Ảnh JPG & PNG", "jpg", "png"));
        if (fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            File f = fc.getSelectedFile();
            loadAnh(f.getName());
            this.tenFileAnh = f.getName();
            txtHinhAnh.setText(f.getName());
        }
    }
    
    public NhanVien getNhanVienTuForm() {
        try {
            NhanVien nv = new NhanVien();
            if (!txtMaNhanVien.getText().isEmpty()) nv.setMaNV(Integer.parseInt(txtMaNhanVien.getText()));
            nv.setHoTen(txtHoTen.getText().trim());
            nv.setNgaySinh(txtNgaySinh.getText().trim());
            nv.setGioiTinh(rdNam.isSelected());
            nv.setHinhAnh(txtHinhAnh.getText());
            nv.setMaPB(Integer.parseInt(txtMaPhongBan.getText()));
            return nv;
        } catch (Exception e) { return null; }
    }
}
