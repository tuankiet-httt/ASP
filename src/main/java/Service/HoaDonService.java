package service;

import model.HoaDon;
import repository.HoaDonRepository;

import java.util.List;

public class HoaDonService {

    private HoaDonRepository repo = new HoaDonRepository();

    public List<HoaDon> getAll() {
        return repo.getAll();
    }

    public boolean add(HoaDon hd) {
        return repo.insert(hd);
    }

    public boolean delete(String maHD) {
        return repo.delete(maHD);
    }

    public String generateMaHD() {
        return repo.generateMaHD();
    }

    public void updateTongTien(String maHD, double tong) {
        repo.updateTongTien(maHD, tong);
    }
}
