package service;

import Data.DataConnection;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import javax.swing.table.DefaultTableModel;
import java.io.FileOutputStream;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DoanhThuService {

    // ==================== LẤY DOANH THU =====================
    public List<Object[]> getDoanhThu(String from, String to) {
    List<Object[]> list = new ArrayList<>();

    String sql = """
        SELECT maHD, ngayLap, maNV, maKH, tongTien
        FROM HoaDon
        WHERE ngayLap BETWEEN ? AND ?
        ORDER BY ngayLap ASC
    """;

    try (Connection con = DataConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, from);
        ps.setString(2, to);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            list.add(new Object[]{
                    rs.getString("maHD"),
                    rs.getString("ngayLap"),
                    rs.getString("maNV"),
                    rs.getString("maKH"),
                    rs.getDouble("tongTien")
            });
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
    return list;
}


    // ==================== XUẤT FILE EXCEL =====================
   public void exportExcel(DefaultTableModel model) {
    try {

        Workbook wb = new XSSFWorkbook();
        Sheet sheet = wb.createSheet("DoanhThu");

        // ======================== FONT & STYLE ===========================
        Font headerFont = wb.createFont();
        headerFont.setBold(true);
        headerFont.setFontHeightInPoints((short) 12);

        CellStyle headerStyle = wb.createCellStyle();
        headerStyle.setFont(headerFont);
        headerStyle.setAlignment(HorizontalAlignment.CENTER);
        headerStyle.setVerticalAlignment(VerticalAlignment.CENTER);
        headerStyle.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
        headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        headerStyle.setBorderTop(BorderStyle.THIN);
        headerStyle.setBorderBottom(BorderStyle.THIN);
        headerStyle.setBorderLeft(BorderStyle.THIN);
        headerStyle.setBorderRight(BorderStyle.THIN);

        CellStyle cellStyle = wb.createCellStyle();
        cellStyle.setBorderTop(BorderStyle.THIN);
        cellStyle.setBorderBottom(BorderStyle.THIN);
        cellStyle.setBorderLeft(BorderStyle.THIN);
        cellStyle.setBorderRight(BorderStyle.THIN);

        CellStyle moneyStyle = wb.createCellStyle();
        moneyStyle.cloneStyleFrom(cellStyle);
        moneyStyle.setAlignment(HorizontalAlignment.RIGHT);
        DataFormat df = wb.createDataFormat();
        moneyStyle.setDataFormat(df.getFormat("#,##0"));

        // Style tổng
        CellStyle totalStyle = wb.createCellStyle();
        totalStyle.cloneStyleFrom(moneyStyle);
        totalStyle.setFillForegroundColor(IndexedColors.LIGHT_YELLOW.getIndex());
        totalStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

        Font totalFont = wb.createFont();
        totalFont.setBold(true);
        totalStyle.setFont(totalFont);

        // ======================== HEADER ============================
        Row header = sheet.createRow(0);
        for (int i = 0; i < model.getColumnCount(); i++) {
            Cell cell = header.createCell(i);
            cell.setCellValue(model.getColumnName(i));
            cell.setCellStyle(headerStyle);
        }

        // ======================== DATA ===============================
        double tongTien = 0;

        for (int r = 0; r < model.getRowCount(); r++) {
            Row row = sheet.createRow(r + 1);

            for (int c = 0; c < model.getColumnCount(); c++) {
                Cell cell = row.createCell(c);
                Object value = model.getValueAt(r, c);

                if (c == 4) { // Tổng tiền
                    try {
                        double money = Double.parseDouble(value.toString());
                        tongTien += money;
                        cell.setCellValue(money);
                        cell.setCellStyle(moneyStyle);
                    } catch (Exception ex) {
                        cell.setCellValue(value.toString());
                        cell.setCellStyle(cellStyle);
                    }
                } else {
                    cell.setCellValue(value.toString());
                    cell.setCellStyle(cellStyle);
                }
            }
        }

        // ======================== TOTAL ROW ===========================
        int totalRowIndex = model.getRowCount() + 2;
        Row totalRow = sheet.createRow(totalRowIndex);

        Cell labelCell = totalRow.createCell(0);
        labelCell.setCellValue("TỔNG DOANH THU:");
        labelCell.setCellStyle(totalStyle);

        // Hợp nhất từ cột 0 → 3
        sheet.addMergedRegion(new org.apache.poi.ss.util.CellRangeAddress(
                totalRowIndex, totalRowIndex, 0, 3
        ));

        Cell totalCell = totalRow.createCell(4);
        totalCell.setCellValue(tongTien);
        totalCell.setCellStyle(totalStyle);

        // ======================== AUTO WIDTH ============================
        for (int i = 0; i < model.getColumnCount(); i++) {
            sheet.autoSizeColumn(i);
        }

        // ======================== SAVE FILE ============================
        String filePath = "DoanhThu.xlsx";
        FileOutputStream fos = new FileOutputStream(filePath);
        wb.write(fos);
        fos.close();
        wb.close();

        java.awt.Desktop.getDesktop().open(new java.io.File(filePath));

    } catch (Exception e) {
        e.printStackTrace();
    }
}

    public double getTongDoanhThu(String from, String to) {
    double tong = 0;

    String sql = """
        SELECT SUM(tongTien)
        FROM HoaDon
        WHERE ngayLap BETWEEN ? AND ?
    """;

    try (Connection con = DataConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, from);
        ps.setString(2, to);

        ResultSet rs = ps.executeQuery();
        if (rs.next()) tong = rs.getDouble(1);

    } catch (Exception e) {
        e.printStackTrace();
    }

    return tong;
}


}
