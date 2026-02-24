package repository;

import Data.DataConnection;
import model.ChiTietHoaDon;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ChiTietHoaDonRepository {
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
            System.out.println("Lỗi load tên SP: " + e);
        }

        return list;
    }
    public List<ChiTietHoaDon> getByHoaDon(String maHD) {
        List<ChiTietHoaDon> list = new ArrayList<>();
        String sql = "SELECT * FROM ChiTietHoaDon WHERE maHD = ?";

        try (Connection con = DataConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, maHD);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new ChiTietHoaDon(
                        rs.getString("maHD"),
                        rs.getString("maSP"),
                        rs.getString("tenSP"),
                        rs.getInt("soLuong"),
                        rs.getDouble("donGia")
                ));
            }

        } catch (Exception e) {
            System.out.println("Lỗi load CT: " + e);
        }

        return list;
    }

    public boolean insert(ChiTietHoaDon ct) {
        String sql = "INSERT INTO ChiTietHoaDon VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DataConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, ct.getMaHD());
            ps.setString(2, ct.getMaSP());
            ps.setString(3, ct.getTenSP());
            ps.setInt(4, ct.getSoLuong());
            ps.setDouble(5, ct.getDonGia());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Lỗi insert CT: " + e);
            return false;
        }
    }

    // ⭐⭐ UPDATE MÃ SP + TÊN SP + SL + GIÁ
    public boolean update(ChiTietHoaDon ct, String maSPCu) {
        String sql =
                "UPDATE ChiTietHoaDon SET maSP=?, tenSP=?, soLuong=?, donGia=? " +
                "WHERE maHD=? AND maSP=?";

        try (Connection con = DataConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, ct.getMaSP());
            ps.setString(2, ct.getTenSP());
            ps.setInt(3, ct.getSoLuong());
            ps.setDouble(4, ct.getDonGia());
            ps.setString(5, ct.getMaHD());
            ps.setString(6, maSPCu);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Update CT lỗi: " + e);
            return false;
        }
    }
    // LẤY TỔNG TIỀN HOÁ ĐƠN
public double getTongTienByMaHD(String maHD) {
    double tong = 0;

    String sql = "SELECT SUM(soLuong * donGia) FROM ChiTietHoaDon WHERE maHD = ?";

    try (Connection con = DataConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, maHD);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            tong = rs.getDouble(1);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return tong;
}

// CẬP NHẬT TỔNG TIỀN VÀO BẢNG HOÁ ĐƠN
public boolean updateTongTien(String maHD, double tongTien) {

    String sql = "UPDATE HoaDon SET tongTien = ? WHERE maHD = ?";

    try (Connection con = DataConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setDouble(1, tongTien);
        ps.setString(2, maHD);

        return ps.executeUpdate() > 0;

    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
}



}
