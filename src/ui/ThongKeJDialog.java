/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package ui;

import DAO.ThongKeDAO;
import Entity.ThongKeBan;
import java.util.Date;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import Entity.ThongKeDichVu;
import Entity.ThongKeKhachHang;
import java.awt.Color;
import java.math.BigDecimal;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.DefaultCategoryDataset;
/**
 *
 * @author ADMIN
 */
public class ThongKeJDialog extends javax.swing.JDialog {

    /**
     * Creates new form ThongKeJDialog
     */
    public ThongKeJDialog(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        Color Blue = Color.decode("#3ABEF9");

        getContentPane().setBackground(Blue);
        initComponents();
    }

//    public void ThongKeDichVu() {
//        Date TuNgay = jdcTuNgay.getDate();
//        Date DenNgay = jdcDenNgay.getDate();
//        List<ThongKeDichVu> tkdvlst = ThongKeDAO.ThongKeDichVu(TuNgay, DenNgay);
//        DefaultTableModel tblTKDV = (DefaultTableModel) this.tblTKDV.getModel();
//        tblTKDV.setRowCount(0);
//        for (ThongKeDichVu thongKeDichVu : tkdvlst) {
//            tblTKDV.addRow(new Object[]{
//                thongKeDichVu.getTenDichVu(),
//                thongKeDichVu.getSoLuongDV()
//            });
//        }
//    }

    private void loadBieuDoDichVu(Date tuNgay, Date denNgay) {
    // Lấy dữ liệu từ DAO
    List<ThongKeDichVu> listDV = ThongKeDAO.ThongKeDichVu(tuNgay, denNgay);

    // Tạo dataset
    DefaultCategoryDataset dataset = new DefaultCategoryDataset();
    for (ThongKeDichVu dv : listDV) {
        dataset.addValue(dv.getSoLuongDV(), "Số lần sử dụng", dv.getTenDichVu());
    }

    // Tạo biểu đồ cột
    JFreeChart barChart = ChartFactory.createBarChart(
            "Thống kê dịch vụ", // Tiêu đề
            "Dịch vụ",          // Nhãn trục X
            "Số lần sử dụng",   // Nhãn trục Y
            dataset
    );

    // Tạo ChartPanel và thêm vào JPanel
    ChartPanel chartPanel = new ChartPanel(barChart);
    chartPanel.setPreferredSize(pnlThongKeDichVu.getSize());

    pnlThongKeDichVu.removeAll();
    pnlThongKeDichVu.setLayout(new java.awt.BorderLayout());
    pnlThongKeDichVu.add(chartPanel, java.awt.BorderLayout.CENTER);
    pnlThongKeDichVu.validate();
    }
//    public void ThongKeKhachHang() {
//        Date TuNgay = jdcTuNgay.getDate();
//        Date DenNgay = jdcDenNgay.getDate();
//        List<ThongKeKhachHang> tkkhlst = ThongKeDAO.ThongKeKhachHang(TuNgay, DenNgay);
//        DefaultTableModel tblTKKH = (DefaultTableModel) this.tblTKKH.getModel();
//        tblTKKH.setRowCount(0);
//        for (ThongKeKhachHang thongKeKhachHang : tkkhlst) {
//            tblTKKH.addRow(new Object[]{
//                thongKeKhachHang.getTenKhachHang(),
//                thongKeKhachHang.getSoLanThueBan()
//            });
//        }
//    }
private void loadBieuDoKhachHang(Date tuNgay, Date denNgay) {
    List<ThongKeKhachHang> listKH = ThongKeDAO.ThongKeKhachHang(tuNgay, denNgay);

    DefaultCategoryDataset dataset = new DefaultCategoryDataset();
    for (ThongKeKhachHang kh : listKH) {
        dataset.addValue(kh.getSoLanThueBan(), "Số lần chơi", kh.getTenKhachHang());
    }

    JFreeChart barChart = ChartFactory.createBarChart(
            "Thống kê khách hàng",
            "Khách hàng",
            "Số lần chơi",
            dataset
    );

    ChartPanel chartPanel = new ChartPanel(barChart);
    chartPanel.setPreferredSize(pnlThongKeKhachHang.getSize());

    pnlThongKeKhachHang.removeAll();
    pnlThongKeKhachHang.setLayout(new java.awt.BorderLayout());
    pnlThongKeKhachHang.add(chartPanel, java.awt.BorderLayout.CENTER);
    pnlThongKeKhachHang.validate();
}

//    public void ThongKeBan() {
//        Date TuNgay = jdcTuNgay.getDate();
//        Date DenNgay = jdcDenNgay.getDate();
//        List<ThongKeBan> tkblst = ThongKeDAO.ThongKeBan(TuNgay, DenNgay);
//        DefaultTableModel tblTKB = (DefaultTableModel) this.tblTKB.getModel();
//        tblTKB.setRowCount(0);
//        for (ThongKeBan thongKeBan : tkblst) {
//            tblTKB.addRow(new Object[]{
//                thongKeBan.getIDBan(),
//                thongKeBan.getSoLanDatBan()
//
//            });
//        }
//    }

private void loadBieuDoBanNhieuNhat(Date tuNgay, Date denNgay) {
    List<ThongKeBan> listBan = ThongKeDAO.ThongKeBan(tuNgay, denNgay);

    DefaultCategoryDataset dataset = new DefaultCategoryDataset();
    for (ThongKeBan ban : listBan) {
        dataset.addValue(ban.getSoLanDatBan(), "Số lần đặt", ban.getIDBan()+"");
    }

    JFreeChart barChart = ChartFactory.createBarChart(
            "Thống kê bàn được đặt nhiều nhất",
            "Tên bàn",
            "Số lần đặt",
            dataset
    );

    ChartPanel chartPanel = new ChartPanel(barChart);
    chartPanel.setPreferredSize(pnlThongKeBanNhieuNhat.getSize());

    pnlThongKeBanNhieuNhat.removeAll();
    pnlThongKeBanNhieuNhat.setLayout(new java.awt.BorderLayout());
    pnlThongKeBanNhieuNhat.add(chartPanel, java.awt.BorderLayout.CENTER);
    pnlThongKeBanNhieuNhat.validate();
}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        pnlThongKeDichVu = new javax.swing.JPanel();
        pnlThongKeBanNhieuNhat = new javax.swing.JPanel();
        pnlThongKeKhachHang = new javax.swing.JPanel();
        jdcTuNgay = new com.toedter.calendar.JDateChooser();
        jdcDenNgay = new com.toedter.calendar.JDateChooser();
        jButton1 = new javax.swing.JButton();
        txtSoLuongHoaDon = new javax.swing.JTextField();
        txtTongDoanhThu = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setText("Thống Kê");

