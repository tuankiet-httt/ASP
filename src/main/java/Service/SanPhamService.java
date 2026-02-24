package service;

import Data.DataConnection;
import model.SanPham;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SanPhamService {

    // Lấy tất cả sản phẩm
    public List<SanPham> getAll() {
        List<SanPham> list = new ArrayList<>();

        String sql = "SELECT maSP, tenSP, gia, soLuongTon, hinh FROM SanPham";

        try (Connection con = DataConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new SanPham(
                        rs.getString("maSP"),
                        rs.getString("tenSP"),
                        rs.getDouble("gia"),
                        rs.getInt("soLuongTon"),
                        rs.getString("hinh")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // Chuyển sang table data
    public List<Object[]> toTableData(List<SanPham> list) {
        List<Object[]> data = new ArrayList<>();
        for (SanPham sp : list) {
            data.add(new Object[]{
    sp.getMaSP(),
    sp.getTenSP(),
    sp.getGia(),
    sp.getSoLuongTon()
});

        }
        return data;
    }

    // Thêm sản phẩm
    public boolean insert(SanPham sp) {
    String sql = "INSERT INTO SanPham(maSP, tenSP, gia, soLuongTon, hinh) VALUES (?, ?, ?, ?, ?)";

    try (Connection con = DataConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, sp.getMaSP()); // ← DÙNG MÃ TỪ VIEW
        ps.setString(2, sp.getTenSP());
        ps.setDouble(3, sp.getGia());
        ps.setInt(4, sp.getSoLuongTon());
        ps.setString(5, sp.getHinh());

        return ps.executeUpdate() > 0;

    } catch (Exception e) {
        e.printStackTrace();
    }
    return false;
}



    // Cập nhật
    public boolean update(SanPham sp) {
        String sql = "UPDATE SanPham SET tenSP=?, gia=?, soLuongTon=?, hinh=? WHERE maSP=?";
        try (Connection con = DataConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, sp.getTenSP());
            ps.setDouble(2, sp.getGia());
            ps.setInt(3, sp.getSoLuongTon());
            ps.setString(4, sp.getHinh());
            ps.setString(5, sp.getMaSP());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // Xóa
    public boolean delete(String ma) {
        String sql = "DELETE FROM SanPham WHERE maSP=?";
        try (Connection con = DataConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, ma);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // Lấy tên SP
    public List<String> getAllTenSP() {
        List<String> list = new ArrayList<>();
        String sql = "SELECT tenSP FROM SanPham";

        try (Connection con = DataConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) list.add(rs.getString(1));

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // Lấy mã SP
    public List<String> getAllMaSP() {
        List<String> list = new ArrayList<>();
        String sql = "SELECT maSP FROM SanPham";

        try (Connection con = DataConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) list.add(rs.getString(1));

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
    public String generateMaSP() {
    String sql = "SELECT maSP FROM SanPham";

    try (Connection con = DataConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        int max = 0;

        while (rs.next()) {
            String ma = rs.getString(1); // Ví dụ: SP007

            // Bỏ qua giá trị null hoặc chuỗi rỗng
            if (ma == null || ma.length() < 3) continue;

            try {
                int number = Integer.parseInt(ma.substring(2));
                if (number > max) max = number;
            } catch (Exception ignored) {}
        }

        max++; // tăng số lớn nhất lên 1

        return "SP" + String.format("%03d", max);
    } catch (Exception e) {
        e.printStackTrace();
    }

    return "SP001";
}
public List<SanPham> searchByTen(String keyword) {
    String sql = "SELECT maSP, tenSP, gia, soLuongTon, hinh FROM SanPham WHERE tenSP LIKE ?";
    List<SanPham> list = new ArrayList<>();

    try (Connection con = DataConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, "%" + keyword + "%");

        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            list.add(new SanPham(
                    rs.getString("maSP"),
                    rs.getString("tenSP"),
                    rs.getDouble("gia"),
                    rs.getInt("soLuongTon"),
                    rs.getString("hinh")
            ));
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return list;
}




}
