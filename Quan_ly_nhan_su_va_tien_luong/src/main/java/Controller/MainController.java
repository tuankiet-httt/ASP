/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Service.LuongNhanVienService;
import Service.NhanVienService;
import Service.PhongBanService;
import View.LuongNhanVienView;

import View.MainView1;
import View.NhanVienView;
import View.NhanVienView1;
import View.PhongBanView;
import View.ThongKeView;

/**
 *
 * @author Admin
 */
public class MainController {

    private MainView1 mainView;

    public MainController(MainView1 view) {
        this.mainView = view;
        initEvents(); // CỰC KỲ QUAN TRỌNG: Phải gọi hàm này để kích hoạt lắng nghe menu
    }

    private void initEvents() {
        // 1. Khi chọn menu Nhân Viên
        mainView.mniNhanVienAction(e -> {
            // Mở form Nhân viên
            NhanVienView1 nvView = new NhanVienView1();
            NhanVienService nvService = new NhanVienService();
            new NhanVienController(nvView, nvService);
            nvView.setVisible(true);

            // KHẮC PHỤC: Đóng form Main hiện tại
            mainView.dispose();
        });

        // 2. Khi chọn menu Phòng Ban
        mainView.mniPhongBanAction(e -> {
            PhongBanView pbView = new PhongBanView();
            PhongBanService pbService = new PhongBanService();
            new PhongBanController(pbView, pbService);
            pbView.setVisible(true);

            // KHẮC PHỤC: Đóng form Main hiện tại
            mainView.dispose();
        });

        // 3. Khi chọn menu Lương nhân viên
        mainView.mniLuongNhanVienAction(e -> {
            LuongNhanVienView lnvView = new LuongNhanVienView();
            LuongNhanVienService lnvService = new LuongNhanVienService();
            new LuongNhanVienController(lnvView, lnvService);
            lnvView.setVisible(true);

            // KHẮC PHỤC: Đóng form Main hiện tại
            mainView.dispose();
        });

        // 4. Khi chọn menu Thống kê
        mainView.mniThongKeAction(e -> {
            ThongKeView tkView = new ThongKeView();
            new ThongKeController(tkView);
            tkView.setVisible(true);

            // KHẮC PHỤC: Đóng form Main hiện tại
            mainView.dispose();
        });

        // --- CÁC SỰ KIỆN HỆ THỐNG GIỮ NGUYÊN ---
        mainView.mniKetThucAction(e -> {
            if (mainView.xacNhan("Xác nhận thoát app ?", "Thông báo")) {
                System.exit(0);
            }
        });

        mainView.mniDangXuatAction(e -> {
            if (mainView.xacNhan("Xác nhận đăng xuất tài khoản ?", "Thông báo")) {
                mainView.dispose();
                Service.AuthService.userLogin = null;
                java.awt.EventQueue.invokeLater(() -> {
                    View.DangNhapView loginView = new View.DangNhapView();
                    Service.AuthService authService = new Service.AuthService();
                    new Controller.DangNhapController(loginView, authService);
                    loginView.setVisible(true);
                });
            }
        });
    }
}
