/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;

import Model.LuongNhanVien;
import Repository.LuongNhanVienRepository;
import java.util.List;

/**
 *
 * @author Admin
 */
public class LuongNhanVienService {
    private final LuongNhanVienRepository luongRepo;

    public LuongNhanVienService() {
        this.luongRepo = new LuongNhanVienRepository();
    }

    public List<LuongNhanVien> getAllLuong() {
        return luongRepo.selectAll();
    }

    public String addLuong(LuongNhanVien lnv) {
        if (lnv.getMaNV() <= 0) return "Mã nhân viên không hợp lệ!";
        if (lnv.getLuongCoBan() < 0) return "Lương cơ bản không được âm!";
        
        int result = luongRepo.themLuong(lnv);
        return result > 0 ? "Thêm bảng lương thành công!" : "Thêm thất bại!";
    }

    public String updateLuong(LuongNhanVien lnv) {
        if (lnv.getMaLuong() <= 0) return "Vui lòng chọn bảng lương cần sửa!";
        
        int result = luongRepo.capnhatLuong(lnv);
        return result > 0 ? "Cập nhật thành công!" : "Cập nhật thất bại!";
    }

    public String deleteLuong(LuongNhanVien lnv) {
        if (lnv.getMaLuong() <= 0) return "Vui lòng chọn bảng lương cần xóa!";
        
        int result = luongRepo.xoaLuong(lnv);
        return result > 0 ? "Xóa thành công!" : "Xóa thất bại!";
    }
}
