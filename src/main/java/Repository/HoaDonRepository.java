package repository;

import Data.DataConnection;
import model.HoaDon;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class HoaDonRepository {

    public List<HoaDon> getAll() {
        List<HoaDon> list = new ArrayList<>();
        String sql = "SELECT * FROM HoaDon ORDER BY MaHD";

        try (Connection con = DataConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new HoaDon(
                        rs.getString("MaHD"),
                        rs.getDate("NgayLap"),
                        rs.getString("MaNV"),
                        rs.getString("MaKH"),
                        rs.getDouble("TongTien")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public boolean insert(HoaDon hd) {
        String sql = "INSERT INTO HoaDon (MaHD, NgayLap, MaNV, MaKH, TongTien) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DataConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, hd.getMaHD());
            ps.setDate(2, hd.getNgayLap());
            ps.setString(3, hd.getMaNV());
            ps.setString(4, hd.getMaKH());
            ps.setDouble(5, hd.getTongTien());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean delete(String maHD) {
        String sql = "DELETE FROM HoaDon WHERE MaHD = ?";

        try (Connection con = DataConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, maHD);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ===================== TỰ SINH MÃ HD ======================
    public String generateMaHD() {
    String sql = "SELECT TOP 1 MaHD FROM HoaDon ORDER BY CAST(SUBSTRING(MaHD, 3, LEN(MaHD)) AS INT) DESC";

    try (Connection con = DataConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        if (rs.next()) {
            String lastMa = rs.getString(1);  // Ví dụ: "HD005"
            int number = Integer.parseInt(lastMa.substring(2));  
            number++;  

            return String.format("HD%03d", number); // HD006, HD007,...
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return "HD001"; // Nếu bảng chưa có hóa đơn
}


    // ===================== UPDATE TỔNG TIỀN ======================
    public void updateTongTien(String maHD, double tong) {
        String sql = "UPDATE HoaDon SET TongTien = ? WHERE MaHD = ?";

        try (Connection con = DataConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, tong);
            ps.setString(2, maHD);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
