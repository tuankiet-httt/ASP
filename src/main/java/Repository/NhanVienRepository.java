package repository;

import Data.DataConnection;
import model.NhanVien;
import java.sql.*;
import java.util.ArrayList;

public class NhanVienRepository {
    public ArrayList<String> getAllMaNV() {
    ArrayList<String> list = new ArrayList<>();
    String sql = "SELECT maNV FROM NhanVien";

    try (Connection conn = DataConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            list.add(rs.getString("maNV"));
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return list;
}

    public ArrayList<NhanVien> getAll() {
        ArrayList<NhanVien> list = new ArrayList<>();
        String sql = "SELECT * FROM NhanVien";

        try (Connection conn = DataConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new NhanVien(
                        rs.getString("maNV"),
                        rs.getString("tenNV"),
                        rs.getString("chucVu"),
                        rs.getString("sdt")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public boolean add(NhanVien nv) {
        String sql = "INSERT INTO NhanVien VALUES (?, ?, ?, ?)";

        try (Connection conn = DataConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nv.getMaNV());
            ps.setString(2, nv.getTenNV());
            ps.setString(3, nv.getChucVu());
            ps.setString(4, nv.getSdt());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean update(NhanVien nv) {
        String sql = "UPDATE NhanVien SET tenNV=?, chucVu=?, sdt=? WHERE maNV=?";

        try (Connection conn = DataConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nv.getTenNV());
            ps.setString(2, nv.getChucVu());
            ps.setString(3, nv.getSdt());
            ps.setString(4, nv.getMaNV());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean delete(String maNV) {
        String sql = "DELETE FROM NhanVien WHERE maNV=?";

        try (Connection conn = DataConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, maNV);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
    
    // ===========================
//   SINH MÃ NHÂN VIÊN TỰ ĐỘNG
// ===========================
public String generateMaNV() {
    String sql = 
        "SELECT TOP 1 maNV FROM NhanVien " +
        "WHERE ISNUMERIC(SUBSTRING(maNV, 3, LEN(maNV))) = 1 " +
        "ORDER BY CAST(SUBSTRING(maNV, 3, LEN(maNV)) AS INT) DESC";

    try (Connection con = DataConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        if (rs.next()) {
            String last = rs.getString(1);  // VD: NV009
            int number = Integer.parseInt(last.substring(2));
            return String.format("NV%03d", number + 1);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return "NV001";
}



}
