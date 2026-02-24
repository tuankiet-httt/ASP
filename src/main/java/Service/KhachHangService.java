package service;

import model.KhachHang;
import repository.KhachHangRepository;
import java.util.List;

public class KhachHangService {

    private KhachHangRepository repo = new KhachHangRepository();
    
    public List<String> getAllMaKH() {
    return repo.getAll().stream()
            .map(kh -> kh.getMaKH())
            .toList();
}



    public List<KhachHang> getAll() {
        return repo.getAll();
    }

    public boolean add(KhachHang kh) { return repo.add(kh); }

    public boolean update(KhachHang kh) { return repo.update(kh); }

    public boolean delete(String ma) { return repo.delete(ma); }
}
