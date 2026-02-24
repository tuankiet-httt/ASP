/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Repository;

import Data_Connection.DataConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Admin
 */
public class ThongKeRepository {
    public List<Object[]> getThongKeLuong() {
        List<Object[]> data = new ArrayList<>();
        String sql = "SELECT pb.TenPB, COUNT(nv.MaNV), " +
             "ISNULL(SUM(l.LuongCoBan * l.HeSoLuong + l.PhuCap), 0) " + // Trả về 0 nếu NULL
             "FROM PhongBan pb LEFT JOIN NhanVien nv ON pb.MaPB = nv.MaPB " +
             "LEFT JOIN Luong l ON nv.MaNV = l.MaNV " +
             "GROUP BY pb.TenPB";
        try (Connection conn = DataConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                data.add(new Object[]{
                    rs.getString(1), // Tên phòng ban
                    rs.getInt(2),    // Số lượng NV
                    rs.getDouble(3)  // Tổng lương
                });
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return data;
    }
}
