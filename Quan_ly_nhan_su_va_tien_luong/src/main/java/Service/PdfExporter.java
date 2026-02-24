/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;

import Model.LuongNhanVien;
import Model.NhanVien;
import java.io.FileOutputStream;
import java.util.List;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;

public class PdfExporter {

    public void exportLuongToPdf(List<LuongNhanVien> dsLuong, String filePath) throws Exception {
        // Chỉ định rõ com.itextpdf.text.Document để không bị nhầm với Swing
        com.itextpdf.text.Document document = new com.itextpdf.text.Document();
        PdfWriter.getInstance(document, new FileOutputStream(filePath));
        document.open();

        // Font Tiếng Việt
        BaseFont bf = BaseFont.createFont("c:\\windows\\fonts\\arial.ttf", BaseFont.IDENTITY_H, BaseFont.EMBEDDED);
        com.itextpdf.text.Font titleFont = new com.itextpdf.text.Font(bf, 18, com.itextpdf.text.Font.BOLD);
        com.itextpdf.text.Font headerFont = new com.itextpdf.text.Font(bf, 12, com.itextpdf.text.Font.BOLD);
        com.itextpdf.text.Font dataFont = new com.itextpdf.text.Font(bf, 11, com.itextpdf.text.Font.NORMAL);

        Paragraph title = new Paragraph("BÁO CÁO BẢNG LƯƠNG NHÂN VIÊN", titleFont);
        title.setAlignment(Element.ALIGN_CENTER);
        title.setSpacingAfter(20);
        document.add(title);

        PdfPTable table = new PdfPTable(6);
        table.setWidthPercentage(100);

        String[] headers = {"Mã Lương", "Mã NV", "Lương CB", "Hệ Số", "Phụ Cấp", "Tháng/Năm"};
        for (String h : headers) {
            PdfPCell cell = new PdfPCell(new Phrase(h, headerFont));
            cell.setHorizontalAlignment(Element.ALIGN_CENTER);
            cell.setBackgroundColor(BaseColor.LIGHT_GRAY);
            table.addCell(cell);
        }

        for (LuongNhanVien l : dsLuong) {
            table.addCell(new Phrase(String.valueOf(l.getMaLuong()), dataFont));
            table.addCell(new Phrase(String.valueOf(l.getMaNV()), dataFont));
            table.addCell(new Phrase(String.valueOf(l.getLuongCoBan()), dataFont));
            table.addCell(new Phrase(String.valueOf(l.getHeSoLuong()), dataFont));
            table.addCell(new Phrase(String.valueOf(l.getPhuCap()), dataFont));
            table.addCell(new Phrase(l.getThang() + "/" + l.getNam(), dataFont));
        }

        document.add(table);
        document.close();
    }

    public void exportThongKeToPdf(List<Object[]> data, String filePath) throws Exception {
        com.itextpdf.text.Document document = new com.itextpdf.text.Document();
        PdfWriter.getInstance(document, new FileOutputStream(filePath));
        document.open();

        BaseFont bf = BaseFont.createFont("c:\\windows\\fonts\\arial.ttf", BaseFont.IDENTITY_H, BaseFont.EMBEDDED);
        com.itextpdf.text.Font titleFont = new com.itextpdf.text.Font(bf, 18, com.itextpdf.text.Font.BOLD);
        com.itextpdf.text.Font dataFont = new com.itextpdf.text.Font(bf, 11, com.itextpdf.text.Font.NORMAL);

        Paragraph title = new Paragraph("THỐNG KÊ QUỸ LƯƠNG THEO PHÒNG BAN", titleFont);
        title.setAlignment(Element.ALIGN_CENTER);
        document.add(title);
        document.add(new Paragraph(" ")); // Dòng trống

        PdfPTable table = new PdfPTable(3); // 3 cột
        table.setWidthPercentage(100);
        table.addCell(new Phrase("Phòng Ban", dataFont));
        table.addCell(new Phrase("Số NV", dataFont));
        table.addCell(new Phrase("Tổng Lương", dataFont));

        for (Object[] obj : data) {
            table.addCell(new Phrase(obj[0].toString(), dataFont));
            table.addCell(new Phrase(obj[1].toString(), dataFont));
            table.addCell(new Phrase(obj[2].toString(), dataFont));
        }

        document.add(table);
        document.close();
    }

