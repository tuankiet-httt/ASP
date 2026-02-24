/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.NhanVien;
import Model.PhongBan;
import Service.NhanVienService;
import Service.PdfExporter;
import Service.PhongBanService;
import View.MainView1;
import View.MainView1;
import View.NhanVienView;
import View.NhanVienView1;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Admin
 */
public class NhanVienController {

    private NhanVienView1 view;
    private NhanVienService service;
    private PhongBanService phongBanService;

    public NhanVienController(NhanVienView1 view, NhanVienService service) {
        this.view = view;
        this.service = service;
        phongBanService = new PhongBanService();

        init();

        // Xử lý sự kiện click vào bảng để đổ dữ liệu lên Form
        view.getTblNhanVien().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                hienThiChiTietNhanVien();
            }
        });
    }

    private void init() {
        loadTable(); // Load toàn bộ NV khi vừa mở lên

        // 1. Đổ danh sách Tên phòng ban vào ComboBox
        view.hien_thi_DS_PhongBan(phongBanService.selectAll());

        // 2. Đăng ký sự kiện khi người dùng chọn một item trong ComboBox
        view.addCbxPhongBanListener(e -> hien_thi_DSNV_theo_PhongBan());

        // Các nút bấm khác
        view.addBtnThemListener(e -> themNhanVien());
        view.addBtnSuaListener(e -> suaNhanVien());
        view.addBtnXoaListener(e -> xoaNhanVien());
        view.addBtnLamMoiListener(e -> lamMoiForm());

        view.addBtnInPDFListener(e -> inChiTietNhanVienPDF());

        view.addBtnQuayLaiListener(e -> quayLaiTrangChu());

        view.addTimKiemListener(new javax.swing.event.DocumentListener() {
            @Override
            public void insertUpdate(javax.swing.event.DocumentEvent e) {
                thucHienTimKiem();
            }

            @Override
            public void removeUpdate(javax.swing.event.DocumentEvent e) {
                thucHienTimKiem();
            }

            @Override
            public void changedUpdate(javax.swing.event.DocumentEvent e) {
                thucHienTimKiem();
            }
        });

    }

    private void quayLaiTrangChu() {
        // 1. Khởi tạo lại form MainView
        View.MainView1 mainV = new View.MainView1();

        // 2. Kết nối MainView với MainController để các menu hoạt động lại
        new Controller.MainController(mainV);

        // 3. Hiển thị trang chủ
        mainV.setVisible(true);

        // 4. Đóng (giải phóng) form nhân viên hiện tại
        view.dispose();
    }

    // Thêm hàm này vào NhanVienController.java
    private void inChiTietNhanVienPDF() {
        // 1. Lấy dữ liệu từ các trường đang hiển thị trên Form
        NhanVien nv = view.getNhanVienTuForm();

        // Nếu chưa chọn nhân viên nào (Mã NV trống), báo lỗi
        if (nv == null || String.valueOf(nv.getMaNV()).isEmpty()) {
            view.hienThiThongBao("Vui lòng chọn một nhân viên từ bảng trước khi in!");
            return;
        }

        try {
            PdfExporter exporter = new PdfExporter();
            String fileName = "ChiTiet_NV_" + nv.getMaNV() + ".pdf";

            // Gọi hàm xuất PDF chi tiết đã viết ở bước 1
            exporter.exportChiTietNhanVienToPdf(nv, fileName);

            view.hienThiThongBao("Đã in chi tiết nhân viên " + nv.getHoTen() + " ra file PDF!");
        } catch (Exception e) {
            view.hienThiThongBao("Lỗi khi in PDF: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void thucHienTimKiem() {
        // 1. Lấy từ khóa và chuẩn hóa (xóa khoảng trắng thừa, chuyển về chữ thường)
        String tuKhoa = view.getTxtTimKiem().trim().toLowerCase();

        // 2. Kiểm tra nếu ô tìm kiếm trống
        if (tuKhoa.isEmpty()) {
            loadTable(); // Hiển thị lại toàn bộ danh sách
        } else {
            // 3. Đưa ComboBox Phòng ban về trạng thái mặc định "-- Mời chọn --"
            // Lưu ý: Bạn cần gọi trực tiếp đối tượng ComboBox từ View
            view.getCbxPhongBanSelectedItem();

            // 4. Gọi Service để lấy danh sách nhân viên theo tên (trả về List)
            List<NhanVien> dsLoc = service.findByTen(tuKhoa);

            // 5. Cập nhật bảng hiển thị
            if (dsLoc != null && !dsLoc.isEmpty()) {
                view.hienThiDSNhanVien(dsLoc);
            } else {
                // Nếu không tìm thấy, xóa sạch các dòng cũ trên bảng
                DefaultTableModel model = (DefaultTableModel) view.getTblNhanVien().getModel();
                model.setRowCount(0);
                // Có thể hiển thị một thông báo nhỏ nếu muốn
                // view.hienThiThongBao("Không tìm thấy nhân viên nào phù hợp!");
            }
        }
    }

    private void hien_thi_DSNV_theo_PhongBan() {
        // Lấy tên phòng ban đang chọn
        String tenPB = view.getCbxPhongBanSelectedItem();

        if (tenPB.equals("-- Mời chọn --")) {
            loadTable(); // Nếu chọn mặc định thì hiện tất cả
        } else {
            // Tìm đối tượng PhongBan từ tên để lấy MaPB
            PhongBan pb = phongBanService.getByTenPhongBan(tenPB);
            if (pb != null) {
                // Lấy danh sách NV theo mã phòng ban (Ép kiểu về String nếu DB dùng NVARCHAR)
                List<NhanVien> dsLoc = service.selectAllByPhongBan(String.valueOf(pb.getMaPB()));
                view.hienThiDSNhanVien(dsLoc);
            }
        }
    }

    private void loadTable() {
        List<NhanVien> ds = service.getAllNhanVien();
        view.hienThiDSNhanVien(ds);
    }

    private void themNhanVien() {
        NhanVien nv = view.getNhanVienTuForm();

        // 1. Ràng buộc bỏ trống
        if (nv == null) {
            return; // Lỗi định dạng số đã báo ở View
        }
        if (nv.getHoTen().isEmpty() || nv.getNgaySinh().isEmpty()) {
            view.hienThiThongBao("Vui lòng nhập đầy đủ Họ tên và Ngày sinh!");
            return;
        }

        // 2. Ràng buộc Ngày sinh (Ví dụ: yyyy-mm-dd)
        if (!nv.getNgaySinh().matches("\\d{4}-\\d{2}-\\d{2}")) {
            view.hienThiThongBao("Ngày sinh phải đúng định dạng YYYY-MM-DD!");
            return;
        }

        // 3. Ràng buộc Phòng ban (Giả sử mặc định là 0 nếu chưa chọn hợp lệ)
        if (nv.getMaPB() <= 0) {
            view.hienThiThongBao("Vui lòng chọn hoặc nhập Mã phòng ban hợp lệ!");
            return;
        }

        if (view.xacNhan("Xác nhận thêm nhân viên mới?", "Thêm nhân viên")) {
            // Xử lý ảnh
            String pathAnh = view.getTenFileAnh();
            if (!pathAnh.isEmpty() && new File(pathAnh).isAbsolute()) {
                File file = new File(pathAnh);
                copyAnhVaoProject(file);
                nv.setHinhAnh("images/" + file.getName());
            }

            String thongBao = service.addNhanVien(nv);
            view.hienThiThongBao(thongBao);
            loadTable();
            lamMoiForm();
        }
    }

    private void suaNhanVien() {
        int idSelected = view.getMaNVSelected();
        if (idSelected == -1) {
            view.hienThiThongBao("Vui lòng chọn nhân viên cần sửa từ danh sách bảng!");
            return;
        }

        NhanVien nv = view.getNhanVienTuForm();
        if (nv == null) {
            return;
        }
        nv.setMaNV(idSelected); // Đảm bảo ID không bị thay đổi lung tung

        // Kiểm tra dữ liệu mới có hợp lệ không
        if (nv.getHoTen().isEmpty()) {
            view.hienThiThongBao("Họ tên không được để trống khi cập nhật!");
            return;
        }

        if (view.xacNhan("Lưu thay đổi cho nhân viên này?", "Cập nhật")) {
            String thongBao = service.updateNhanVien(nv);
            view.hienThiThongBao(thongBao);
            loadTable();
        }
    }

    private void xoaNhanVien() {
        int idSelected = view.getMaNVSelected();
        if (idSelected == -1) {
            view.hienThiThongBao("Bạn chưa chọn nhân viên nào để xóa!");
            return;
        }

        // Cảnh báo xác nhận 2 lớp
        if (view.xacNhan("Hành động này không thể hoàn tác. Xóa nhân viên mã: " + idSelected + "?", "Cảnh báo Xóa")) {
            NhanVien nv = new NhanVien();
            nv.setMaNV(idSelected);

            String thongBao = service.deleteNhanVien(nv);
            view.hienThiThongBao(thongBao);
            loadTable();
            lamMoiForm();
        }
    }

    private void hienThiChiTietNhanVien() {
        int r = view.getTblNhanVien().getSelectedRow();
        if (r != -1) {
            // Lấy ID từ cột đầu tiên của dòng được chọn
            int maNV = (int) view.getTblNhanVien().getValueAt(r, 0);

            // Tìm đối tượng trong DB hoặc từ danh sách hiện tại
            List<NhanVien> list = service.getAllNhanVien();
            for (NhanVien nv : list) {
                if (nv.getMaNV() == maNV) {
                    view.hienThiLenForm(nv); // Đổ dữ liệu lên các TextField, ComboBox, Image
                    break;
                }
            }
        }
    }

    public void copyAnhVaoProject(File fileGoc) {
        try {
            Path nguon = fileGoc.toPath();
            // Đích đến là thư mục images trong project
            Path dich = Paths.get("images/" + fileGoc.getName());

            // Tạo thư mục nếu chưa tồn tại
            Files.createDirectories(dich.getParent());

            // Copy và ghi đè nếu ảnh đã tồn tại
            Files.copy(nguon, dich, StandardCopyOption.REPLACE_EXISTING);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void lamMoiForm() {
        view.xoaTrangForm();
    }

    private void quayLaiMenuChinh() {
        MainView1 mv = new MainView1();
        new MainController(mv); // Khởi tạo lại bộ điều khiển cho Main
        mv.setVisible(true);
        view.dispose(); // Đóng form nhân viên hiện tại
    }
}
