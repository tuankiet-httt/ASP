/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;

import Model.NguoiDung;
import Repository.NguoiDungRepository;

/**
 *
 * @author Admin
 */
public class AuthService {
    private NguoiDungRepository userRepo;
    
    // Biến static để lưu người dùng hiện tại đang đăng nhập (Session)
    public static NguoiDung userLogin = null;

    public AuthService() {
        this.userRepo = new NguoiDungRepository();
    }

    public String login(String username, String password) {
        // 1. Kiểm tra rỗng
        if (username.isEmpty() || password.isEmpty()) {
            return "Vui lòng nhập đầy đủ tài khoản và mật khẩu!";
        }

        // 2. Gọi Repository kiểm tra trong DB
        NguoiDung user = userRepo.checkLogin(username, password);

        if (user != null) {
            userLogin = user; // Lưu vào session
            return "SUCCESS"; 
        } else {
            return "Sai tên đăng nhập hoặc mật khẩu!";
        }
    }

    public void logout() {
        userLogin = null;
    }
}
