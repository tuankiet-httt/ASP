/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Repository;

import Data_Connection.DataConnection;
import Model.NhanVien;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Admin
 */
public class NhanVienRepository {

    // Hàm phụ trợ để tái sử dụng code mapping dữ liệu
    private NhanVien mapResultSetToNhanVien(ResultSet rs) throws SQLException {
        int maNV = rs.getInt("MaNV");
        String hoTen = rs.getString("HoTen");
        String ngaySinh = rs.getString("NgaySinh");
        // Chuyển đổi linh hoạt từ DB sang boolean
        String gtDB = rs.getString("GioiTinh");
        boolean gioiTinh = (gtDB != null && gtDB.equalsIgnoreCase("Nam"));
        String hinhAnh = rs.getString("HinhAnh");
        int maPB = rs.getInt("MaPB");

        return new NhanVien(maNV, hoTen, ngaySinh, gioiTinh, hinhAnh, maPB);
    }

    // Sử dụng try-with-resources để tự động đóng connection, statement
    public List<NhanVien> selectAll() {
        List<NhanVien> listNhanVien = new ArrayList<>();
        String sql = "SELECT * FROM NhanVien";

        try (Connection conn = DataConnection.getConnection(); Statement stm = conn.createStatement(); ResultSet rs = stm.executeQuery(sql)) {

            while (rs.next()) {
                listNhanVien.add(mapResultSetToNhanVien(rs));
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return listNhanVien;
    }

//    public NhanVien getByTenNV(String hoTen) {
//        NhanVien nv = new NhanVien();
//        try {
//            String sql = "Select * from NhanVien where HoTen like ?";
//            PreparedStatement ps = DataConnection.getConnection().prepareStatement(sql);
//            ps.setString(1, "%" + hoTen.trim() + "%");
//
//            ResultSet rs = ps.executeQuery();
//            if (rs.next()) {
//                int maNV = rs.getInt("MaNV");
//
//                nv = new NhanVien(maNV, rs.getString("HoTen"), rs.getString("NgaySinh"), rs.getBoolean("GioiTinh"), rs.getString("HinhAnh"), rs.getInt("MaPB"));
//            }
//            rs.close();
//        } catch (Exception ex) {
//            ex.printStackTrace();
//        }
//        return nv;
//    }
    // Tìm danh sách nhân viên có tên chứa từ khóa (Tìm kiếm gần đúng)
    public List<NhanVien> getListByTenNV(String hoTen) {
        List<NhanVien> list = new ArrayList<>();
        String sql = "SELECT * FROM NhanVien WHERE HoTen LIKE ?";
        try (Connection conn = DataConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + hoTen.trim() + "%"); // Dùng dấu % để tìm kiếm gần đúng
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(mapResultSetToNhanVien(rs)); // Sử dụng hàm map có sẵn của bạn
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return list;
    }

    public List<NhanVien> selectAllByPhongBan(String maPB) {
        List<NhanVien> listNhanVien = new ArrayList<>();
        try {
            String sql = "select * from NhanVien where MaPB like ?";
            PreparedStatement ps = DataConnection.getConnection().prepareStatement(sql);
            ps.setString(1, "%" + maPB.trim() + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int maNV = rs.getInt("MaNV");
                String hoTen = rs.getString("HoTen");
                String ngaySinh = rs.getString("NgaySinh");

                boolean gioiTinh = rs.getBoolean("GioiTinh");
                String hinhAnh = rs.getString("HinhAnh");
                int mapb = rs.getInt("MaPB");
                NhanVien nv = new NhanVien(maNV, hoTen, ngaySinh, gioiTinh, hinhAnh, mapb);
                listNhanVien.add(nv);
            }
            rs.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return listNhanVien;
    }

    public int themNV(NhanVien nv) {
        String sql = "INSERT INTO NhanVien (HoTen, NgaySinh, GioiTinh, HinhAnh, MaPB) VALUES (?,?,?,?,?)";
        try (Connection conn = DataConnection.getConnection(); PreparedStatement pr = conn.prepareStatement(sql)) {

            pr.setString(1, nv.getHoTen());
            pr.setString(2, nv.getNgaySinh());
            // Sửa lỗi mapping: DB là Nvarchar -> Code phải là String
            pr.setString(3, nv.isGioiTinh() ? "Nam" : "Nữ");
            pr.setString(4, nv.getHinhAnh());
            pr.setInt(5, nv.getMaPB());

            return pr.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public int xoaNV(NhanVien nv) {
        int kq = 0;
        try {
            String sql = "delete from NhanVien where MaNV = ?";
            try (PreparedStatement pr = DataConnection.getConnection().prepareStatement(sql)) {
                pr.setInt(1, nv.getMaNV());

                kq = pr.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return kq;
    }

    public int capnhatNhanVien(NhanVien nv) {
        int kq = 0;
        String sql = "update NhanVien set HoTen = ?, NgaySinh = ?, GioiTinh = ?, HinhAnh = ?, MaPB = ? where MaNV = ?";
        try (Connection conn = DataConnection.getConnection(); PreparedStatement pr = conn.prepareStatement(sql)) {
            pr.setString(1, nv.getHoTen());
            pr.setString(2, nv.getNgaySinh());

            // Cần chuyển boolean sang String "Nam"/"Nữ" để khớp với DB
            pr.setString(3, nv.isGioiTinh() ? "Nam" : "Nữ");

            pr.setString(4, nv.getHinhAnh());
            pr.setInt(5, nv.getMaPB());
            pr.setInt(6, nv.getMaNV());
            kq = pr.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return kq;
    }

    public List<NhanVien> timKiemTheoTen(String hoTen) {
        List<NhanVien> list = new ArrayList<>();
        String sql = "SELECT * FROM NhanVien WHERE HoTen LIKE ?";
        try (Connection conn = DataConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + hoTen + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new NhanVien(rs.getInt("MaNV"), rs.getString("HoTen"),
                        rs.getString("NgaySinh"), rs.getBoolean("GioiTinh"),
                        rs.getString("HinhAnh"), rs.getInt("MaPB")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
