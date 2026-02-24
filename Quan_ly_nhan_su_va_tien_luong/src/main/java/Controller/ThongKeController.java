/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Repository.ThongKeRepository;
import Service.ExcelExporter;
import Service.PdfExporter;
import View.ThongKeView;
import java.io.FileWriter;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Admin
 */
public class ThongKeController {

    private ThongKeView view;
    private ThongKeRepository repo;

    public ThongKeController(ThongKeView view) {
        this.view = view;
        this.repo = new ThongKeRepository();

        loadData();    // Load dữ liệu lên bảng ngay khi mở form
        initEvents();  // Kích hoạt lắng nghe nút bấm
    }

    private void loadData() {
        view.hienThiThongKe(repo.getThongKeLuong());
    }

//    private void initEvents() {
//        // Kết nối sự kiện nút bấm từ View
//        //   view.getBtnXuatExcel(e -> xuatExcel());
//
//        view.getBtnXuatExcel(e -> xuatExcel());
//
//    }
    private void initEvents() {
        view.getBtnXuatExcel(e -> xuatExcel());
        view.getBtnInPDF(e -> inPDF()); // Kích hoạt nút In PDF

        view.addBtnQuayLaiListener(e -> quayLaiTrangChu());
    }

    private void quayLaiTrangChu() {
        // 1. Khởi tạo lại form MainView
        View.MainView1 mainV = new View.MainView1();

        // 2. Kết nối MainView với MainController để các menu hoạt động lại
        new Controller.MainController(mainV);

        // 3. Hiển thị trang chủ
        mainV.setVisible(true);

        // 4. Đóng (giải phóng) form nhân viên hiện tại
        view.dispose();
    }

    private void xuatExcel() {
        try {
            List<Object[]> data = repo.getThongKeLuong(); // Lấy dữ liệu gốc từ Repo
            ExcelExporter exporter = new ExcelExporter();
            exporter.exportThongKeToExcel(data, "ThongKeLuong.xlsx");
            view.hienThiThongBao("Xuất Excel thành công!");
        } catch (Exception e) {
            view.hienThiThongBao("Lỗi: " + e.getMessage());
        }
    }

    private void inPDF() {
        try {
            List<Object[]> data = repo.getThongKeLuong();
            PdfExporter exporter = new PdfExporter();
            exporter.exportThongKeToPdf(data, "BaoCaoThongKe.pdf");
            view.hienThiThongBao("In báo cáo PDF thành công!");
        } catch (Exception e) {
            view.hienThiThongBao("Lỗi: " + e.getMessage());
        }
    }
}
