package controller;

import model.ChiTietHoaDon;
import service.ChiTietHoaDonService;
import view.ChiTietHoaDonView;
import java.util.List;

public class ChiTietHoaDonController {

    private ChiTietHoaDonView view;
    private ChiTietHoaDonService service = new ChiTietHoaDonService();
    private String maSPCu;

    public ChiTietHoaDonController(ChiTietHoaDonView view) {
        this.view = view;
    }

    public void loadCT(String maHD) {
        List<ChiTietHoaDon> list = service.getByMaHD(maHD);
        view.loadCTTable(list);
    }

    public void setMaSPCu(String ma) {
        this.maSPCu = ma;
    }

    public void addCT() {

    if (!view.confirm("Bạn có chắc muốn thêm sản phẩm vào hóa đơn?")) {
        return;
    }

    ChiTietHoaDon ct = view.getCTForm();
    if (ct != null) {
        service.add(ct);
        loadCT(view.getMaHD());
        view.showMessage("Thêm thành công!");
    }
}


    public void updateCT() {

    if (!view.confirm("Bạn có chắc muốn sửa chi tiết hóa đơn?")) {
        return;
    }

    ChiTietHoaDon ct = view.getCTForm();
    if (ct != null) {
        service.update(ct, maSPCu);
        loadCT(view.getMaHD());
        view.showMessage("Sửa thành công!");
    }
}

    
    // ================================
    //       THANH TOÁN → XUẤT PDF
    // ================================
    public void thanhToanPDF() {
    if (!view.confirm("Xác nhận thanh toán hóa đơn?")) {
        return;
    }

    try {
        view.exportBillToPDF();
        service.updateTongTien(view.getMaHD());
        view.showMessage("Thanh toán thành công!");

        view.dispose();

    } catch (Exception e) {
        view.showMessage("Lỗi thanh toán!");
    }
}


}
