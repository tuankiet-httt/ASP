package view;

import javax.swing.*;
import java.awt.*;

public class QRView extends JFrame {

    public QRView() {
        setTitle("Thanh toán chuyển khoản");
        setSize(350, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel img = new JLabel(new ImageIcon("qr_vcb.png")); // ảnh QR bạn lưu
        add(img, BorderLayout.CENTER);

        JLabel note = new JLabel("Quét mã để thanh toán", JLabel.CENTER);
        note.setFont(new Font("Segoe UI", Font.BOLD, 16));
        add(note, BorderLayout.SOUTH);
    }
}
