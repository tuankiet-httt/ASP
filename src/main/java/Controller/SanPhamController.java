package controller;

import model.SanPham;
import service.SanPhamService;
import view.SanPhamView;

import java.util.List;

public class SanPhamController {

    private SanPhamView view;
    private SanPhamService service = new SanPhamService();
    private String role;

    public SanPhamController(SanPhamView view, String role) {
        this.view = view;
        this.role = role;
    }

    // ================= LOAD TABLE ==================
    public void loadTable() {
        List<SanPham> list = service.getAll();
        view.loadToTable(list);
    }

    // ============== LOAD TÊN SP LÊN COMBOBOX =============
    public void loadTenSPToCombo() {
        List<String> listTen = service.getAllTenSP();
        for (String ten : listTen) {
            view.addTenSPToCombo(ten);
        }
    }

    // ======= TẠO MÃ SẢN PHẨM MỚI (SP001, SP002, ...) =======
    public void setNewMaSP() {
        String newMa = service.generateMaSP();
        view.setMaSP(newMa);
    }

    // ================== THÊM ======================
    public void addSP() {

    if (!view.confirm("Bạn có chắc muốn thêm sản phẩm không?"))
        return;

    SanPham sp = view.getForm();
if (sp == null) return;

// Chỉ dùng mã auto khi thêm
sp.setMaSP(service.generateMaSP());


    if (service.insert(sp)) {
        view.showMessage("Thêm thành công!");
        loadTable();
        view.clearForm();    // txtMa sẽ trống, đúng ý bạn
    } else {
        view.showMessage("Thêm thất bại!");
    }
}

    // ================== SỬA ======================
    public void updateSP() {

        if (!role.equals("Quản lý")) {
            view.showMessage("Bạn không có quyền sửa!");
            return;
        }

        if (!view.confirm("Bạn có chắc muốn sửa sản phẩm không?"))
            return;

        SanPham sp = view.getForm();
        if (sp == null) return;

        if (service.update(sp)) {
            view.showMessage("Sửa thành công!");
            loadTable();
        } else {
            view.showMessage("Sửa thất bại!");
        }
    }

    // ================== XÓA ======================
    public void deleteSP() {
    int row = view.getSelectedRow();

if (row < 0) {
    view.showMessage("Vui lòng chọn dòng cần xoá!");
    return;
}

String ma = view.getValueAt(row, 0);

if (ma == null || ma.trim().isEmpty()) {
    // XÓA DÒNG KHÔNG CÓ MÃ SP
    view.removeRow(row);
    view.showMessage("Đã xoá dòng không có mã sản phẩm!");
    return;
}


    if (!view.confirm("Bạn có chắc muốn xóa SP: " + ma + " ?"))
        return;

    if (service.delete(ma)) {
        view.showMessage("Xóa thành công!");
        loadTable();
        view.clearForm();
    } else {
        view.showMessage("Xóa thất bại!");
    }
}

    public void searchSP() {
    String keyword = view.getSearchText(); // lấy từ ô tìm kiếm trong view

    List<SanPham> list = service.searchByTen(keyword);
    view.loadToTable(list);
}

}