        pnlThongKeDichVu.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Thống Kê Dịch Vụ", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 14))); // NOI18N

        javax.swing.GroupLayout pnlThongKeDichVuLayout = new javax.swing.GroupLayout(pnlThongKeDichVu);
        pnlThongKeDichVu.setLayout(pnlThongKeDichVuLayout);
        pnlThongKeDichVuLayout.setHorizontalGroup(
            pnlThongKeDichVuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        pnlThongKeDichVuLayout.setVerticalGroup(
            pnlThongKeDichVuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 200, Short.MAX_VALUE)
        );

        pnlThongKeBanNhieuNhat.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Thống Kê Bàn", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 14))); // NOI18N

        javax.swing.GroupLayout pnlThongKeBanNhieuNhatLayout = new javax.swing.GroupLayout(pnlThongKeBanNhieuNhat);
        pnlThongKeBanNhieuNhat.setLayout(pnlThongKeBanNhieuNhatLayout);
        pnlThongKeBanNhieuNhatLayout.setHorizontalGroup(
            pnlThongKeBanNhieuNhatLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 381, Short.MAX_VALUE)
        );
        pnlThongKeBanNhieuNhatLayout.setVerticalGroup(
            pnlThongKeBanNhieuNhatLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 218, Short.MAX_VALUE)
        );

        pnlThongKeKhachHang.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Thống Kê Khách Hàng", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 14))); // NOI18N

        javax.swing.GroupLayout pnlThongKeKhachHangLayout = new javax.swing.GroupLayout(pnlThongKeKhachHang);
        pnlThongKeKhachHang.setLayout(pnlThongKeKhachHangLayout);
        pnlThongKeKhachHangLayout.setHorizontalGroup(
            pnlThongKeKhachHangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 381, Short.MAX_VALUE)
        );
        pnlThongKeKhachHangLayout.setVerticalGroup(
            pnlThongKeKhachHangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 224, Short.MAX_VALUE)
        );

        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton1.setText("Thống Kê");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jLabel2.setText("Số Lượng Hóa Đơn");

        jLabel3.setText("Tổng Doanh Thu");

        jLabel4.setText("Từ Ngày");

        jLabel5.setText("Đến Ngày");

        jLabel6.setIcon(new javax.swing.ImageIcon("C:\\Users\\ADMIN\\OneDrive\\Documents\\NetBeansProjects\\DuAn1_QuanLyBia\\src\\icon\\icons8-back-50.png")); // NOI18N
        jLabel6.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel6MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlThongKeDichVu, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(244, 244, 244)
                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jdcTuNgay, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(144, 144, 144)
                        .addComponent(jLabel5)
                        .addGap(18, 18, 18)
                        .addComponent(jdcDenNgay, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(90, 90, 90)
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(112, 112, 112)
                                .addComponent(jLabel2)
                                .addGap(120, 120, 120)
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(177, 177, 177)
                                .addComponent(txtSoLuongHoaDon, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txtTongDoanhThu, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(166, 166, 166)))
                .addContainerGap())
            .addGroup(layout.createSequentialGroup()
                .addGap(86, 86, 86)
                .addComponent(pnlThongKeKhachHang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 188, Short.MAX_VALUE)
                .addComponent(pnlThongKeBanNhieuNhat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(59, 59, 59))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel1)
                        .addComponent(jLabel6)
                        .addComponent(jLabel3)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtSoLuongHoaDon, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtTongDoanhThu, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addComponent(pnlThongKeDichVu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(pnlThongKeBanNhieuNhat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pnlThongKeKhachHang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 36, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jdcDenNgay, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jdcTuNgay, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addComponent(jLabel4)
                        .addComponent(jLabel5, javax.swing.GroupLayout.Alignment.TRAILING))
                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(82, 82, 82))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        Date TuNgay = jdcTuNgay.getDate();
        Date DenNgay = jdcDenNgay.getDate();
        if (TuNgay == null || DenNgay == null) {
            JOptionPane.showMessageDialog(null, "Vui lòng chọn đầy đủ ngày!");
            return;
        }
        if (TuNgay.after(DenNgay)) {
            JOptionPane.showMessageDialog(this, "Ngày bắt đầu không được lớn hơn ngày kết thúc!");
            return;
        }
        int SoLuongHD = ThongKeDAO.GetSoLuongHoaDon(TuNgay, DenNgay);
        txtSoLuongHoaDon.setText(String.valueOf(SoLuongHD));
        BigDecimal TongDoanhThu = ThongKeDAO.getDoanhThu(TuNgay, DenNgay);
        txtTongDoanhThu.setText(String.valueOf(TongDoanhThu) + " VND");
        loadBieuDoDichVu(TuNgay, DenNgay);
      //  ThongKeKhachHang();
        loadBieuDoKhachHang(TuNgay, DenNgay);
        //ThongKeBan();
        loadBieuDoBanNhieuNhat(TuNgay, DenNgay);
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jLabel6MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel6MouseClicked
        TrangChuJFrame trangchu = new TrangChuJFrame();
        this.dispose();
        trangchu.setVisible(true);
    }//GEN-LAST:event_jLabel6MouseClicked

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(ThongKeJDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ThongKeJDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ThongKeJDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ThongKeJDialog.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                ThongKeJDialog dialog = new ThongKeJDialog(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private com.toedter.calendar.JDateChooser jdcDenNgay;
    private com.toedter.calendar.JDateChooser jdcTuNgay;
    private javax.swing.JPanel pnlThongKeBanNhieuNhat;
    private javax.swing.JPanel pnlThongKeDichVu;
    private javax.swing.JPanel pnlThongKeKhachHang;
    private javax.swing.JTextField txtSoLuongHoaDon;
    private javax.swing.JTextField txtTongDoanhThu;
    // End of variables declaration//GEN-END:variables
}
