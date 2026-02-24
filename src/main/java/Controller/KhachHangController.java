package controller;

import model.KhachHang;
import service.KhachHangService;
import view.KhachHangView;

public class KhachHangController {

    private KhachHangView view;
    private KhachHangService service = new KhachHangService();
    private String role;

    public KhachHangController(KhachHangView view, String role) {
        this.view = view;
        this.role = role;
    }

    public void loadTable() {
        view.loadToTable(service.getAll());
    }

    public void addKH() {
        if (!role.equals("Quản lý")) {
            view.showMessage("Bạn không có quyền thêm khách hàng!");
            return;
        }

        KhachHang kh = view.getForm();

        if (kh.getMaKH().trim().isEmpty()) {
            view.showMessage("Mã khách hàng không được để trống!");
            return;
        }

        if (service.add(kh)) {
            view.showMessage("Thêm thành công!");
            loadTable();
        } else {
            view.showMessage("Thêm thất bại! (Có thể mã KH đã tồn tại)");
        }
    }

    public void updateKH() {
        if (!role.equals("Quản lý")) {
            view.showMessage("Bạn không có quyền sửa khách hàng!");
            return;
        }

        KhachHang kh = view.getForm();

        if (service.update(kh)) {
            view.showMessage("Sửa thành công!");
            loadTable();
        } else {
            view.showMessage("Sửa thất bại!");
        }
    }

    public void deleteKH() {
        if (!role.equals("Quản lý")) {
            view.showMessage("Bạn không có quyền xóa khách hàng!");
            return;
        }

        String ma = view.getMaKH();

        if (ma.trim().isEmpty()) {
            view.showMessage("Vui lòng chọn khách hàng để xóa!");
            return;
        }

        if (service.delete(ma)) {
            view.showMessage("Xóa thành công!");
            loadTable();
        } else {
            view.showMessage("Xóa thất bại!");
        }
    }
}
