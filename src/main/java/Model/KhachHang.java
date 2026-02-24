package model;

public class KhachHang {

    private String maKH, tenKH, gioiTinh, sdt, diaChi;

    public KhachHang() {}

    public KhachHang(String maKH, String tenKH, String gioiTinh, String sdt, String diaChi) {
        this.maKH = maKH;
        this.tenKH = tenKH;
        this.gioiTinh = gioiTinh;
        this.sdt = sdt;
        this.diaChi = diaChi;
    }

    public String getMaKH() { return maKH; }
    public String getTenKH() { return tenKH; }
    public String getGioiTinh() { return gioiTinh; }
    public String getSdt() { return sdt; }
    public String getDiaChi() { return diaChi; }

    public void setMaKH(String maKH) { this.maKH = maKH; }
    public void setTenKH(String tenKH) { this.tenKH = tenKH; }
    public void setGioiTinh(String gioiTinh) { this.gioiTinh = gioiTinh; }
    public void setSdt(String sdt) { this.sdt = sdt; }
    public void setDiaChi(String diaChi) { this.diaChi = diaChi; }
}
