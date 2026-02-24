/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Repository;

import Data_Connection.DataConnection;
import Model.LuongNhanVien;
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
public class LuongNhanVienRepository {

    public List<LuongNhanVien> selectAll() {
        List<LuongNhanVien> list = new ArrayList<>();
        String sql = "SELECT * FROM Luong";
        try (Connection conn = DataConnection.getConnection(); Statement stm = conn.createStatement(); ResultSet rs = stm.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new LuongNhanVien(rs.getInt("MaLuong"), rs.getInt("MaNV"), rs.getInt("LuongCoBan"), rs.getDouble("HeSoLuong"),
                        rs.getInt("PhuCap"), rs.getInt("Thang"), rs.getInt("Nam")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

//    public LuongNhanVien getBy(String tenPB) {
//        PhongBan pb = new PhongBan();
//        try {
//            String sql = "Select * from PhongBan where TenPB like ?";
//            PreparedStatement ps = DataConnection.getConnection().prepareStatement(sql);
//            ps.setString(1, "%" + tenPB.trim() + "%");
//            
//            ResultSet rs = ps.executeQuery();
//            if (rs.next()) {
//                int maPB = rs.getInt("MaPB");
//                
//                pb = new PhongBan(maPB, rs.getString("TenPB"));
//            }
//            rs.close();
//        } catch (Exception ex) {
//            ex.printStackTrace();
//        }
//        return pb;
//    }
    public int themLuong(LuongNhanVien lnv) {
        String sql = "INSERT INTO Luong (MaNV, LuongCoBan, HeSoLuong, PhuCap, Thang, Nam) VALUES (?,?,?,?,?,?)";
        try (Connection conn = DataConnection.getConnection(); PreparedStatement pr = conn.prepareStatement(sql)) {
            pr.setInt(1, lnv.getMaNV());
            pr.setDouble(2, lnv.getLuongCoBan());
            pr.setDouble(3, lnv.getHeSoLuong());
            pr.setDouble(4, lnv.getPhuCap());
            pr.setInt(5, lnv.getThang());
            pr.setInt(6, lnv.getNam());
            return pr.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public int xoaLuong(LuongNhanVien lnv) {
        int kq = 0;
        try {
            String sql = "delete from Luong where MaLuong = ?";
            try (PreparedStatement pr = DataConnection.getConnection().prepareStatement(sql)) {
                pr.setInt(1, lnv.getMaLuong());
                kq = pr.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return kq;
    }

    public int capnhatLuong(LuongNhanVien lnv) {
        String sql = "UPDATE Luong SET MaNV = ?, LuongCoBan = ?, HeSoLuong = ?, PhuCap = ?, Thang = ?, Nam = ? WHERE MaLuong = ?";
        try (Connection conn = DataConnection.getConnection(); PreparedStatement pr = conn.prepareStatement(sql)) {
            pr.setInt(1, lnv.getMaNV());
            pr.setInt(2, lnv.getLuongCoBan());
            pr.setDouble(3, lnv.getHeSoLuong());
            pr.setInt(4, lnv.getPhuCap());
            pr.setInt(5, lnv.getThang());
            pr.setInt(6, lnv.getNam());
            pr.setInt(7, lnv.getMaLuong());
            return pr.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }
}
