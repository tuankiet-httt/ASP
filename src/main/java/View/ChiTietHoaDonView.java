package view;

import controller.ChiTietHoaDonController;
import model.ChiTietHoaDon;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.net.URL;
import java.util.List;
import service.SanPhamService;

public class ChiTietHoaDonView extends JFrame {

    private String maHD;
    private JPanel previousView;
    private ChiTietHoaDonController controller;

    private JTable tbl;
    private DefaultTableModel model;
    private SanPhamService spService = new SanPhamService();

    private JComboBox<String> cboMaSP, cboTenSP;
    private JTextField txtSL, txtDG;

    public ChiTietHoaDonView(String maHD) {
        this.maHD = maHD;

        initUI();
        loadSanPhamToCombo();         

        controller = new ChiTietHoaDonController(this);
        controller.loadCT(maHD);     
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    }

    public void setPreviousView(JPanel p) {
        this.previousView = p;
    }

    private void initUI() {

        setTitle("Chi tiết hóa đơn " + maHD);
        setSize(900, 650);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel title = new JLabel("CHI TIẾT HÓA ĐƠN - " + maHD, JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setBounds(0, 10, 900, 40);
        add(title);

        JLabel l1 = new JLabel("Mã SP:");
        l1.setBounds(40, 70, 100, 25);
        add(l1);

        cboMaSP = new JComboBox<>();
        cboMaSP.setBounds(120, 70, 150, 25);
        add(cboMaSP);

        JLabel l2 = new JLabel("Tên SP:");
        l2.setBounds(300, 70, 100, 25);
        add(l2);

        cboTenSP = new JComboBox<>();
        cboTenSP.setBounds(380, 70, 180, 25);
        add(cboTenSP);

        JLabel l3 = new JLabel("SL:");
        l3.setBounds(580, 70, 100, 25);
        add(l3);

        txtSL = new JTextField();
        txtSL.setBounds(610, 70, 80, 25);
        add(txtSL);

        JLabel l4 = new JLabel("Đơn giá:");
        l4.setBounds(40, 110, 100, 25);
        add(l4);

        txtDG = new JTextField();
        txtDG.setBounds(120, 110, 150, 25);
        add(txtDG);

        JButton btnAdd = new JButton("Thêm");
        btnAdd.setBounds(300, 110, 120, 35);
        add(btnAdd);

        JButton btnUpdate = new JButton("Sửa");
        btnUpdate.setBounds(430, 110, 120, 35);
        add(btnUpdate);

        JButton btnPay = new JButton("Thanh toán");
        btnPay.setBounds(560, 110, 150, 35);
        add(btnPay);

        JButton btnExit = new JButton("Thoát");
        btnExit.setBounds(720, 110, 120, 35);
        add(btnExit);

        
        model = new DefaultTableModel(
                new Object[]{"Mã SP", "Tên SP", "SL", "Đơn giá", "Thành tiền"}, 0);
        tbl = new JTable(model);

        JScrollPane sp = new JScrollPane(tbl);
        sp.setBounds(20, 170, 850, 420);
        add(sp);

        
        btnAdd.addActionListener(e -> controller.addCT());
        btnUpdate.addActionListener(e -> controller.updateCT());
       btnPay.addActionListener(e -> controller.thanhToanPDF());



        btnExit.addActionListener(e -> dispose());

        tbl.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int row = tbl.getSelectedRow();
                if (row >= 0) {
                    cboMaSP.setSelectedItem(model.getValueAt(row, 0).toString());
                    cboTenSP.setSelectedItem(model.getValueAt(row, 1).toString());
                    txtSL.setText(model.getValueAt(row, 2).toString());
                    txtDG.setText(model.getValueAt(row, 3).toString());

                    controller.setMaSPCu(model.getValueAt(row, 0).toString());
                }
            }
        });

        
        cboMaSP.addActionListener(e -> syncComboByMaSP());
        cboTenSP.addActionListener(e -> syncComboByTenSP());
    }

    private void syncComboByMaSP() {
        int index = cboMaSP.getSelectedIndex();
        if (index >= 0 && index < cboTenSP.getItemCount()) {
            cboTenSP.setSelectedIndex(index);
        }
    }

    private void syncComboByTenSP() {
        int index = cboTenSP.getSelectedIndex();
        if (index >= 0 && index < cboMaSP.getItemCount()) {
            cboMaSP.setSelectedIndex(index);
        }
    }

    public void loadSanPhamToCombo() {
        List<String> ma = spService.getAllMaSP();
        List<String> ten = spService.getAllTenSP();

        loadSanPham(ma, ten);
    }

    public void loadSanPham(List<String> maSP, List<String> tenSP) {
        cboMaSP.removeAllItems();
        cboTenSP.removeAllItems();

        for (String m : maSP) cboMaSP.addItem(m);
        for (String t : tenSP) cboTenSP.addItem(t);

        syncComboByMaSP();
    }

    public ChiTietHoaDon getCTForm() {
        try {
            return new ChiTietHoaDon(
                    maHD,
                    cboMaSP.getSelectedItem().toString(),
                    cboTenSP.getSelectedItem().toString(),
                    Integer.parseInt(txtSL.getText()),
                    Double.parseDouble(txtDG.getText())
            );

        } catch (Exception e) {
            showMessage("Vui lòng nhập dữ liệu hợp lệ!");
            return null;
        }
    }

    public void loadCTTable(List<ChiTietHoaDon> list) {
        model.setRowCount(0);
        for (ChiTietHoaDon ct : list) {
            model.addRow(new Object[]{
                    ct.getMaSP(),
                    ct.getTenSP(),
                    ct.getSoLuong(),
                    ct.getDonGia(),
                    ct.getSoLuong() * ct.getDonGia()
            });
        }
    }

    public String createQR(String maHD, double amount) {
        try {
            String url =
                    "https://img.vietqr.io/image/VCB-9794376194-compact.png"
                            + "?amount=" + (int) amount
                            + "&addInfo=THANH_TOAN_" + maHD;

            BufferedImage qr = ImageIO.read(new URL(url));
            String out = "QR_" + maHD + ".png";
            ImageIO.write(qr, "png", new File(out));
            return out;

        } catch (Exception e) {
            return null;
        }
    }

    public void exportBillAsImage() {
        try {
            int width = 600;
            int height = 400 + tbl.getRowCount() * 25;

            BufferedImage img = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
            Graphics2D g = img.createGraphics();

            g.setColor(Color.WHITE);
            g.fillRect(0, 0, width, height);

            g.setColor(Color.BLACK);
            g.setFont(new Font("Segoe UI", Font.BOLD, 22));
            g.drawString("HÓA ĐƠN BÁN HÀNG", 180, 40);

            g.setFont(new Font("Segoe UI", Font.PLAIN, 16));
            g.drawString("Mã hóa đơn: " + maHD, 20, 80);

            int y = 120;
            g.drawString("Tên SP", 20, y);
            g.drawString("SL", 220, y);
            g.drawString("Đơn giá", 300, y);
            g.drawString("Thành tiền", 430, y);

            y += 10;
            g.drawLine(20, y, 560, y);
            y += 30;

            double total = 0;

            for (int i = 0; i < tbl.getRowCount(); i++) {
                g.drawString(tbl.getValueAt(i, 1).toString(), 20, y);
                g.drawString(tbl.getValueAt(i, 2).toString(), 230, y);
                g.drawString(tbl.getValueAt(i, 3).toString(), 300, y);
                g.drawString(tbl.getValueAt(i, 4).toString(), 430, y);

                total += Double.parseDouble(tbl.getValueAt(i, 4).toString());
                y += 25;
            }

            y += 20;

            String qrPath = createQR(maHD, total);
            if (qrPath != null) {
                BufferedImage qr = ImageIO.read(new File(qrPath));
                g.drawImage(qr, 350, 80, 220, 300, null);
            }

            g.dispose();

            String file = "HoaDon_" + maHD + ".png";
            ImageIO.write(img, "png", new File(file));

            showMessage("Xuất hóa đơn thành công!");
            Desktop.getDesktop().open(new File(file));

        } catch (Exception e) {
            showMessage("Lỗi khi xuất ảnh!");
        }
    }
 public void exportBillToPDF() {
    try {
        String fileName = "HoaDon_" + maHD + ".pdf";
        com.itextpdf.text.Document doc = new com.itextpdf.text.Document();
        com.itextpdf.text.pdf.PdfWriter.getInstance(doc, new java.io.FileOutputStream(fileName));

        doc.open();

        // ====== TITLE ======
        com.itextpdf.text.Font titleFont = new com.itextpdf.text.Font(
                com.itextpdf.text.Font.FontFamily.HELVETICA, 22, com.itextpdf.text.Font.BOLD
        );
        com.itextpdf.text.Paragraph title =
                new com.itextpdf.text.Paragraph("HÓA ĐƠN BÁN HÀNG\n\n", titleFont);
        title.setAlignment(com.itextpdf.text.Element.ALIGN_CENTER);
        doc.add(title);

        // ====== INFO ======
        com.itextpdf.text.Font normal = new com.itextpdf.text.Font(
                com.itextpdf.text.Font.FontFamily.HELVETICA, 13
        );
        doc.add(new com.itextpdf.text.Paragraph("Mã hóa đơn: " + maHD + "\n", normal));
        doc.add(new com.itextpdf.text.Paragraph("Ngày in: " + java.time.LocalDate.now() + "\n\n", normal));

        // ====== TABLE ======
        com.itextpdf.text.pdf.PdfPTable table = new com.itextpdf.text.pdf.PdfPTable(5);
        table.setWidthPercentage(100);
        table.setSpacingBefore(10);

        table.addCell("Mã SP");
        table.addCell("Tên SP");
        table.addCell("SL");
        table.addCell("Đơn giá");
        table.addCell("Thành tiền");

        double total = 0;

        for (int i = 0; i < tbl.getRowCount(); i++) {
            table.addCell(tbl.getValueAt(i, 0).toString());
            table.addCell(tbl.getValueAt(i, 1).toString());
            table.addCell(tbl.getValueAt(i, 2).toString());
            table.addCell(tbl.getValueAt(i, 3).toString());
            table.addCell(tbl.getValueAt(i, 4).toString());

            total += Double.parseDouble(tbl.getValueAt(i, 4).toString());
        }

        doc.add(table);

        // ====== TOTAL MONEY ======
        com.itextpdf.text.Paragraph tong =
                new com.itextpdf.text.Paragraph("\nTổng tiền: "
                        + String.format("%,.0f", total) + " VND\n\n", normal);
        tong.setAlignment(com.itextpdf.text.Element.ALIGN_RIGHT);
        doc.add(tong);

        // ======================================================
        //               THÊM QR VIETQR
        // ======================================================
        try {
            String qrURL =
                    "https://img.vietqr.io/image/{BANK}-{ACCOUNT}-compact2.png?amount={AMOUNT}&addInfo={INFO}"
                            + "?amount=" + (int) total
                            + "&addInfo=THANH_TOAN_" + maHD;

            java.io.InputStream is = new URL(qrURL).openStream();
            byte[] qrBytes = is.readAllBytes();
            is.close();

            com.itextpdf.text.Image qrImg = com.itextpdf.text.Image.getInstance(qrBytes);

            qrImg.scaleToFit(200, 200);
            qrImg.setAlignment(com.itextpdf.text.Element.ALIGN_CENTER);

            doc.add(new com.itextpdf.text.Paragraph("\n\n"));
            doc.add(qrImg);

            com.itextpdf.text.Paragraph note =
                    new com.itextpdf.text.Paragraph(
                            "\nQuét mã QR để thanh toán\nTên: DANG TUAN KIET\nSố TK: 9794376194 (VCB)\n\n",
                            normal
                    );
            note.setAlignment(com.itextpdf.text.Element.ALIGN_CENTER);
            doc.add(note);

        } catch (Exception e) {
            e.printStackTrace();
            showMessage("Không tải được QR từ VietQR!");
        }

        doc.close();
        showMessage("Xuất hóa đơn thành công!");
        Desktop.getDesktop().open(new File(fileName));

    } catch (Exception e) {
        showMessage("Lỗi khi xuất PDF!");
    }
}
    
    public ImageIcon taiQR(String maHD, double tongTien) {
    try {
        String bank = "MB";     // mã ngân hàng
        String stk = "0123456789"; // số tài khoản
        String info = "Thanh toan HD " + maHD;

        info = java.net.URLEncoder.encode(info, "UTF-8");

        String url = "https://img.vietqr.io/image/" + bank + "-" + stk +
                "-compact2.png?amount=" + (int) tongTien + "&addInfo=" + info;

        java.net.URL link = new java.net.URL(url);

        java.awt.Image img = javax.imageio.ImageIO.read(link);

        if (img == null) {
            throw new Exception("Ảnh null");
        }

        return new ImageIcon(img);

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this,
                "Không tải được QR từ VietQR!\nLỗi: " + e.getMessage());
        return null;
    }
}
    public boolean confirm(String msg) {
    int c = JOptionPane.showConfirmDialog(
            this,
            msg,
            "Xác nhận",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
    );
    return c == JOptionPane.YES_OPTION;
}

    public void showMessage(String msg) {
        JOptionPane.showMessageDialog(this, msg);
    }

    public JTable getTable() {
        return tbl;
    }

    public String getMaHD() {
        return maHD;
    }

    public JPanel getPreviousView() {
        return previousView;
    }
}
