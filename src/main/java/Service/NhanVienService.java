package service;

import java.util.List;
import model.NhanVien;
import repository.NhanVienRepository;

public class NhanVienService {

    private NhanVienRepository repo = new NhanVienRepository();
    
    public List<String> getAllMaNV() {
    return repo.getAllMaNV();
}


    public List<NhanVien> getAll() {
        return repo.getAll();
    }

    public boolean add(NhanVien nv) {
        return repo.add(nv);
    }

    public boolean update(NhanVien nv) {
        return repo.update(nv);
    }

    public boolean delete(String ma) {
        return repo.delete(ma);
    }
    
    public String generateMaNV() {
    return repo.generateMaNV();
}

}
