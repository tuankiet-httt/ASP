package controller;

import model.TaiKhoan;
import repository.TaiKhoanRepository;
import view.DNView;
import view.MainView;

public class DNController {

    private DNView view;
    private TaiKhoanRepository repo;

    public DNController(DNView view) {
        this.view = view;
        this.repo = new TaiKhoanRepository();
    }

    public void login(String user, String pass) {

        if (user.isEmpty() || pass.isEmpty()) {
            view.showMessage("Vui lòng nhập đầy đủ thông tin!");
            return;
        }

        TaiKhoan tk = repo.checkLogin(user, pass);

        if (tk == null) {
            view.showMessage("Sai tên đăng nhập hoặc mật khẩu!");
            return;
        }

        view.showMessage("Đăng nhập thành công!");
        view.dispose();

        // Mở giao diện chính
        new MainView(tk.getTenDangNhap(), tk.getVaiTro()).setVisible(true);
    }
}
