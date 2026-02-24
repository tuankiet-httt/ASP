/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author Admin
 */
public class LuongNhanVien {

    private int maLuong;
    private int maNV;
    private int luongCoBan;
    private double heSoLuong;
    private int phuCap;
    private int thang;
    private int nam;

    public LuongNhanVien() {
    }

    public LuongNhanVien(int maLuong, int maNV, int luongCoBan, double heSoLuong, int phuCap, int thang, int nam) {
        this.maLuong = maLuong;
        this.maNV = maNV;
        this.luongCoBan = luongCoBan;
        this.heSoLuong = heSoLuong;
        this.phuCap = phuCap;
        this.thang = thang;
        this.nam = nam;
    }

    public int getMaLuong() {
        return maLuong;
    }

    public int getMaNV() {
        return maNV;
    }

    public int getLuongCoBan() {
        return luongCoBan;
    }

    public double getHeSoLuong() {
        return heSoLuong;
    }

    public int getPhuCap() {
        return phuCap;
    }

    public int getThang() {
        return thang;
    }

    public int getNam() {
        return nam;
    }

    public void setMaLuong(int maLuong) {
        this.maLuong = maLuong;
    }

    public void setMaNV(int maNV) {
        this.maNV = maNV;
    }

    public void setLuongCoBan(int luongCoBan) {
        this.luongCoBan = luongCoBan;
    }

    public void setHeSoLuong(double heSoLuong) {
        this.heSoLuong = heSoLuong;
    }

    public void setPhuCap(int phuCap) {
        this.phuCap = phuCap;
    }

    public void setThang(int thang) {
        this.thang = thang;
    }

    public void setNam(int nam) {
        this.nam = nam;
    }

    @Override
    public String toString() {
        return "LuongNhanVien{" + "maLuong=" + maLuong + ", maNV=" + maNV + ", luongCoBan=" + luongCoBan + ", heSoLuong=" + heSoLuong + ", phuCap=" + phuCap + ", thang=" + thang + ", nam=" + nam + '}';
    }
}
