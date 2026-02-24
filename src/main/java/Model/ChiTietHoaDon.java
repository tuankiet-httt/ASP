package model;

public class ChiTietHoaDon {

    private String maHD;
    private String maSP;
    private String tenSP;
    private int soLuong;
    private double donGia;

    public ChiTietHoaDon(String maHD, String maSP, String tenSP, int soLuong, double donGia) {
        this.maHD = maHD;
        this.maSP = maSP;
        this.tenSP = tenSP;
        this.soLuong = soLuong;
        this.donGia = donGia;
    }

    public String getMaHD() { return maHD; }
    public String getMaSP() { return maSP; }
    public String getTenSP() { return tenSP; }
    public int getSoLuong() { return soLuong; }
    public double getDonGia() { return donGia; }

    public void setMaSP(String maSP) { this.maSP = maSP; }
}
