package repository;

import Data.DataConnection;
import model.SanPham;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SanPhamRepository {

    // ==================== LẤY TÊN SẢN PHẨM ====================
    public List<String> getAllTenSP() {
        List<String> list = new ArrayList<>();
        String sql = "SELECT tenSP FROM SanPham";

        try (Connection con = DataConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(rs.getString("tenSP"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // ==================== LẤY MÃ SẨN PHẨM ====================
    public List<String> getAllMaSP() {
        List<String> list = new ArrayList<>();
        String sql = "SELECT maSP FROM SanPham";

        try (Connection con = DataConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(rs.getString("maSP"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }


    // ==================== LẤY ĐƠN GIÁ THEO MÃ ====================
    public double getDonGiaByMa(String maSP) {
        String sql = "SELECT gia FROM SanPham WHERE maSP = ?";

        try (Connection con = DataConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, maSP);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getDouble("gia");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    // ==================== LẤY TOÀN BỘ SP ====================
    public List<SanPham> getAll() {

        List<SanPham> list = new ArrayList<>();
        String sql = "SELECT * FROM SanPham";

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

    // ==================== THÊM SP ====================
    public boolean add(SanPham sp) {
        String sql = "INSERT INTO SanPham VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DataConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, sp.getMaSP());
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

    // ==================== CẬP NHẬT SP ====================
    public boolean update(SanPham sp) {
    String sql = "UPDATE SanPham SET TenSP=?, Gia=?, SoLuongTon=?, Hinh=? WHERE MaSP=?";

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
        return false;
    }
}

    // ==================== XÓA SP ====================
    public boolean delete(String maSP) {
        String sql = "DELETE FROM SanPham WHERE maSP=?";

        try (Connection con = DataConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, maSP);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public String getLastMaSP() {
    String sql = "SELECT TOP 1 MaSP FROM SanPham ORDER BY MaSP DESC";

    try (Connection con = DataConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            return rs.getString(1);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return null;
}

}
