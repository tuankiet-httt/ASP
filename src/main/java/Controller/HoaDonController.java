package controller;

import service.HoaDonService;
import service.NhanVienService;
import service.KhachHangService;
import view.HoaDonView;
import view.ChiTietHoaDonView;
import model.HoaDon;

import javax.swing.*;

public class HoaDonController {

    private HoaDonView view;
    private HoaDonService service = new HoaDonService();
    private NhanVienService nvService = new NhanVienService();
    private KhachHangService khService = new KhachHangService();

    public HoaDonController(HoaDonView view) {
        this.view = view;

        view.setCreateHoaDonAction(this::addHD);
        view.setOpenCTAction(this::openCTHoaDon);
        view.setDeleteAction(this::deleteHoaDon);

        loadData();
    }

    public void loadData() {
        view.loadTable(service.getAll());
        view.loadMaNV(nvService.getAllMaNV());
        view.loadMaKH(khService.getAllMaKH());
    }

    // ======================== THÊM HÓA ĐƠN =========================
    public void addHD() {
    HoaDon hd = new HoaDon();

    // ⭐ Tự sinh mã
    String newMa = service.generateMaHD();
    hd.setMaHD(newMa);

    // ⭐ Cập nhật txt vào UI
    view.setMaHD(newMa);

    // ⭐ Lấy dữ liệu từ view
    hd.setNgayLap(view.getNgayLapInput());
    hd.setMaNV(view.getMaNVInput());
    hd.setMaKH(view.getMaKHInput());
    hd.setTongTien(0);

    // ⭐ Lưu vào database
    if (service.add(hd)) {
        view.showMessage("Tạo hóa đơn thành công! Mã: " + newMa);
        loadData();
    } else {
        view.showMessage("Thêm hóa đơn thất bại!");
    }
}


    // ======================== XEM CHI TIẾT =========================
    public void openCTHoaDon() {
        String ma = view.getSelectedMaHD();
        if (ma == null) {
            view.showMessage("Hãy chọn hóa đơn!");
            return;
        }

        ChiTietHoaDonView ct = new ChiTietHoaDonView(ma);
        ct.setPreviousView(view);
        ct.setVisible(true);
    }

    // ======================== XÓA HÓA ĐƠN =========================
    public void deleteHoaDon() {
        String ma = view.getSelectedMaHD();
        if (ma == null) {
            view.showMessage("Hãy chọn hóa đơn cần xóa!");
            return;
        }

        int c = JOptionPane.showConfirmDialog(null,
                "Xóa hóa đơn " + ma + "?",
                "Xác nhận",
                JOptionPane.YES_NO_OPTION);

        if (c == JOptionPane.YES_OPTION) {

            if (service.delete(ma))
                view.showMessage("Xóa thành công!");
            else
                view.showMessage("Không thể xóa!");

            loadData();
        }
    }
}