    // Thêm vào class PdfExporter.java
    public void exportChiTietNhanVienToPdf(NhanVien nv, String filePath) throws Exception {
        com.itextpdf.text.Document document = new com.itextpdf.text.Document();
        com.itextpdf.text.pdf.PdfWriter.getInstance(document, new java.io.FileOutputStream(filePath));
        document.open();

        // 1. Font Tiếng Việt
        com.itextpdf.text.pdf.BaseFont bf = com.itextpdf.text.pdf.BaseFont.createFont("c:\\windows\\fonts\\arial.ttf",
                com.itextpdf.text.pdf.BaseFont.IDENTITY_H, com.itextpdf.text.pdf.BaseFont.EMBEDDED);
        com.itextpdf.text.Font titleFont = new com.itextpdf.text.Font(bf, 18, com.itextpdf.text.Font.BOLD);
        com.itextpdf.text.Font labelFont = new com.itextpdf.text.Font(bf, 12, com.itextpdf.text.Font.BOLD);
        com.itextpdf.text.Font dataFont = new com.itextpdf.text.Font(bf, 12, com.itextpdf.text.Font.NORMAL);

        // 2. Tiêu đề
        com.itextpdf.text.Paragraph title = new com.itextpdf.text.Paragraph("SƠ YẾU LÝ LỊCH NHÂN VIÊN", titleFont);
        title.setAlignment(com.itextpdf.text.Element.ALIGN_CENTER);
        title.setSpacingAfter(25);
        document.add(title);

        // 3. Chèn hình ảnh nhân viên
        String imagePath = "images/" + nv.getHinhAnh();
        java.io.File imgFile = new java.io.File(imagePath);
        if (imgFile.exists()) {
            com.itextpdf.text.Image img = com.itextpdf.text.Image.getInstance(imagePath);
            img.scaleToFit(120, 150); // Chỉnh kích thước ảnh
            img.setAlignment(com.itextpdf.text.Element.ALIGN_CENTER);
            document.add(img);
        } else {
            document.add(new com.itextpdf.text.Paragraph("(Không có ảnh)", dataFont));
        }
        document.add(new com.itextpdf.text.Paragraph(" ")); // Dòng trống

        // 4. Tạo bảng thông tin chi tiết (2 cột)
        com.itextpdf.text.pdf.PdfPTable table = new com.itextpdf.text.pdf.PdfPTable(2);
        table.setWidthPercentage(80);
        table.setSpacingBefore(10f);
        float[] columnWidths = {1f, 2f};
        table.setWidths(columnWidths);

        // Hàm phụ để thêm dòng vào bảng
        addCellToTable(table, "Mã nhân viên:", String.valueOf(nv.getMaNV()), labelFont, dataFont);
        addCellToTable(table, "Họ và tên:", nv.getHoTen(), labelFont, dataFont);
        addCellToTable(table, "Ngày sinh:", nv.getNgaySinh(), labelFont, dataFont);
        addCellToTable(table, "Giới tính:", nv.isGioiTinh() ? "Nam" : "Nữ", labelFont, dataFont);
        addCellToTable(table, "Mã phòng ban:", String.valueOf(nv.getMaPB()), labelFont, dataFont);

        document.add(table);
        document.close();
    }

    // Hàm bổ trợ để tạo ô cho bảng
    private void addCellToTable(com.itextpdf.text.pdf.PdfPTable table, String label, String value,
            com.itextpdf.text.Font lFont, com.itextpdf.text.Font dFont) {
        com.itextpdf.text.pdf.PdfPCell cell1 = new com.itextpdf.text.pdf.PdfPCell(new com.itextpdf.text.Phrase(label, lFont));
        cell1.setBorder(com.itextpdf.text.Rectangle.NO_BORDER);
        cell1.setPadding(5);
        table.addCell(cell1);

        com.itextpdf.text.pdf.PdfPCell cell2 = new com.itextpdf.text.pdf.PdfPCell(new com.itextpdf.text.Phrase(value, dFont));
        cell2.setBorder(com.itextpdf.text.Rectangle.NO_BORDER);
        cell2.setPadding(5);
        table.addCell(cell2);
    }
}
