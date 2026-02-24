/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;

import Model.PhongBan;
import Repository.PhongBanRepository;
import java.util.List;

/**
 *
 * @author Admin
 */
public class PhongBanService {

    private PhongBanRepository repo;

    public PhongBanService() {
        this.repo = new PhongBanRepository();
    }

    public List<PhongBan> selectAll() {
        return repo.selectAll();
    }

    public PhongBan getByTenPhongBan(String tenPB) {
        return repo.getByTenPhongBan(tenPB);
    }

    public int themPB(PhongBan pb) {
        return repo.themPB(pb);
    }

    public int xoaPB(PhongBan pb) {
        return repo.xoaPB(pb);
    }

    public int capnhatPB(PhongBan pb) {
        return repo.capnhatPB(pb);
    }

}
