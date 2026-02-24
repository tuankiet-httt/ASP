/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.quan_ly_nhan_su_va_tien_luong;

import Controller.DangNhapController;
import Controller.NhanVienController;
import Service.AuthService;
import Service.NhanVienService;
import View.DangNhapView;
import View.NhanVienView;
import javax.swing.UIManager;

/**
 *
 * @author Admin
 */
public class Quan_ly_nhan_su_va_tien_luong {

   public static void main(String[] args) {
        // 1. Thiết lập giao diện giống hệ điều hành (Nimbus hoặc Windows)
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // 2. Khởi tạo các thành phần cốt lõi của màn hình Đăng nhập
        DangNhapView loginView = new DangNhapView();
        AuthService authService = new AuthService();
        
        // 3. Kết nối chúng qua Controller
        // Controller sẽ tự động xử lý logic: Đăng nhập thành công -> Mở MainView
        new DangNhapController(loginView, authService);
        
        // 4. Hiển thị màn hình đăng nhập đầu tiên
        java.awt.EventQueue.invokeLater(() -> {
            loginView.setVisible(true);
        });
    }
}
