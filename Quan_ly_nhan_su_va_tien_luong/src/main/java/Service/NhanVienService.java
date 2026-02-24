/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;

import Model.NhanVien;
import Repository.NhanVienRepository;
import java.io.File;
import java.util.List;

/**
 *
 * @author Admin
 */
public class NhanVienService {

    private final NhanVienRepository nvRepo;

    public NhanVienService() {
        this.nvRepo = new NhanVienRepository();
    }

    public List<NhanVien> selectAllByPhongBan(String maPB) {
        return nvRepo.selectAllByPhongBan(maPB);
    }

    // Lấy toàn bộ danh sách nhân viên
    public List<NhanVien> getAllNhanVien() {
        return nvRepo.selectAll();
    }

    // Logic thêm nhân viên
    public String addNhanVien(NhanVien nv) {
        if (nv.getHoTen().isEmpty()) {
            return "Họ tên không được trống!";
        }

        // Chỉ lưu tên file ảnh (nguyen-van-a.jpg) thay vì C:/Desktop/...
        if (nv.getHinhAnh() != null) {
            File f = new File(nv.getHinhAnh());
            nv.setHinhAnh(f.getName());
        }

        return nvRepo.themNV(nv) > 0 ? "Thành công!" : "Thất bại!";
    }

    // Logic cập nhật nhân viên
    public String updateNhanVien(NhanVien nv) {
        if (nv.getMaNV() <= 0) {
            return "Mã nhân viên không hợp lệ!";
        }

        int result = nvRepo.capnhatNhanVien(nv);
        return result > 0 ? "Cập nhật thành công!" : "Cập nhật thất bại!";
    }

    // Logic xóa nhân viên
    public String deleteNhanVien(NhanVien nv) {
        // Ở đây có thể thêm logic kiểm tra xem nhân viên có đang nằm trong bảng Luong không
        // Nếu có thì không cho xóa để tránh lỗi ràng buộc (Foreign Key)

        int result = nvRepo.xoaNV(nv);
        return result > 0 ? "Xóa nhân viên thành công!" : "Không thể xóa nhân viên này!";
    }

    public List<NhanVien> findByTen(String hoTen) {
        if (hoTen == null || hoTen.trim().isEmpty()) {
            return nvRepo.selectAll(); // Nếu trống thì trả về tất cả
        }
        return nvRepo.getListByTenNV(hoTen);
    }
}
