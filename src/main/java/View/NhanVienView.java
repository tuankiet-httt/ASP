package view;

import controller.NhanVienController;
import model.NhanVien;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class NhanVienView extends JPanel {

    private JTable tblNV;
    private DefaultTableModel model;
    private JTextField txtMa, txtTen, txtSDT;
    private JComboBox<String> cboChucVu;

    private MainView parent;
    private NhanVienController controller;

    public NhanVienView(MainView parent) {
        this.parent = parent;
        this.controller = new NhanVienController(this, parent.getRole());

        initComponents();
        controller.loadTable();
    }

    private void initComponents() {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        JLabel title = new JLabel("QUẢN LÝ NHÂN VIÊN", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        add(title, BorderLayout.NORTH);

        JPanel topPanel = new JPanel(new GridLayout(2, 1));
        topPanel.setBackground(Color.WHITE);

        // FORM
        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 10));
        form.setBackground(Color.WHITE);

        txtMa = new JTextField(10);
        txtMa.setEnabled(false); // không cho nhập mã

        txtTen = new JTextField(15);
        txtSDT = new JTextField(10);
        cboChucVu = new JComboBox<>(new String[]{"Nhân viên", "Quản lý"});

        form.add(new JLabel("Mã NV:"));
        form.add(txtMa);

        form.add(new JLabel("Tên NV:"));
        form.add(txtTen);

        form.add(new JLabel("Chức vụ:"));
        form.add(cboChucVu);

        form.add(new JLabel("SĐT:"));
        form.add(txtSDT);

        topPanel.add(form);

        // BUTTONS
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        buttons.setBackground(Color.WHITE);

        JButton btnAdd = new JButton("Thêm");
        JButton btnUpdate = new JButton("Sửa");
        JButton btnDelete = new JButton("Xóa");
        JButton btnThoat = new JButton("Thoát");

        buttons.add(btnAdd);
        buttons.add(btnUpdate);
        buttons.add(btnDelete);
        buttons.add(btnThoat);

        topPanel.add(buttons);

        add(topPanel, BorderLayout.CENTER);

        // TABLE
        model = new DefaultTableModel(new String[]{"Mã NV", "Tên NV", "Chức vụ", "SĐT"}, 0);
        tblNV = new JTable(model);

        tblNV.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int r = tblNV.getSelectedRow();
                if (r >= 0) {
                    txtMa.setText(model.getValueAt(r, 0).toString());
                    txtTen.setText(model.getValueAt(r, 1).toString());
                    cboChucVu.setSelectedItem(model.getValueAt(r, 2).toString());
                    txtSDT.setText(model.getValueAt(r, 3).toString());
                }
            }
        });

        add(new JScrollPane(tblNV), BorderLayout.SOUTH);

        // ===========================
        //     SỰ KIỆN BUTTON
        // ===========================
        btnAdd.addActionListener(e -> controller.addNV());
        btnUpdate.addActionListener(e -> controller.updateNV());
        btnDelete.addActionListener(e -> controller.deleteNV());
        btnThoat.addActionListener(e -> parent.showHome());
    }

    // ===== FUNCTION CALLED BY CONTROLLER =====

    public void loadToTable(java.util.List<NhanVien> list) {
        model.setRowCount(0);
        for (NhanVien nv : list) {
            model.addRow(new Object[] { nv.getMaNV(), nv.getTenNV(), nv.getChucVu(), nv.getSdt() });
        }
    }

    public NhanVien getForm() {
        return new NhanVien(
                txtMa.getText(),
                txtTen.getText(),
                cboChucVu.getSelectedItem().toString(),
                txtSDT.getText()
        );
    }

    public void setMaNV(String ma) {
        txtMa.setText(ma);
    }

    public String getMaNV() {
        return txtMa.getText();
    }

    public void showMessage(String msg) {
        JOptionPane.showMessageDialog(this, msg);
    }
    public String getTenNV() {
    return txtTen.getText();
}

public String getChucVu() {
    return cboChucVu.getSelectedItem().toString();
}

public String getSDT() {
    return txtSDT.getText();
}

public void clearForm() {
    txtMa.setText("");
    txtTen.setText("");
    txtSDT.setText("");
    cboChucVu.setSelectedIndex(0);
}
public String validateForm() {
    if (txtTen.getText().trim().isEmpty()) {
        return "Tên nhân viên không được để trống!";
    }

    if (!txtTen.getText().matches("^[a-zA-ZÀ-ỹ\\s]+$")) {
        return "Tên nhân viên không được chứa số hoặc ký tự đặc biệt!";
    }

    if (txtSDT.getText().trim().isEmpty()) {
        return "Số điện thoại không được để trống!";
    }

    if (!txtSDT.getText().matches("^0\\d{9}$")) {
        return "Số điện thoại phải gồm 10 số và bắt đầu bằng 0!";
    }

    if (txtTen.getText().length() > 100) {
        return "Tên nhân viên quá dài (tối đa 100 ký tự)!";
    }

    return null; // không có lỗi
}

}
