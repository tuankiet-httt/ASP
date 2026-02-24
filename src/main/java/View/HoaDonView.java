package view;

import model.HoaDon;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;

public class HoaDonView extends JPanel {

    private JTextField txtMaHD;
    private JComboBox<String> cboMaNV, cboMaKH;

    private JTable tblHD;
    private DefaultTableModel model;

    private JButton btnCreate, btnCTHD, btnDelete, btnExit;

    private Runnable exitAction;
    private Runnable actionCreateHD;
    private Runnable actionOpenCT;
    private Runnable actionDelete;

    public HoaDonView() {
        initUI();
    }

    private void initUI() {
        setLayout(null);

        JLabel title = new JLabel("QUẢN LÝ HÓA ĐƠN", JLabel.CENTER);
        title.setBounds(0, 10, 950, 40);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        add(title);

        // ======= TEXTFIELD MÃ HÓA ĐƠN =======
        JLabel l1 = new JLabel("Mã HD:");
        l1.setBounds(40, 60, 100, 25);
        add(l1);

        txtMaHD = new JTextField();
txtMaHD.setBounds(120, 60, 180, 25);
txtMaHD.setEnabled(false);   // ❗ Không cho nhập
add(txtMaHD);


        // ======= COMBO MÃ NHÂN VIÊN =======
        JLabel l2 = new JLabel("Mã NV:");
        l2.setBounds(350, 60, 100, 25);
        add(l2);

        cboMaNV = new JComboBox<>();
        cboMaNV.setBounds(420, 60, 180, 25);
        add(cboMaNV);

        // ======= COMBO MÃ KHÁCH HÀNG =======
        JLabel l3 = new JLabel("Mã KH:");
        l3.setBounds(650, 60, 100, 25);
        add(l3);

        cboMaKH = new JComboBox<>();
        cboMaKH.setBounds(720, 60, 180, 25);
        add(cboMaKH);

        btnCreate = new JButton("Tạo hóa đơn");
        btnCreate.setBounds(120, 110, 150, 35);
        add(btnCreate);

        btnCTHD = new JButton("Chi tiết");
        btnCTHD.setBounds(300, 110, 150, 35);
        add(btnCTHD);

        btnExit = new JButton("Thoát");
        btnExit.setBounds(480, 110, 150, 35);
        add(btnExit);

        btnDelete = new JButton("Xóa");
        btnDelete.setBounds(660, 110, 150, 35);
        add(btnDelete);

        model = new DefaultTableModel(
            new Object[]{"Mã HD", "Ngày lập", "Mã NV", "Mã KH", "Tổng tiền"},
            0
        );
        tblHD = new JTable(model);

        JScrollPane sp = new JScrollPane(tblHD);
        sp.setBounds(20, 170, 900, 450);
        add(sp);

        // ===== BUTTON EVENTS =====
        btnCreate.addActionListener(e -> {
            if (actionCreateHD != null) actionCreateHD.run();
        });

        btnCTHD.addActionListener(e -> {
            if (tblHD.getSelectedRow() < 0) {
                showMessage("Hãy chọn hóa đơn!");
                return;
            }
            if (actionOpenCT != null) actionOpenCT.run();
        });

        btnDelete.addActionListener(e -> {
            if (tblHD.getSelectedRow() < 0) {
                showMessage("Hãy chọn hóa đơn cần xóa!");
                return;
            }
            if (actionDelete != null) actionDelete.run();
        });

        btnExit.addActionListener(e -> {
            if (exitAction != null) exitAction.run();
        });

        // ===== SỰ KIỆN CLICK BẢNG =====
        tblHD.getSelectionModel().addListSelectionListener(e -> {
            int row = tblHD.getSelectedRow();
            if (row >= 0) {
                txtMaHD.setText(model.getValueAt(row, 0).toString());
                cboMaNV.setSelectedItem(model.getValueAt(row, 2).toString());
                cboMaKH.setSelectedItem(model.getValueAt(row, 3).toString());
            }
        });
    }

    // ===== FORM TO MODEL =====
    public HoaDon getHoaDonForm() {
        return new HoaDon(
                txtMaHD.getText().trim(),
                java.sql.Date.valueOf(LocalDate.now()),
                cboMaNV.getSelectedItem().toString(),
                cboMaKH.getSelectedItem().toString(),
                0
        );
    }

    // ===== LOAD TABLE =====
    public void loadTable(java.util.List<HoaDon> list) {
        model.setRowCount(0);

        for (HoaDon hd : list) {
            model.addRow(new Object[]{
                hd.getMaHD(),
                hd.getNgayLap(),
                hd.getMaNV(),
                hd.getMaKH(),
                hd.getTongTien()
            });
        }
    }

    // ===== LOAD COMBO NV =====
    public void loadMaNV(java.util.List<String> listNV) {
        cboMaNV.removeAllItems();
        for (String nv : listNV) cboMaNV.addItem(nv);
    }

    // ===== LOAD COMBO KH =====
    public void loadMaKH(java.util.List<String> listKH) {
        cboMaKH.removeAllItems();
        for (String kh : listKH) cboMaKH.addItem(kh);
    }

    public String getSelectedMaHD() {
        int row = tblHD.getSelectedRow();
        if (row >= 0) return model.getValueAt(row, 0).toString();
        return null;
    }

    public void showMessage(String msg) {
        JOptionPane.showMessageDialog(this, msg);
    }

    public java.sql.Date getNgayLapInput() {
    return java.sql.Date.valueOf(java.time.LocalDate.now());
}

public String getMaNVInput() {
    return cboMaNV.getSelectedItem().toString();
}

public String getMaKHInput() {
    return cboMaKH.getSelectedItem().toString();
}
public void setMaHD(String ma) {
    txtMaHD.setText(ma);
}

    public void setExitAction(Runnable r) { this.exitAction = r; }
    public void setCreateHoaDonAction(Runnable r) { this.actionCreateHD = r; }
    public void setOpenCTAction(Runnable r) { this.actionOpenCT = r; }
    public void setDeleteAction(Runnable r) { this.actionDelete = r; }
}
