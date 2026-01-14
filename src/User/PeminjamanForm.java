package User;

import Admin.*;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;

import Config.Koneksi;
import java.sql.*;
import javax.swing.*;
import Session.UserSession;
import Auth.LoginForm;
import java.util.Date;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.util.logging.Level;

public class PeminjamanForm extends javax.swing.JFrame {
    private int idWargaLogin;
    private String namaWargaLogin;
    private Connection conn;

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(PeminjamanForm.class.getName());


    public PeminjamanForm() {
        initComponents();

        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                try {
                    if (conn != null && !conn.isClosed()) {
                        conn.close();
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });
        
        DefaultTableModel model = new DefaultTableModel(
            new Object[]{"ID Barang", "Nama Barang", "Jumlah"},
            0
        );
        tblKeranjang.setModel(model);

        setLocationRelativeTo(null);
        setTitle("Form Pengajuan Peminjaman Sarana RT");

        UserSession session = UserSession.getInstance();
        if (session.getIdWarga() <= 0) {
            JOptionPane.showMessageDialog(this,
                "Silakan login terlebih dahulu!",
                "Akses Ditolak", JOptionPane.ERROR_MESSAGE);
            new LoginForm().setVisible(true);
            dispose();
            return;
        }

        idWargaLogin = session.getIdWarga();
        namaWargaLogin = session.getNamaWarga();

        conn = Koneksi.getConnection(); // buka koneksi

        txtNamaWarga.setEditable(false);
        txtNamaWarga.setText(namaWargaLogin);

        loadBarangComboBox();
    }

