package controller;

import model.NhanVien;
import service.NhanVienService;
import view.NhanVienView;

public class NhanVienController {

    private NhanVienView view;
    private NhanVienService service = new NhanVienService();
    private String role;

    public NhanVienController(NhanVienView view, String role) {
        this.view = view;
        this.role = role;
    }

    public void loadTable() {
        view.loadToTable(service.getAll());
    }

    public void addNV() {
    if (!role.equals("Quản lý")) {
        view.showMessage("Bạn không có quyền thêm nhân viên!");
        return;
    }

    String error = view.validateForm();
    if (error != null) {
        view.showMessage(error);
        return;
    }

    String maNV = service.generateMaNV();

    NhanVien nv = new NhanVien(
            maNV,
            view.getTenNV(),
            view.getChucVu(),
            view.getSDT()
    );

    if (service.add(nv)) {
        view.showMessage("Thêm thành công!");
        loadTable();
        view.clearForm();
    } else {
        view.showMessage("Thêm thất bại!");
    }
}


    // ===========================
    //          SỬA NV
    // ===========================
    public void updateNV() {
    if (!role.equals("Quản lý")) {
        view.showMessage("Bạn không có quyền sửa!");
        return;
    }

    if (view.getMaNV().isEmpty()) {
        view.showMessage("Vui lòng chọn nhân viên cần sửa!");
        return;
    }

    String error = view.validateForm();
    if (error != null) {
        view.showMessage(error);
        return;
    }

    NhanVien nv = view.getForm();

    if (service.update(nv)) {
        view.showMessage("Sửa thành công!");
        loadTable();
    } else {
        view.showMessage("Sửa thất bại!");
    }
}

    // ===========================
    //          XÓA NV
    // ===========================
   public void deleteNV() {
    if (!role.equals("Quản lý")) {
        view.showMessage("Bạn không có quyền xóa!");
        return;
    }

    if (view.getMaNV().isEmpty()) {
        view.showMessage("Vui lòng chọn nhân viên cần xóa!");
        return;
    }

    if (service.delete(view.getMaNV())) {
        view.showMessage("Xóa thành công!");
        loadTable();
        view.clearForm();
    } else {
        view.showMessage("Xóa thất bại!");
    }
}

}
