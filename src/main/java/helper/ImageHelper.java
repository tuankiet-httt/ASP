/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package helper;
import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

public class ImageHelper {

    private static final String IMAGE_FOLDER = "images";

    // ================== COPY ẢNH VÀO PROJECT ==================
    public static String saveImageToProject(String sourcePath) {
        try {
            File source = new File(sourcePath);

            // Tạo thư mục images nếu chưa có
            File dir = new File(IMAGE_FOLDER);
            if (!dir.exists()) dir.mkdirs();

            // Tạo tên mới để tránh đụng độ
            String fileName = System.currentTimeMillis() + "_" + source.getName();

            File dest = new File(dir, fileName);

            // Copy file
            Files.copy(
                    source.toPath(),
                    dest.toPath(),
                    StandardCopyOption.REPLACE_EXISTING
            );

            return IMAGE_FOLDER + "/" + fileName; // => đường dẫn lưu vào DB

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // ================== LOAD ẢNH LÊN LABEL ==================
    public static void loadImageToLabel(String imagePath, JLabel lbl) {
        try {
            ImageIcon img = new ImageIcon(new File(imagePath).getAbsolutePath());

            Image scaled = img.getImage().getScaledInstance(
                    lbl.getWidth(),
                    lbl.getHeight(),
                    Image.SCALE_SMOOTH
            );
            lbl.setIcon(new ImageIcon(scaled));

        } catch (Exception e) {
            lbl.setIcon(null);
        }
    }
}