/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author Admin
 */
public class PhongBan {
    private int maPB;
    private String tenPB;

    public PhongBan() {
    }

    public PhongBan(int maPB, String tenPB) {
        this.maPB = maPB;
        this.tenPB = tenPB;
    }

    public int getMaPB() {
        return maPB;
    }

    public String getTenPB() {
        return tenPB;
    }

    public void setMaPB(int maPB) {
        this.maPB = maPB;
    }

    public void setTenPB(String tenPB) {
        this.tenPB = tenPB;
    }
    
    
}
