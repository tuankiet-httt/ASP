/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.baocao;

import view.DNView;

/**
 *
 * @author HP
 */
public class BAOCAO {

    public static void main(String[] args) {
        // Bật giao diện đẹp (Look and Feel)
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Khởi chạy giao diện đăng nhập
        java.awt.EventQueue.invokeLater(() -> {
            new DNView().setVisible(true);
        });
    }
}
