/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Repository;

import Data_Connection.DataConnection;
import Model.PhongBan;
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
public class PhongBanRepository {

    public List<PhongBan> selectAll() {
        List<PhongBan> list = new ArrayList<>();
        String sql = "SELECT * FROM PhongBan";
        try (Connection conn = DataConnection.getConnection(); Statement stm = conn.createStatement(); ResultSet rs = stm.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new PhongBan(rs.getInt("MaPB"), rs.getString("TenPB")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    
    
    public PhongBan getByTenPhongBan(String tenPB) {
       PhongBan pb = new PhongBan();
        try {
            String sql = "Select * from PhongBan where TenPB like ?";
            PreparedStatement ps = DataConnection.getConnection().prepareStatement(sql);
            ps.setString(1, "%" + tenPB.trim() + "%");

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                int maPB = rs.getInt("MaPB");

                pb = new PhongBan(maPB, rs.getString("TenPB"));
            }
            rs.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return pb;
    }

    public int themPB(PhongBan pb) {
        String sql = "INSERT INTO PhongBan (TenPB) VALUES (?)";
        try (Connection conn = DataConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, pb.getTenPB());
            return ps.executeUpdate();
        } catch (SQLException e) {
            return 0;
        }
    }

    public int xoaPB(PhongBan pb) {
        int kq = 0;
        try {
            String sql = "delete from PhongBan where MaPB = ? and TenPB = ?";
            try (PreparedStatement pr = DataConnection.getConnection().prepareStatement(sql)) {
                pr.setInt(1, pb.getMaPB());
                pr.setString(2, pb.getTenPB());

                kq = pr.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return kq;
    }

    public int capnhatPB(PhongBan pb) {
        int kq = 0;
        try {
            String sql = "update PhongBan set TenPB = ? where MaPB = ?";
            try (PreparedStatement pr = DataConnection.getConnection().prepareStatement(sql)) {
                pr.setString(1, pb.getTenPB());
                pr.setInt(2, pb.getMaPB());
                kq = pr.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return kq;

    }

}
