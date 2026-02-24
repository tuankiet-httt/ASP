package service;

import model.TaiKhoan;
import repository.TaiKhoanRepository;

public class TaiKhoanService {

    private TaiKhoanRepository repo = new TaiKhoanRepository();

    public TaiKhoan login(String user, String pass) {
        return repo.checkLogin(user, pass);
    }
}
