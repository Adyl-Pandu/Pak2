/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package User;

import Session.UserSession;
import Config.Koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Arrays;
import java.util.Comparator;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class BarangDipinjam extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(BarangDipinjam.class.getName());

    private Connection conn;
    
    public BarangDipinjam() {
        initComponents();
        conn = Koneksi.getConnection(); 
        tampilPengembalian();
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblPengembalian = new javax.swing.JTable();
        jButton1 = new javax.swing.JButton();
        txtIdPeminjaman = new javax.swing.JTextField();
        txtQty = new javax.swing.JTextField();
        txtKeperluan = new javax.swing.JTextField();
        txtTanggalKembali = new javax.swing.JTextField();
        txtTanggal = new javax.swing.JTextField();
        cmbStatus = new javax.swing.JComboBox<>();
        btnKembalikan = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        txtBarang = new javax.swing.JTextField();
        txtIdDetail = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        jLabel1.setText("Kembalikan Barang");
        jLabel1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        jScrollPane1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        tblPengembalian.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "ID Peminjaman", "Barang", "Quantity", "Keperluan", "Dari Tanggal", "Sampai Tangal", "Status"
            }
        ));
        tblPengembalian.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblPengembalianMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblPengembalian);
        if (tblPengembalian.getColumnModel().getColumnCount() > 0) {
            tblPengembalian.getColumnModel().getColumn(1).setResizable(false);
        }

        jButton1.setBackground(new java.awt.Color(255, 255, 51));
        jButton1.setFont(new java.awt.Font("Serif", 0, 18)); // NOI18N
        jButton1.setText("Kembali");
        jButton1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        txtIdPeminjaman.setEditable(false);
        txtIdPeminjaman.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        txtQty.setEditable(false);
        txtQty.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        txtKeperluan.setEditable(false);
        txtKeperluan.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        txtTanggalKembali.setEditable(false);
        txtTanggalKembali.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        txtTanggal.setEditable(false);
        txtTanggal.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        cmbStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "pending", "disetujui", "ditolak", "dikembalikan" }));
        cmbStatus.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        btnKembalikan.setBackground(new java.awt.Color(255, 255, 51));
        btnKembalikan.setFont(new java.awt.Font("Serif", 0, 18)); // NOI18N
        btnKembalikan.setText("Kembalikan");
        btnKembalikan.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btnKembalikan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKembalikanActionPerformed(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Serif", 0, 18)); // NOI18N
        jLabel2.setText("Kembalikan Baarng");
        jLabel2.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        txtBarang.setEditable(false);
        txtBarang.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        txtIdDetail.setEditable(false);
        txtIdDetail.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButton1))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 674, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(txtIdPeminjaman)
                        .addComponent(txtQty, javax.swing.GroupLayout.DEFAULT_SIZE, 135, Short.MAX_VALUE)
                        .addComponent(txtKeperluan, javax.swing.GroupLayout.DEFAULT_SIZE, 135, Short.MAX_VALUE)
                        .addComponent(txtTanggalKembali, javax.swing.GroupLayout.DEFAULT_SIZE, 135, Short.MAX_VALUE)
                        .addComponent(txtTanggal, javax.swing.GroupLayout.DEFAULT_SIZE, 135, Short.MAX_VALUE)
                        .addComponent(cmbStatus, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnKembalikan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(txtBarang)
                        .addComponent(txtIdDetail, javax.swing.GroupLayout.DEFAULT_SIZE, 135, Short.MAX_VALUE))
                    .addComponent(jLabel2))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addComponent(jLabel1))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(42, 42, 42)
                        .addComponent(jLabel2))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jButton1)))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(32, 32, 32)
                        .addComponent(txtIdPeminjaman, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(txtBarang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(17, 17, 17)
                        .addComponent(txtQty, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(txtKeperluan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(txtTanggal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(txtTanggalKembali, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(txtIdDetail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(cmbStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnKembalikan)))
                .addContainerGap(18, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(16, 16, 16))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void tblPengembalianMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblPengembalianMouseClicked
        int selectedRow = tblPengembalian.getSelectedRow();
        if (selectedRow == -1) return;

        int idDetail = Integer.parseInt(
            tblPengembalian.getValueAt(selectedRow, 0).toString()
        );

        int idPeminjaman = Integer.parseInt(
            tblPengembalian.getValueAt(selectedRow, 1).toString()
        );

        String barang = tblPengembalian.getValueAt(selectedRow, 2).toString();
        String keperluan = tblPengembalian.getValueAt(selectedRow, 3).toString();
        String qty = tblPengembalian.getValueAt(selectedRow, 4).toString();
        String tanggalPinjam = tblPengembalian.getValueAt(selectedRow, 5).toString();
        String tanggalKembali = tblPengembalian.getValueAt(selectedRow, 6).toString();

        // SIMPAN ID DETAIL
        txtIdDetail.setText(String.valueOf(idDetail));
        txtIdPeminjaman.setText(String.valueOf(idPeminjaman));

        txtBarang.setText(barang);
        txtKeperluan.setText(keperluan);
        txtQty.setText(qty);
        txtTanggal.setText(tanggalPinjam);
        txtTanggalKembali.setText(tanggalKembali);

        btnKembalikan.setEnabled(true);
    }//GEN-LAST:event_tblPengembalianMouseClicked

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        new HomeFormUser().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void btnKembalikanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKembalikanActionPerformed
        if (txtIdDetail.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Pilih barang yang akan dikembalikan!");
            return;
        }

        int idDetail = Integer.parseInt(txtIdDetail.getText());
        Connection conn = null;

        try {
            conn = Koneksi.getConnection();
            conn.setAutoCommit(false);

            // 1️⃣ CEK STATUS DETAIL
            String cek =
                "SELECT d.status_detail, d.jumlah, d.id_sarana " +
                "FROM detail_peminjaman d WHERE d.id_detail = ?";
            PreparedStatement psCheck = conn.prepareStatement(cek);
            psCheck.setInt(1, idDetail);

            ResultSet rs = psCheck.executeQuery();
            if (!rs.next()) {
                JOptionPane.showMessageDialog(this,
                    "Data barang tidak ditemukan!");
                return;
            }

            if (!rs.getString("status_detail").equals("disetujui")) {
                JOptionPane.showMessageDialog(this,
                    "Barang sudah dikembalikan!",
                    "Peringatan",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }

            int jumlah = rs.getInt("jumlah");
            int idSarana = rs.getInt("id_sarana");

            // 2️⃣ UPDATE STATUS DETAIL
            String sqlDetail =
                "UPDATE detail_peminjaman " +
                "SET status_detail = 'dikembalikan' " +
                "WHERE id_detail = ?";
            PreparedStatement ps1 = conn.prepareStatement(sqlDetail);
            ps1.setInt(1, idDetail);
            ps1.executeUpdate();

            // 3️⃣ TAMBAH STOK SARANA
            String sqlStok =
                "UPDATE sarana " +
                "SET jumlah_tersedia = jumlah_tersedia + ? " +
                "WHERE id = ?";
            PreparedStatement ps2 = conn.prepareStatement(sqlStok);
            ps2.setInt(1, jumlah);
            ps2.setInt(2, idSarana);
            ps2.executeUpdate();

            // 4️⃣ OPSIONAL: UPDATE STATUS PEMINJAMAN
            String sqlCekSisa =
                "SELECT COUNT(*) FROM detail_peminjaman " +
                "WHERE id_peminjaman = (" +
                "   SELECT id_peminjaman FROM detail_peminjaman WHERE id_detail=?" +
                ") AND status_detail='disetujui'";

            PreparedStatement ps3 = conn.prepareStatement(sqlCekSisa);
            ps3.setInt(1, idDetail);
            ResultSet rs2 = ps3.executeQuery();
            rs2.next();

            if (rs2.getInt(1) == 0) {
                String sqlFinish =
                    "UPDATE peminjaman SET status='selesai' " +
                    "WHERE id = (" +
                    "   SELECT id_peminjaman FROM detail_peminjaman WHERE id_detail=?" +
                    ")";
                PreparedStatement ps4 = conn.prepareStatement(sqlFinish);
                ps4.setInt(1, idDetail);
                ps4.executeUpdate();
            }

            conn.commit();

            JOptionPane.showMessageDialog(this,
                "Barang berhasil dikembalikan!",
                "Sukses",
                JOptionPane.INFORMATION_MESSAGE);

            tampilPengembalian();
            resetFormPengembalian();
            btnKembalikan.setEnabled(false);

        } catch (Exception e) {

            try { if (conn != null) conn.rollback(); } catch (Exception ex) {}

            JOptionPane.showMessageDialog(this,
                "Gagal mengembalikan barang:\n" + e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE);

        } finally {
            try { if (conn != null) conn.setAutoCommit(true); } catch (Exception e) {}
        }
    }//GEN-LAST:event_btnKembalikanActionPerformed
    
   
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new BarangDipinjam().setVisible(true));
    }
    
    private void tampilPengembalian() {
        DefaultTableModel model =
            (DefaultTableModel) tblPengembalian.getModel();
        model.setRowCount(0);

        int idWarga = UserSession.getInstance().getIdWarga();

        try {
            String sql =
                "SELECT d.id_detail AS id_detail, p.id AS id_peminjaman, " +
                "s.nama_sarana, p.urgensi, d.jumlah, " +
                "p.tanggal_pinjam, p.tanggal_kembali, d.status_detail " +
                "FROM detail_peminjaman d " +
                "JOIN peminjaman p ON d.id_peminjaman = p.id " +
                "JOIN sarana s ON d.id_sarana = s.id " +
                "WHERE p.id_warga = ? " +
                "AND d.status_detail = 'disetujui'";


            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, idWarga);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("id_detail"),        // 0 🔥 ID DETAIL (HIDDEN)
                    rs.getInt("id_peminjaman"),    // 1 ID PEMINJAMAN (HIDDEN)
                    rs.getString("nama_sarana"),   // 2 Barang
                    rs.getString("urgensi"),       // 3 Keperluan
                    rs.getInt("jumlah"),           // 4 Qty
                    rs.getDate("tanggal_pinjam"),  // 5
                    rs.getDate("tanggal_kembali"), // 6
                    rs.getString("status_detail")  // 7
                });
            }


        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "Gagal menampilkan data:\n" + e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE);
        }
    } // copas aja


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnKembalikan;
    private javax.swing.JComboBox<String> cmbStatus;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblPengembalian;
    private javax.swing.JTextField txtBarang;
    private javax.swing.JTextField txtIdDetail;
    private javax.swing.JTextField txtIdPeminjaman;
    private javax.swing.JTextField txtKeperluan;
    private javax.swing.JTextField txtQty;
    private javax.swing.JTextField txtTanggal;
    private javax.swing.JTextField txtTanggalKembali;
    // End of variables declaration//GEN-END:variables

   private void resetFormPengembalian() {
        txtIdPeminjaman.setText("");
        txtBarang.setText("");
        txtQty.setText("");
        txtKeperluan.setText("");
        txtTanggal.setText("");
        txtTanggalKembali.setText("");
    }
} // copas

