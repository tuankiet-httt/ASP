/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.PhongBan;
import Service.PhongBanService;
import View.PhongBanView;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class PhongBanController {

    private PhongBanView view;
    private PhongBanService service;

    public PhongBanController(PhongBanView view, PhongBanService service) {
        this.view = view;
        this.service = service;

        // Xử lý sự kiện click vào bảng để đổ dữ liệu lên Form
        view.getTblPhongBan().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                getPB();
            }
        });
        init();
    }

    
    private void init() {
        loadTable();
        // Đăng ký các sự kiện nút bấm
        view.getBtnThem(e -> themPB());
        view.getBtnXoa(e -> xoaPB());
        view.getBtnSua(e -> suaPB());
        view.getBtnLamMoi(e -> lamMoiForm());
        view.addBtnQuayLaiListener(e -> quayLaiTrangChu());
    }

    private void loadTable() {
        List<PhongBan> ds = service.selectAll();
        view.hienThiDSPhongBan(ds);
    }

    private void quayLaiTrangChu() {
        View.MainView1 mainV = new View.MainView1();
        new Controller.MainController(mainV);
        mainV.setVisible(true);
        view.dispose();
    }

    // Hàm bổ trợ để kiểm tra dữ liệu nhập từ View
    private PhongBan validateForm(boolean isEdit) {
        try {
            // Lấy dữ liệu từ view (Lưu ý: getTxtMaPhongBan() của bạn trả về int)
            int maPB = view.getTxtMaPhongBan();
            String tenPB = view.getTxtTenPhongBan().trim();

            // Nếu là Thêm mới (isEdit = false), mã phải > 0. 
            // Trong View của bạn, nếu trống hoặc nhập chữ nó trả về 0.
            if (!isEdit && maPB <= 0) {
                view.thong_bao("Mã phòng ban phải là số dương và không được để trống!");
                view.maPhongBanRequestFocus();
                return null;
            }

            if (tenPB.isEmpty()) {
                view.thong_bao("Tên phòng ban không được để trống!");
                view.tenPhongBanRequestFocus();
                return null;
            }

            return new PhongBan(maPB, tenPB);
        } catch (Exception e) {
            view.thong_bao("Lỗi định dạng dữ liệu!");
            return null;
        }
    }

    private void themPB() {
        // Truyền false vì đây là thao tác thêm mới
        PhongBan pb = validateForm(false);
        if (pb != null) {
            if (view.xac_nhan("Xác nhận thêm phòng ban mới?", "Xác nhận")) {
                int result = service.themPB(pb);
                if (result > 0) {
                    view.thong_bao("Thêm thành công!");
                    loadTable();
                    lamMoiForm();
                } else {
                    view.thong_bao("Thêm thất bại! Mã phòng ban này có thể đã tồn tại.");
                }
            }
        }
    }

    private void xoaPB() {
        // Kiểm tra xem người dùng đã chọn dòng nào trên bảng chưa
        int row = view.getTblPhongBan().getSelectedRow();
        if (row < 0) {
            view.thong_bao("Vui lòng chọn phòng ban cần xóa từ bảng!");
            return;
        }

        // Lấy dữ liệu từ bảng để đảm bảo xóa đúng đối tượng đang chọn
        int maPB = Integer.parseInt(view.getTblPhongBan().getValueAt(row, 0).toString());
        String tenPB = view.getTblPhongBan().getValueAt(row, 1).toString();
        PhongBan pb = new PhongBan(maPB, tenPB);

        if (view.xac_nhan("Bạn có chắc chắn muốn xóa phòng ban [" + tenPB + "]?", "Cảnh báo")) {
            int result = service.xoaPB(pb);
            if (result > 0) {
                view.thong_bao("Xóa thành công!");
                loadTable();
                lamMoiForm();
            } else {
                view.thong_bao("Xóa thất bại! Phòng ban có thể đang chứa nhân viên.");
            }
        }
    }

    private void suaPB() {
        int row = view.getTblPhongBan().getSelectedRow();
        if (row < 0) {
            view.thong_bao("Vui lòng chọn một dòng từ bảng để sửa!");
            return;
        }

        // Truyền true vì đây là thao tác sửa
        PhongBan pb = validateForm(true);
        if (pb != null) {
            if (view.xac_nhan("Lưu các thay đổi cho phòng ban này?", "Xác nhận")) {
                int result = service.capnhatPB(pb);
                if (result > 0) {
                    view.thong_bao("Cập nhật thành công!");
                    loadTable();
                } else {
                    view.thong_bao("Cập nhật thất bại!");
                }
            }
        }
    }

    private void getPB() {
        int r = view.getTblPhongBan().getSelectedRow();
        if (r >= 0) {
            int maPB = Integer.parseInt(view.getTblPhongBan().getValueAt(r, 0).toString());
            String tenPB = view.getTblPhongBan().getValueAt(r, 1).toString();
            PhongBan pb = new PhongBan(maPB, tenPB);
            view.hien_thi_TT_PB(pb);
        }
    }

    private void lamMoiForm() {
        view.xoaTrangForm();
        // Bỏ chọn dòng trên bảng khi làm mới
        view.getTblPhongBan().clearSelection();
    }
}
