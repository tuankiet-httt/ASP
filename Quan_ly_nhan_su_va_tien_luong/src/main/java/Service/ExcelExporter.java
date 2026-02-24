/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;

import Model.LuongNhanVien;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelExporter {

    public void exportLuongToExcel(List<LuongNhanVien> dsLuong, String filePath) throws IOException {
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Bảng Lương");

        // Tạo Style cho Header
        CellStyle headerStyle = workbook.createCellStyle();
        org.apache.poi.ss.usermodel.Font headerFont = workbook.createFont();
        headerFont.setBold(true);
        headerFont.setColor(IndexedColors.WHITE.getIndex());
        headerStyle.setFont(headerFont);
        headerStyle.setFillForegroundColor(IndexedColors.BLUE.getIndex());
        headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        headerStyle.setAlignment(HorizontalAlignment.CENTER);

        // Header cột
        String[] columns = {"Mã Lương", "Mã NV", "Lương Cơ Bản", "Hệ Số", "Phụ Cấp", "Tháng/Năm"};
        // Chỉ định rõ org.apache.poi.ss.usermodel.Row để tránh lỗi "cannot be converted to Service.Row"
        org.apache.poi.ss.usermodel.Row headerRow = sheet.createRow(0);
        for (int i = 0; i < columns.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(columns[i]);
            cell.setCellStyle(headerStyle);
        }

        // Đổ dữ liệu
        int rowIdx = 1;
        for (LuongNhanVien l : dsLuong) {
            org.apache.poi.ss.usermodel.Row row = sheet.createRow(rowIdx++);
            row.createCell(0).setCellValue(l.getMaLuong());
            row.createCell(1).setCellValue(l.getMaNV());
            row.createCell(2).setCellValue(l.getLuongCoBan());
            row.createCell(3).setCellValue(l.getHeSoLuong());
            row.createCell(4).setCellValue(l.getPhuCap());
            row.createCell(5).setCellValue(l.getThang() + "/" + l.getNam());
        }

        for (int i = 0; i < columns.length; i++) {
            sheet.autoSizeColumn(i);
        }

        try (FileOutputStream fileOut = new FileOutputStream(filePath)) {
            workbook.write(fileOut);
        }
        workbook.close();
    }

    public void exportThongKeToExcel(List<Object[]> data, String filePath) throws IOException {
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Thống kê lương PB");

        // Header
        String[] columns = {"Tên Phòng Ban", "Số lượng nhân viên", "Tổng quỹ lương (VND)"};
        org.apache.poi.ss.usermodel.Row headerRow = sheet.createRow(0);
        for (int i = 0; i < columns.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(columns[i]);
        }

        // Data
        int rowIdx = 1;
        for (Object[] obj : data) {
            org.apache.poi.ss.usermodel.Row row = sheet.createRow(rowIdx++);
            row.createCell(0).setCellValue(obj[0].toString()); // Tên PB
            row.createCell(1).setCellValue(Integer.parseInt(obj[1].toString())); // SL NV
            row.createCell(2).setCellValue(Double.parseDouble(obj[2].toString())); // Tổng lương
        }

        for (int i = 0; i < columns.length; i++) {
            sheet.autoSizeColumn(i);
        }

        try (FileOutputStream fileOut = new FileOutputStream(filePath)) {
            workbook.write(fileOut);
        }
        workbook.close();
    }
}