   private void loadNamaWarga() {
    String sql = "SELECT nama_lengkap FROM warga WHERE id = ?";

    try (PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setInt(1, idWargaLogin);

        try (ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                txtNamaWarga.setText(rs.getString("nama_lengkap"));
            } else {
                txtNamaWarga.setText("Warga tidak ditemukan");
            }
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, 
                "Gagal load nama: " + e.getMessage());
        e.printStackTrace();
    }
}


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txtNamaWarga = new javax.swing.JTextField();
        cmbBarang = new javax.swing.JComboBox<>();
        txtQuantity = new javax.swing.JTextField();
        tglBalikin = new com.toedter.calendar.JDateChooser();
        tglPinjam = new com.toedter.calendar.JDateChooser();
        jButton1 = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        jButton4 = new javax.swing.JButton();
        cmbKeperluan = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblKeranjang = new javax.swing.JTable();
        jButton2 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Dubai", 0, 24)); // NOI18N
        jLabel1.setText("Form Peminjaman");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 40, -1, -1));

        jLabel2.setFont(new java.awt.Font("Serif", 0, 14)); // NOI18N
        jLabel2.setText("Peminjam");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 130, -1, -1));

        jLabel3.setFont(new java.awt.Font("Serif", 0, 14)); // NOI18N
        jLabel3.setText("Barang");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 170, -1, -1));

        jLabel4.setFont(new java.awt.Font("Serif", 0, 14)); // NOI18N
        jLabel4.setText("Quantity");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 210, -1, -1));

        jLabel5.setFont(new java.awt.Font("Serif", 0, 14)); // NOI18N
        jLabel5.setText("Pinjam Tanggal");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 280, -1, -1));

        jLabel6.setFont(new java.awt.Font("Serif", 0, 14)); // NOI18N
        jLabel6.setText("Sampai Tanggal");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 320, -1, -1));
        getContentPane().add(txtNamaWarga, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 120, 200, -1));

        cmbBarang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbBarangActionPerformed(evt);
            }
        });
        getContentPane().add(cmbBarang, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 160, 200, -1));
        getContentPane().add(txtQuantity, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 200, 200, -1));
        getContentPane().add(tglBalikin, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 320, 200, -1));
        getContentPane().add(tglPinjam, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 280, 200, -1));

        jButton1.setBackground(new java.awt.Color(51, 102, 255));
        jButton1.setFont(new java.awt.Font("Serif", 0, 14)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("Ajukan Peminjaman");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 370, -1, -1));

        jLabel7.setFont(new java.awt.Font("Serif", 0, 14)); // NOI18N
        jLabel7.setText("Keperluan");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 250, -1, -1));

        jButton4.setBackground(new java.awt.Color(255, 255, 0));
        jButton4.setFont(new java.awt.Font("Serif", 0, 14)); // NOI18N
        jButton4.setText("Kembali");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 420, 150, -1));

        cmbKeperluan.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Pernikahan", "Arisan", "Pengajian", "Kematian", "Sunatan", "Acara Pribadi" }));
        getContentPane().add(cmbKeperluan, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 240, 200, -1));

        tblKeranjang.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tblKeranjang);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 30, 440, -1));

        jButton2.setBackground(new java.awt.Color(51, 102, 255));
        jButton2.setFont(new java.awt.Font("Serif", 0, 14)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setText("Tambah Barang");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 370, 170, -1));

        jButton5.setBackground(new java.awt.Color(255, 0, 0));
        jButton5.setFont(new java.awt.Font("Serif", 0, 14)); // NOI18N
        jButton5.setForeground(new java.awt.Color(255, 255, 255));
        jButton5.setText("Hapus");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 420, 170, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cmbBarangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbBarangActionPerformed
    }//GEN-LAST:event_cmbBarangActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        ajukanPeminjaman();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        new HomeFormUser().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        BarangItem barang = (BarangItem) cmbBarang.getSelectedItem();

        if (barang == null || txtQuantity.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Barang & jumlah wajib diisi!");
            return;
        }

        int jumlah = Integer.parseInt(txtQuantity.getText());

        DefaultTableModel model =
        (DefaultTableModel) tblKeranjang.getModel();

        model.addRow(new Object[]{
            barang.getId(),
            barang.getNama(),
            jumlah
        });

        txtQuantity.setText("");
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        int row = tblKeranjang.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Pilih barang yang mau dihapus!");
            return;
        }

        DefaultTableModel model =
            (DefaultTableModel) tblKeranjang.getModel();
        model.removeRow(row);
    }//GEN-LAST:event_jButton5ActionPerformed
    
    
    
    private boolean ajukanPeminjaman() {
        DefaultTableModel model =
            (DefaultTableModel) tblKeranjang.getModel();

        if (model.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this,
                "Keranjang masih kosong!");
            return false;
        }

        Date datePinjam = tglPinjam.getDate();
        Date dateKembali = tglBalikin.getDate();

        if (datePinjam == null || dateKembali == null) {
            JOptionPane.showMessageDialog(this,
                "Pilih tanggal pinjam dan kembali!");
            return false;
        }

        if (dateKembali.before(datePinjam)) {
            JOptionPane.showMessageDialog(this,
                "Tanggal kembali tidak boleh sebelum tanggal pinjam!");
            return false;
        }

        // ✅ AMAN DARI NULL
        String keperluan = "Acara RT / Hajatan";
        if (cmbKeperluan.getSelectedItem() != null) {
            keperluan = cmbKeperluan.getSelectedItem().toString();
        }

        Connection conn = null;

        try {
            conn = Koneksi.getConnection();
            conn.setAutoCommit(false);

            // =========================
            // 1️⃣ INSERT HEADER
            // =========================
            String sqlHeader =
                "INSERT INTO peminjaman " +
                "(id_warga, tanggal_pinjam, tanggal_kembali, urgensi, status) " +
                "VALUES (?, ?, ?, ?, 'pending')";

            PreparedStatement psHeader =
                conn.prepareStatement(sqlHeader,
                    Statement.RETURN_GENERATED_KEYS);

            psHeader.setInt(1, idWargaLogin);
            psHeader.setDate(2, new java.sql.Date(datePinjam.getTime()));
            psHeader.setDate(3, new java.sql.Date(dateKembali.getTime()));
            psHeader.setString(4, keperluan);
            psHeader.executeUpdate();

            ResultSet rsKey = psHeader.getGeneratedKeys();
            if (!rsKey.next()) {
                throw new Exception("Gagal mendapatkan ID peminjaman!");
            }

            int idPeminjaman = rsKey.getInt(1);

            // =========================
            // 2️⃣ INSERT DETAIL
            // =========================
            String sqlDetail =
                "INSERT INTO detail_peminjaman " +
                "(id_peminjaman, id_sarana, jumlah, status_detail) " +
                "VALUES (?, ?, ?, 'pending')";

            PreparedStatement psDetail =
                conn.prepareStatement(sqlDetail);

            for (int i = 0; i < model.getRowCount(); i++) {

                int idSarana =
                    Integer.parseInt(model.getValueAt(i, 0).toString());
                int jumlah =
                    Integer.parseInt(model.getValueAt(i, 2).toString());

                // 🔍 CEK STOK
                String cekStok =
                    "SELECT jumlah_tersedia FROM sarana WHERE id=?";
                PreparedStatement psCek =
                    conn.prepareStatement(cekStok);
                psCek.setInt(1, idSarana);
                ResultSet rs = psCek.executeQuery();

                if (rs.next() && rs.getInt(1) < jumlah) {
                    throw new Exception(
                        "Stok tidak cukup untuk barang ID: " + idSarana);
                }

                psDetail.setInt(1, idPeminjaman);
                psDetail.setInt(2, idSarana);
                psDetail.setInt(3, jumlah);
                psDetail.executeUpdate();
            }

            conn.commit();

            JOptionPane.showMessageDialog(this,
                "Pengajuan peminjaman berhasil dikirim!\n" +
                "Menunggu persetujuan Pak RT.",
                "Sukses",
                JOptionPane.INFORMATION_MESSAGE
            );

            model.setRowCount(0);
            resetForm();

            return true;

        } catch (Exception e) {

            try { if (conn != null) conn.rollback(); } catch (Exception ex) {}

            JOptionPane.showMessageDialog(this,
                "Gagal mengajukan peminjaman:\n" + e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE
            );

        } finally {
            try { if (conn != null) conn.setAutoCommit(true); } catch (Exception e) {}
        }

        return false;
    }
    
    private void loadBarangComboBox() {
        String sql =
            "SELECT id, nama_sarana, jumlah_tersedia " +
            "FROM sarana WHERE jumlah_tersedia > 0 " +
            "ORDER BY nama_sarana";

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            cmbBarang.removeAllItems();

            while (rs.next()) {
                cmbBarang.addItem(
                    new BarangItem(
                        rs.getInt("id"),
                        rs.getString("nama_sarana")
                    )
                );
            }

            if (cmbBarang.getItemCount() == 0) {
                JOptionPane.showMessageDialog(this,
                    "Tidak ada barang tersedia!");
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
            this,
            "Gagal memuat data barang:\n" + e.getMessage(),
            "Error",
            JOptionPane.ERROR_MESSAGE
            );
        }
    }
    
    private void resetForm() {
    // Kosongkan keranjang
        DefaultTableModel model =
            (DefaultTableModel) tblKeranjang.getModel();
        model.setRowCount(0);

        // Reset input
        cmbBarang.setSelectedIndex(-1);
        txtQuantity.setText("");
        tglPinjam.setDate(null);
        tglBalikin.setDate(null);
        cmbKeperluan.setSelectedIndex(0);
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new PeminjamanForm().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<BarangItem> cmbBarang;
    private javax.swing.JComboBox<String> cmbKeperluan;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblKeranjang;
    private com.toedter.calendar.JDateChooser tglBalikin;
    private com.toedter.calendar.JDateChooser tglPinjam;
    private javax.swing.JTextField txtNamaWarga;
    private javax.swing.JTextField txtQuantity;
    // End of variables declaration//GEN-END:variables
}

class BarangItem {
    private int id;
    private String nama;

    public BarangItem(int id, String nama) {
        this.id = id;
        this.nama = nama;
    }

    public int getId() { return id; }
    public String getNama() { return nama; }

    @Override
    public String toString() {
        return nama; // tampil di ComboBox
    }
}

