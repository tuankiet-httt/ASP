package repository;

import Data.DataConnection;
import model.TaiKhoan;
import java.sql.*;

public class TaiKhoanRepository {

    public TaiKhoan checkLogin(String user, String pass) {
        String sql = "SELECT * FROM TaiKhoan WHERE tenDangNhap=? AND matKhau=?";

        try (Connection conn = DataConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, user);
            ps.setString(2, pass);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                TaiKhoan tk = new TaiKhoan();
                tk.setTenDangNhap(rs.getString("tenDangNhap"));
                tk.setMatKhau(rs.getString("matKhau"));
                tk.setVaiTro(rs.getString("vaiTro"));
                return tk;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}
