package controller;

import service.DoanhThuService;
import view.DoanhThuView;

import java.text.SimpleDateFormat;

public class DoanhThuController {

    private DoanhThuView view;
    private DoanhThuService service = new DoanhThuService();

    public DoanhThuController(DoanhThuView view) {
        this.view = view;
    }

    public void thongKe() {
        try {
            String from = view.getFromDate();
            String to = view.getToDate();

            // Kiểm tra rỗng
            if (from.isEmpty() || to.isEmpty()) {
                view.showMessage("Vui lòng nhập đầy đủ ngày!");
                return;
            }

            // Kiểm tra định dạng ngày dd/MM/yyyy
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            sdf.setLenient(false);

            var d1 = sdf.parse(from);
            var d2 = sdf.parse(to);

            if (d1.after(d2)) {
                view.showMessage("Từ ngày phải nhỏ hơn Đến ngày!");
                return;
            }

            // Chuyển sang SQL yyyy-MM-dd
            String sqlFrom = new java.sql.Date(d1.getTime()).toString();
            String sqlTo = new java.sql.Date(d2.getTime()).toString();

            // Lấy danh sách hóa đơn
            var list = service.getDoanhThu(sqlFrom, sqlTo);

            if (list == null || list.isEmpty()) {
                view.showMessage("Không có dữ liệu!");
                return;
            }

            view.loadTable(list);

            // ===========================
            // TÍNH TỔNG DOANH THU
            // ===========================
            double tong = service.getTongDoanhThu(sqlFrom, sqlTo);
            view.setTongDoanhThu(tong);

        } catch (Exception e) {
            view.showMessage("Ngày không hợp lệ! Định dạng đúng: dd/MM/yyyy");
        }
    }

    public void xuatExcel() {
        service.exportExcel(view.getModel());
        view.showMessage("Xuất Excel thành công!");
    }
}
