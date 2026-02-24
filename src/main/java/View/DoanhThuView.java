package view;

import controller.DoanhThuController;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class DoanhThuView extends JPanel {

    private JTextField txtFromDate, txtToDate;
    private JButton btnThongKe, btnExcel;
    private JTable tbl;
    private DefaultTableModel model;
    private DoanhThuController controller;
    private JLabel lblTong;


    public DoanhThuView() {

        setLayout(null);
        setPreferredSize(new Dimension(900, 600));

        JLabel title = new JLabel("THỐNG KÊ DOANH THU", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setBounds(0, 20, 900, 40);
        add(title);

        // ======================= NGÀY TỪ =======================
        JLabel lblFrom = new JLabel("Từ ngày:");
        lblFrom.setBounds(40, 90, 150, 25);
        add(lblFrom);

        txtFromDate = new JTextField();
        txtFromDate.setBounds(190, 90, 120, 25);
        add(txtFromDate);

        // ======================= NGÀY ĐẾN =======================
        JLabel lblTo = new JLabel("Đến ngày:");
        lblTo.setBounds(330, 90, 150, 25);
        add(lblTo);

        txtToDate = new JTextField();
        txtToDate.setBounds(480, 90, 120, 25);
        add(txtToDate);

        // ======================== BUTTON ========================
        btnThongKe = new JButton("Thống kê");
        btnThongKe.setBounds(620, 85, 110, 35);
        add(btnThongKe);

        btnExcel = new JButton("Xuất Excel");
        btnExcel.setBounds(740, 85, 110, 35);
        add(btnExcel);

        // ======================== TABLE ========================
        model = new DefaultTableModel(
                new Object[]{"Mã HD", "Ngày lập", "Mã NV", "Mã KH", "Tổng tiền"}, 0
        );

        tbl = new JTable(model);
        JScrollPane sp = new JScrollPane(tbl);
        sp.setBounds(20, 150, 850, 420);
        add(sp);

        // =================== CONTROLLER =========================
        controller = new DoanhThuController(this);

        btnThongKe.addActionListener(e -> controller.thongKe());
        btnExcel.addActionListener(e -> controller.xuatExcel());
        lblTong = new JLabel("Tổng doanh thu: 0 VNĐ");
lblTong.setFont(new Font("Segoe UI", Font.BOLD, 18));
lblTong.setBounds(20, 570, 400, 30);
add(lblTong);

    }
    
    public void setTongDoanhThu(double tong) {
    lblTong.setText("Tổng doanh thu: " + String.format("%,.0f VNĐ", tong));
}

    

    // ===================== GET DATE STRING =====================
    public String getFromDate() {
        return txtFromDate.getText().trim();
    }

    public String getToDate() {
        return txtToDate.getText().trim();
    }

    // ====================== TABLE LOAD ======================
    public void loadTable(java.util.List<Object[]> list) {
        model.setRowCount(0);
        for (Object[] row : list) model.addRow(row);
    }

    public DefaultTableModel getModel() {
        return model;
    }

    public void showMessage(String msg) {
        JOptionPane.showMessageDialog(this, msg);
    }
}
