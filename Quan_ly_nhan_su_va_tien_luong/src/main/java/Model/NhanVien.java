/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author Admin
 */
public class NhanVien {
    private int MaNV;
    private String hoTen;
    private String ngaySinh;
    private boolean gioiTinh;
    private String hinhAnh;
    private int maPB;

    public NhanVien() {
    }

    public NhanVien(int MaNV, String hoTen, String ngaySinh, boolean gioiTinh, String hinhAnh, int maPB) {
        this.MaNV = MaNV;
        this.hoTen = hoTen;
        this.ngaySinh = ngaySinh;
        this.gioiTinh = gioiTinh;
        this.hinhAnh = hinhAnh;
        this.maPB = maPB;
    }

    public int getMaNV() {
        return MaNV;
    }

    public String getHoTen() {
        return hoTen;
    }

    public String getNgaySinh() {
        return ngaySinh;
    }

    public boolean isGioiTinh() {
        return gioiTinh;
    }

    public String getHinhAnh() {
        return hinhAnh;
    }

    public int getMaPB() {
        return maPB;
    }

    public void setMaNV(int MaNV) {
        this.MaNV = MaNV;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public void setNgaySinh(String ngaySinh) {
        this.ngaySinh = ngaySinh;
    }

    public void setGioiTinh(boolean gioiTinh) {
        this.gioiTinh = gioiTinh;
    }

    public void setHinhAnh(String hinhAnh) {
        this.hinhAnh = hinhAnh;
    }

    public void setMaPB(int maPB) {
        this.maPB = maPB;
    }

    @Override
    public String toString() {
        return "NhanVien{" + "MaNV=" + MaNV + ", hoTen=" + hoTen + ", ngaySinh=" + ngaySinh + ", gioiTinh=" + gioiTinh + ", hinhAnh=" + hinhAnh + ", maPB=" + maPB + '}';
    }
 
}
