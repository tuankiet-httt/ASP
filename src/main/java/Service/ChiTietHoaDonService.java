package service;

import model.ChiTietHoaDon;
import repository.ChiTietHoaDonRepository;
import java.util.List;

public class ChiTietHoaDonService {
    
    private ChiTietHoaDonRepository repo = new ChiTietHoaDonRepository();

    public List<ChiTietHoaDon> getByMaHD(String maHD) {
        return repo.getByHoaDon(maHD);
    }

    public boolean add(ChiTietHoaDon ct) {
        return repo.insert(ct);
    }

    public boolean update(ChiTietHoaDon ct, String maSPCu) {
        return repo.update(ct, maSPCu);
    }

    // ⭐⭐ BỔ SUNG — CẬP NHẬT TỔNG TIỀN HÓA ĐƠN
    public void updateTongTien(String maHD) {
        double tong = repo.getTongTienByMaHD(maHD);
        repo.updateTongTien(maHD, tong);
    }
}
