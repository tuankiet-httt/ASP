/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Service.AuthService;
import View.DangNhapView;
import View.MainView1;

/**
 *
 * @author Admin
 */
public class DangNhapController {

    private DangNhapView view;
    private AuthService service;

    public DangNhapController(DangNhapView view, AuthService service) {
        this.view = view;
        this.service = service;

        // Thiết lập vị trí form ra giữa màn hình
        this.view.setLocationRelativeTo(null);

        // Gán sự kiện cho các nút bấm trên View
        initEvents();
    }

    private void initEvents() {
        // Sự kiện nút Đăng nhập
        view.actionDangNhap(e -> xuLyDangNhap());

        // Sự kiện nút Kết thúc
        view.actionThoat(e -> {
            System.exit(0);
        });
    }

    private void xuLyDangNhap() {
        String username = view.getTenTK();
        String password = view.getMK();

        // Gọi Service xử lý logic
        String result = service.login(username, password);

        if (result.equals("SUCCESS")) {
            view.thong_bao("Đăng nhập thành công!");
            view.dispose(); // Đóng form đăng nhập

            // ĐOẠN QUAN TRỌNG:
            java.awt.EventQueue.invokeLater(() -> {
                // 1. Khởi tạo View
                View.MainView1 mainView = new View.MainView1();

                // 2. PHẢI khởi tạo Controller và truyền View vào
                // Nếu thiếu dòng này, các sự kiện mniNhanVienAction... sẽ không bao giờ được gọi
                new Controller.MainController(mainView);

                // 3. Hiển thị
                mainView.setVisible(true);
            });
        } else {
            // Hiển thị lỗi (Vui lòng nhập đầy đủ hoặc Sai tài khoản...)
            view.thong_bao(result);
        }
    }
}
