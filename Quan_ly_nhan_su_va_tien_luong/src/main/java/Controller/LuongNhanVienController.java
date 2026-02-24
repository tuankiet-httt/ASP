/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.LuongNhanVien;
import Service.ExcelExporter;
import Service.LuongNhanVienService;
import Service.PdfExporter;
import View.LuongNhanVienView;
import View.MainView1;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

/**
 *
 * @author Admin
 * 
 */
public class LuongNhanVienController {

    private LuongNhanVienView view;
    private LuongNhanVienService service;

    public LuongNhanVienController(LuongNhanVienView view, LuongNhanVienService service) {
        this.view = view;
        this.service = service;
        init();
    }

    private void init() {
        loadTable();
        view.getBtnThem(e -> themLuong());
        view.getBtnSua(e -> suaLuong());
        view.getBtnXoa(e -> xoaLuong());
        view.getBtnLamMoi(e -> lamMoi());
        view.getBtnXuatExcel(e -> xuatExcel());
        view.getBtnInPDF(e -> inPDF());
        view.addBtnQuayLaiListener(e -> quayLaiTrangChu());

        view.getTblLuongNhanVien().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                doClickTable();
            }
        });
    }

    private void quayLaiTrangChu() {
        MainView1 mainV = new MainView1();
        new MainController(mainV);
        mainV.setVisible(true);
        view.dispose();
    }

    private LuongNhanVien validateForm(boolean isEdit) {
        // 1. Kiểm tra Mã nhân viên (phải có và > 0)
        int maNV = view.getTxtMaNhanVien();
        if (maNV <= 0) {
            view.thong_bao("Vui lòng nhập Mã nhân viên hợp lệ (số dương)!");
            view.maNhanVienRequestFocus();
            return null;
        }

        // 2. Kiểm tra Lương cơ bản, Hệ số, Phụ cấp (không được để trống/âm)
        int luongCB = view.getTxtLuongCoBan();
        double heSo = view.getTxtHeSoLuong();
        int phuCap = view.getTxtPhuCap();

        if (luongCB <= 0) {
            view.thong_bao("Lương cơ bản phải lớn hơn 0!");
            view.luongCoBanVienRequestFocus();
            return null;
        }
        if (heSo <= 0) {
            view.thong_bao("Hệ số lương phải lớn hơn 0 (ví dụ: 2.3)!");
            view.heSoLuongRequestFocus();
            return null;
        }

        // 3. Kiểm tra Tháng/Năm
        int thang = view.getTxtThang();
        int nam = view.getTxtNam();
        if (thang < 1 || thang > 12) {
            view.thong_bao("Tháng phải từ 1 đến 12!");
            view.thangRequestFocus();
            return null;
        }
        if (nam < 2000 || nam > 2100) {
            view.thong_bao("Năm nhập vào không hợp lý!");
            view.namRequestFocus();
            return null;
        }

        LuongNhanVien l = new LuongNhanVien();
        if (isEdit) {
            l.setMaLuong(view.getTxtMaLuong());
        }
        l.setMaNV(maNV);
        l.setLuongCoBan(luongCB);
        l.setHeSoLuong(heSo);
        l.setPhuCap(phuCap);
        l.setThang(thang);
        l.setNam(nam);
        return l;
    }

    private void xuatExcel() {
        try {
            List<LuongNhanVien> ds = service.getAllLuong();
            ExcelExporter exporter = new ExcelExporter();
            // Bạn có thể dùng JFileChooser để cho người dùng chọn nơi lưu file
            exporter.exportLuongToExcel(ds, "BaoCaoLuong.xlsx");
            view.thong_bao("Đã xuất file Excel thành công!");
        } catch (Exception e) {
            view.thong_bao("Lỗi xuất Excel: " + e.getMessage());
        }
    }

    private void inPDF() {
        try {
            List<LuongNhanVien> ds = service.getAllLuong();
            PdfExporter exporter = new PdfExporter();
            exporter.exportLuongToPdf(ds, "BaoCaoLuong.pdf");
            view.thong_bao("Đã in báo cáo PDF thành công!");
        } catch (Exception e) {
            view.thong_bao("Lỗi in PDF: " + e.getMessage());
        }
    }

    private void loadTable() {
        List<LuongNhanVien> list = service.getAllLuong();
        view.hienThiDSLuongNhanVien(list);
    }

    private void themLuong() {
        LuongNhanVien lnv = validateForm(false);
        if (lnv != null) {
            if (view.xac_nhan("Xác nhận thêm lương cho nhân viên " + lnv.getMaNV() + "?", "Xác nhận")) {
                String msg = service.addLuong(lnv);
                view.thong_bao(msg);
                loadTable();
                if (msg.contains("thành công")) {
                    lamMoi();
                }
            }
        }
    }

    private void suaLuong() {
        int row = view.getTblLuongNhanVien().getSelectedRow();
        if (row == -1) {
            view.thong_bao("Vui lòng chọn bản ghi lương từ bảng để sửa!");
            return;
        }

        LuongNhanVien lnv = validateForm(true);
        if (lnv != null) {
            if (view.xac_nhan("Lưu thay đổi cho bản ghi lương mã " + lnv.getMaLuong() + "?", "Xác nhận sửa")) {
                String msg = service.updateLuong(lnv);
                view.thong_bao(msg);
                loadTable();
            }
        }
    }

    private void xoaLuong() {
        int row = view.getTblLuongNhanVien().getSelectedRow();
        if (row == -1) {
            view.thong_bao("Hãy chọn dòng lương trên bảng mà bạn muốn xóa!");
            return;
        }

        int maLuong = (int) view.getTblLuongNhanVien().getValueAt(row, 0);
        if (view.xac_nhan("Cảnh báo: Bạn có chắc chắn muốn xóa bản ghi lương mã " + maLuong + "?", "Xác nhận xóa")) {
            LuongNhanVien lnv = new LuongNhanVien();
            lnv.setMaLuong(maLuong);
            String msg = service.deleteLuong(lnv);
            view.thong_bao(msg);
            loadTable();
            lamMoi();
        }
    }

    private void doClickTable() {
        int row = view.getTblLuongNhanVien().getSelectedRow();
        if (row != -1) {
            int maLuong = (int) view.getTblLuongNhanVien().getValueAt(row, 0);
            List<LuongNhanVien> ds = service.getAllLuong();
            for (LuongNhanVien l : ds) {
                if (l.getMaLuong() == maLuong) {
                    view.hien_thi_TT_Luong(l);
                    break;
                }
            }
        }
    }

    private LuongNhanVien getLuongFromView() {
        LuongNhanVien l = new LuongNhanVien();
        l.setMaLuong(view.getTxtMaLuong()); // Phương thức lấy MaLuong trong View của bạn
        l.setMaNV(view.getTxtMaNhanVien());
        l.setLuongCoBan(view.getTxtLuongCoBan());
        l.setHeSoLuong((double) view.getTxtHeSoLuong());
        l.setPhuCap(view.getTxtPhuCap());
        l.setThang(view.getTxtThang());
        l.setNam(view.getTxtNam());
        return l;
    }

    private void lamMoi() {
        view.xoaTrangForm();
        loadTable();
    }
}
