package view;

import controller.SanPhamController;
import helper.ImageHelper;
import model.SanPham;

import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class SanPhamView extends JPanel {

    private JTable tblSP;
    private DefaultTableModel model;
    private JTextField txtMa, txtGia, txtSL, txtHinh;
    private JComboBox<String> cboTenSP;
    private boolean allowTableClick = false;
    private JLabel lblPreview;
    private String oldImagePath = null;
    private JTextField txtSearch = new JTextField();
    private MainView parent;
    private SanPhamController controller;

    public SanPhamView(MainView parent) {
    this.parent = parent;
    this.controller = new SanPhamController(this, parent.getRole());

    initUI();
    allowTableClick = false;    // chặn click tự động

    controller.loadTenSPToCombo();
    controller.loadTable();
    

    clearForm();

    allowTableClick = true;     // mở lại click khi mọi thứ sẵn sàng
}


    private void initUI() {

        setLayout(null);

        JLabel lbTitle = new JLabel("QUẢN LÝ SẢN PHẨM", JLabel.CENTER);
        lbTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lbTitle.setBounds(0, 10, 900, 30);
        add(lbTitle);

        // ==== LEFT FORM ====
        JLabel lblMa = new JLabel("Mã SP:");
        lblMa.setBounds(30, 60, 80, 25);
        add(lblMa);

        txtMa = new JTextField();
        txtMa.setBounds(120, 60, 180, 25);
        txtMa.setEditable(false);
        txtMa.setBackground(Color.LIGHT_GRAY);
        add(txtMa);

        JLabel lblTen = new JLabel("Tên SP:");
        lblTen.setBounds(30, 100, 80, 25);
        add(lblTen);

        cboTenSP = new JComboBox<>();
        cboTenSP.setBounds(120, 100, 180, 25);
        add(cboTenSP);

        JLabel lblGia = new JLabel("Giá:");
        lblGia.setBounds(30, 140, 80, 25);
        add(lblGia);

        txtGia = new JTextField();
        txtGia.setBounds(120, 140, 180, 25);
        add(txtGia);

        JLabel lblSL = new JLabel("SL tồn:");
        lblSL.setBounds(30, 180, 80, 25);
        add(lblSL);

        txtSL = new JTextField();
        txtSL.setBounds(120, 180, 180, 25);
        add(txtSL);

        JLabel lblHinh = new JLabel("Hình:");
        lblHinh.setBounds(30, 220, 80, 25);
        add(lblHinh);

        txtHinh = new JTextField();
        txtHinh.setBounds(120, 220, 180, 25);
        txtHinh.setEditable(false);
        add(txtHinh);

        JButton btnChon = new JButton("Chọn hình");
        btnChon.setBounds(310, 220, 120, 25);
        add(btnChon);

        // ==== IMAGE PREVIEW ====
        lblPreview = new JLabel();
        lblPreview.setBounds(500, 50, 300, 250);
        lblPreview.setBorder(new LineBorder(Color.BLACK));
        lblPreview.setHorizontalAlignment(JLabel.CENTER);
        lblPreview.setVerticalAlignment(JLabel.CENTER);
        add(lblPreview);
        
        // ==== SEARCH ====
// ==== SEARCH (bên phải hình) ====
int searchX = 500 + 300 + 20; // = 820
int searchY = 50;

JLabel lblSearch = new JLabel("Tìm kiếm:");
lblSearch.setBounds(searchX, searchY, 80, 25);
add(lblSearch);

txtSearch.setBounds(searchX, searchY + 30, 180, 25);
add(txtSearch);

JButton btnSearch = new JButton("Tìm");
btnSearch.setBounds(searchX, searchY + 65, 80, 25);
add(btnSearch);

        // ==== BUTTONS ====
        JButton btnAdd = new JButton("Thêm");
        btnAdd.setBounds(30, 270, 100, 30);
        add(btnAdd);

        JButton btnUpdate = new JButton("Cập nhật");
        btnUpdate.setBounds(150, 270, 100, 40);
        add(btnUpdate);

        JButton btnDelete = new JButton("Xóa");
        btnDelete.setBounds(270, 270, 100, 30);
        add(btnDelete);

        JButton btnBack = new JButton("Thoát");
        btnBack.setBounds(390, 270, 100, 30);
        add(btnBack);

        // ==== TABLE ====
        JScrollPane scroll = new JScrollPane();
        scroll.setBounds(20, 330, 850, 280);
        add(scroll);

        model = new DefaultTableModel(new Object[]{"Mã SP", "Tên SP", "Giá", "SL", "Hình"}, 0);
        tblSP = new JTable(model);
        scroll.setViewportView(tblSP);

        // ==== EVENTS ====
        btnChon.addActionListener(e -> chooseImage());
        btnAdd.addActionListener(e -> controller.addSP());
        btnUpdate.addActionListener(e -> controller.updateSP());
        btnDelete.addActionListener(e -> controller.deleteSP());
        btnBack.addActionListener(e -> parent.showHome());
        btnSearch.addActionListener(e -> controller.searchSP());
        
        tblSP.addMouseListener(new MouseAdapter() {
    @Override
    public void mouseClicked(MouseEvent e) {
        if (!allowTableClick) return;  // ⛔ chặn sự kiện
        loadFormFromTable();
    }
});

    }
    public String getSearchText() {
    return txtSearch.getText().trim();
}

    // ================= CHỌN HÌNH =====================
    private void chooseImage() {
        JFileChooser fc = new JFileChooser();

        if (fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            String newPath = ImageHelper.saveImageToProject(
                    fc.getSelectedFile().getAbsolutePath()
            );

            if (newPath != null) {
                txtHinh.setText(newPath);
                ImageHelper.loadImageToLabel(newPath, lblPreview);
            }
        }
    }

    // ====== HIỂN THỊ HÌNH ======
    private void showImage(String path) {
        try {
            ImageIcon img = new ImageIcon(path);
            Image scaled = img.getImage().getScaledInstance(
                    lblPreview.getWidth(),
                    lblPreview.getHeight(),
                    Image.SCALE_SMOOTH
            );
            lblPreview.setIcon(new ImageIcon(scaled));
        } catch (Exception e) {
            lblPreview.setIcon(null);
        }
    }

    // ========== LOAD FORM KHI CLICK BẢNG ==========
    private void loadFormFromTable() {
        int r = tblSP.getSelectedRow();
        if (r < 0) return;

        txtMa.setText(model.getValueAt(r, 0) + "");
        cboTenSP.setSelectedItem(model.getValueAt(r, 1) + "");
        txtGia.setText(model.getValueAt(r, 2) + "");
        txtSL.setText(model.getValueAt(r, 3) + "");
        txtHinh.setText(model.getValueAt(r, 4) + "");

        showImage(txtHinh.getText());
        oldImagePath = txtHinh.getText();
    }

    // ========== LẤY DỮ LIỆU TỪ FORM ==========
    public SanPham getForm() {

        String ma = txtMa.getText();
        String ten = (String) cboTenSP.getSelectedItem();

        if (ten == null || ten.trim().isEmpty()) {
            showMessage("Tên sản phẩm không được để trống!");
            return null;
        }

        String giaTxt = txtGia.getText().trim();
        if (!isValidDouble(giaTxt)) {
            showMessage("Giá không hợp lệ!");
            return null;
        }
        double gia = Double.parseDouble(giaTxt);

        String slTxt = txtSL.getText().trim();
        if (!isValidInteger(slTxt)) {
            showMessage("Số lượng không hợp lệ!");
            return null;
        }
        int sl = Integer.parseInt(slTxt);

        String hinh = txtHinh.getText();
        if ((hinh == null || hinh.isEmpty()) && oldImagePath != null) {
            hinh = oldImagePath;
        }

        return new SanPham(ma, ten, gia, sl, hinh);
    }

    // ========== TABLE LOAD ==========
    public void loadToTable(java.util.List<SanPham> list) {
        model.setRowCount(0);
        for (SanPham sp : list) {
            model.addRow(new Object[]{
                    sp.getMaSP(),
                    sp.getTenSP(),
                    sp.getGia(),
                    sp.getSoLuongTon(),
                    sp.getHinh()
            });
        }
    }

    public boolean isValidInteger(String text) {
        try {
            int v = Integer.parseInt(text);
            return v >= 0;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isValidDouble(String text) {
        try {
            double v = Double.parseDouble(text);
            return v >= 0;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean confirm(String msg) {
        int result = JOptionPane.showConfirmDialog(
                this, msg, "Xác nhận",
                JOptionPane.YES_NO_OPTION
        );
        return result == JOptionPane.YES_OPTION;
    }

    public void addTenSPToCombo(String ten) {
        cboTenSP.addItem(ten);
    }

    public String getMaSP() {
        return txtMa.getText();
    }

    public void setMaSP(String ma) {
        txtMa.setText(ma);
    }

    public void showMessage(String msg) {
        JOptionPane.showMessageDialog(this, msg);
    }

    public void clearForm() {
    txtMa.setText("");   // XÓA MÃ SP
    cboTenSP.setSelectedIndex(-1);
    txtGia.setText("");
    txtSL.setText("");
    txtHinh.setText("");
    lblPreview.setIcon(null);
    oldImagePath = null;
}
public int getSelectedRow() {
    return tblSP.getSelectedRow();
}

public String getValueAt(int row, int col) {
    Object value = model.getValueAt(row, col);
    return value == null ? "" : value.toString();
}

public void removeRow(int row) {
    model.removeRow(row);
}


}
