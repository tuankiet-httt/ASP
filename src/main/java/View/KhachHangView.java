package view;

import controller.KhachHangController;
import model.KhachHang;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class KhachHangView extends JPanel {

    private JTable tblKH;
    private DefaultTableModel model;
    private JTextField txtMa, txtTen, txtSDT, txtDiaChi;
    private JComboBox<String> cboGT;

    private MainView parent;
    private KhachHangController controller;

    public KhachHangView(MainView parent) {
        this.parent = parent;
        controller = new KhachHangController(this, parent.getRole());

        initComponents();
        controller.loadTable();
    }

    private void initComponents() {

        setLayout(new BorderLayout(10, 10));

        // TITLE
        JLabel title = new JLabel("QUẢN LÝ KHÁCH HÀNG", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        add(title, BorderLayout.NORTH);

        // TOP PANEL (FORM + BUTTONS)
        JPanel top = new JPanel(new BorderLayout());
        add(top, BorderLayout.CENTER);

        // ===== FORM =====
        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 10));

        txtMa = new JTextField(10);
        txtTen = new JTextField(15);
        cboGT = new JComboBox<>(new String[]{"Nam", "Nữ"});
        txtSDT = new JTextField(10);
        txtDiaChi = new JTextField(15);

        form.add(new JLabel("Mã KH:"));
        form.add(txtMa);
        form.add(new JLabel("Tên KH:"));
        form.add(txtTen);
        form.add(new JLabel("Giới tính:"));
        form.add(cboGT);
        form.add(new JLabel("SĐT:"));
        form.add(txtSDT);
        form.add(new JLabel("Địa chỉ:"));
        form.add(txtDiaChi);

        top.add(form, BorderLayout.NORTH);

        // ===== BUTTONS =====
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 10));

        JButton btnAdd = new JButton("Thêm");
        JButton btnUpdate = new JButton("Sửa");
        JButton btnDelete = new JButton("Xóa");
        JButton btnThoat = new JButton("Thoát");

        buttons.add(btnAdd);
        buttons.add(btnUpdate);
        buttons.add(btnDelete);
        buttons.add(btnThoat);

        top.add(buttons, BorderLayout.SOUTH);

        // ===== TABLE =====
        model = new DefaultTableModel(
                new String[]{"Mã KH", "Tên KH", "Giới tính", "SĐT", "Địa chỉ"}, 0
        );

        tblKH = new JTable(model);
        tblKH.setRowHeight(25);

        tblKH.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int r = tblKH.getSelectedRow();
                txtMa.setText(model.getValueAt(r, 0).toString());
                txtTen.setText(model.getValueAt(r, 1).toString());
                cboGT.setSelectedItem(model.getValueAt(r, 2).toString());
                txtSDT.setText(model.getValueAt(r, 3).toString());
                txtDiaChi.setText(model.getValueAt(r, 4).toString());
            }
        });

        add(new JScrollPane(tblKH), BorderLayout.SOUTH);

        // ===== BUTTON EVENTS =====
        btnAdd.addActionListener(e -> controller.addKH());
        btnUpdate.addActionListener(e -> controller.updateKH());
        btnDelete.addActionListener(e -> controller.deleteKH());
        btnThoat.addActionListener(e -> parent.showHome());
    }

    // ---------- SUPPORT FOR CONTROLLER ----------

    public void loadToTable(java.util.List<KhachHang> list) {
        model.setRowCount(0);
        for (KhachHang kh : list) {
            model.addRow(new Object[]{
                    kh.getMaKH(),
                    kh.getTenKH(),
                    kh.getGioiTinh(),
                    kh.getSdt(),
                    kh.getDiaChi()
            });
        }
    }

    public KhachHang getForm() {
        return new KhachHang(
                txtMa.getText(),
                txtTen.getText(),
                cboGT.getSelectedItem().toString(),
                txtSDT.getText(),
                txtDiaChi.getText()
        );
    }

    public String getMaKH() {
        return txtMa.getText();
    }

    public void showMessage(String msg) {
        JOptionPane.showMessageDialog(this, msg);
    }
}
