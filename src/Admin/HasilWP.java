/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Admin;
import Config.Koneksi;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Arrays;
import java.util.Collections;
import javax.swing.JOptionPane;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author elhannnn
 */
public class HasilWP extends javax.swing.JFrame {
    private int idSaranaAktif;
    private java.sql.Date tanggalPinjam;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(HasilWP.class.getName());
    

    private Connection conn;

    public HasilWP() {
        initComponents();
        conn = Koneksi.getConnection();
        tampilData();
    }
    
    public HasilWP(int idSarana, java.sql.Date tanggalPinjam) {
        if (idSarana <= 0 || tanggalPinjam == null) {
            throw new IllegalArgumentException(
                "Sarana dan tanggal pinjam wajib diisi"
            );
        }

        initComponents();

        this.idSaranaAktif = idSarana;
        this.tanggalPinjam = tanggalPinjam;

        conn = Koneksi.getConnection();

        tampilData();
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblWP = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        btnKembali = new javax.swing.JButton();
        btnHitung = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 767, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 591, Short.MAX_VALUE)
        );

        tblWP.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Id", "Nama Warga", "Barang", "Quantity", "Keperluan", "Dari Tanggal", "Sampai Tanggal", "Status", "Kepemilikan Rumah", "Pekerjaan", "Penghasilan", "Nilai WP", "Ranking"
            }
        ));
        jScrollPane1.setViewportView(tblWP);

        jLabel1.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        jLabel1.setText("Perhitungan WP");

        jPanel2.setBackground(new java.awt.Color(51, 102, 255));

        jLabel6.setFont(new java.awt.Font("Dubai", 1, 24)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Admin");

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/pngaaa.com-7310383.png"))); // NOI18N

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel7)
                .addGap(18, 18, 18)
                .addComponent(jLabel6)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel7)
                    .addComponent(jLabel6))
                .addContainerGap(15, Short.MAX_VALUE))
        );

        btnKembali.setBackground(new java.awt.Color(255, 255, 51));
        btnKembali.setFont(new java.awt.Font("Serif", 0, 18)); // NOI18N
        btnKembali.setText("Kembali");
        btnKembali.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKembaliActionPerformed(evt);
            }
        });

        btnHitung.setBackground(new java.awt.Color(51, 51, 255));
        btnHitung.setFont(new java.awt.Font("Serif", 0, 18)); // NOI18N
        btnHitung.setForeground(new java.awt.Color(255, 255, 255));
        btnHitung.setText("Hitung");
        btnHitung.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHitungActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnKembali)
                        .addGap(29, 29, 29)
                        .addComponent(btnHitung))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 1117, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btnHitung)
                        .addComponent(btnKembali))
                    .addComponent(jLabel1))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnHitungActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHitungActionPerformed
        if (tblWP.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this,
                "Tidak ada data konflik!",
                "Peringatan",
                JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
            "Hitung WP & setujui peminjaman PRIORITAS?",
            "Konfirmasi",
            JOptionPane.YES_NO_OPTION);

        if (confirm != JOptionPane.YES_OPTION) return;

        hitungWP();          // 1️⃣ hitung + sorting
        autoDecisionWP();   // 2️⃣ setujui ranking 1
        tampilData();        // 3️⃣ refresh table
    }//GEN-LAST:event_btnHitungActionPerformed

    private void btnKembaliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKembaliActionPerformed
        new DataPeminjaman().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnKembaliActionPerformed

    
    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(() -> new HasilWP().setVisible(true));
    }
    
    private void autoDecisionWP() {
        if (tblWP.getRowCount() == 0) return;

        Connection conn = null;

        try {
            conn = Koneksi.getConnection();
            conn.setAutoCommit(false);

            // ==========================
            // 1️⃣ AMBIL PEMENANG (WP TERBESAR)
            // ==========================
            int idPeminjamanMenang = Integer.parseInt(
                tblWP.getValueAt(0, 0).toString()
            );

            double nilaiWPMenang = Double.parseDouble(
                tblWP.getValueAt(0, tblWP.getColumnCount() - 1).toString()
            );

            // ==========================
            // 2️⃣ INSERT PEMENANG → HASIL_WP
            // ==========================
            String insertApprove =
                "INSERT INTO hasil_wp (id_detail, nilai_wp, status) " +
                "SELECT d.id_detail, ?, 'disetujui' " +
                "FROM detail_peminjaman d " +
                "WHERE d.id_peminjaman = ? " +
                "AND d.id_sarana = ? " +
                "ON DUPLICATE KEY UPDATE " +
                "nilai_wp = VALUES(nilai_wp), " +
                "status = 'disetujui'";

            PreparedStatement psApprove = conn.prepareStatement(insertApprove);
            psApprove.setDouble(1, nilaiWPMenang);
            psApprove.setInt(2, idPeminjamanMenang);
            psApprove.setInt(3, idSaranaAktif);
            psApprove.executeUpdate();

            // ==========================
            // 3️⃣ INSERT YANG KALAH → HASIL_WP
            // ==========================
            String insertReject =
                "INSERT INTO hasil_wp (id_detail, nilai_wp, status) " +
                "SELECT d.id_detail, 0, 'ditolak' " +
                "FROM detail_peminjaman d " +
                "WHERE d.id_peminjaman <> ? " +
                "AND d.id_sarana = ? " +
                "ON DUPLICATE KEY UPDATE " +
                "status = 'ditolak'";

            PreparedStatement psReject = conn.prepareStatement(insertReject);
            psReject.setInt(1, idPeminjamanMenang);
            psReject.setInt(2, idSaranaAktif);
            psReject.executeUpdate();

            // ==========================
            // 4️⃣ SINKRON STATUS → DETAIL_PEMINJAMAN
            // ==========================
            String syncDetail =
                "UPDATE detail_peminjaman d " +
                "JOIN hasil_wp h ON h.id_detail = d.id_detail " +
                "SET d.status_detail = h.status " +
                "WHERE d.id_sarana = ?";

            PreparedStatement psSyncDetail = conn.prepareStatement(syncDetail);
            psSyncDetail.setInt(1, idSaranaAktif);
            psSyncDetail.executeUpdate();

            // ==========================
            // 5️⃣ KURANGI STOK (YANG DISETUJUI SAJA)
            // ==========================
            String kurangiStok =
                "UPDATE sarana s " +
                "JOIN detail_peminjaman d ON d.id_sarana = s.id " +
                "SET s.jumlah_tersedia = s.jumlah_tersedia - d.jumlah " +
                "WHERE d.id_sarana = ? " +
                "AND d.status_detail = 'disetujui' " +
                "AND s.jumlah_tersedia >= d.jumlah";

            PreparedStatement psStok = conn.prepareStatement(kurangiStok);
            psStok.setInt(1, idSaranaAktif);

            if (psStok.executeUpdate() == 0) {
                throw new Exception("Stok sarana tidak mencukupi!");
            }

            // ==========================
            // 6️⃣ UPDATE HEADER PEMINJAMAN
            // ==========================
            String sqlHeader =
                "SELECT DISTINCT id_peminjaman " +
                "FROM detail_peminjaman " +
                "WHERE id_sarana = ?";

            PreparedStatement psHeader = conn.prepareStatement(sqlHeader);
            psHeader.setInt(1, idSaranaAktif);
            ResultSet rsHeader = psHeader.executeQuery();

            while (rsHeader.next()) {
                updateStatusPeminjaman(conn, rsHeader.getInt("id_peminjaman"));
            }

            conn.commit();

            JOptionPane.showMessageDialog(this,
                "Auto Decision WP berhasil:\n" +
                "✔ Hasil WP tersimpan\n" +
                "✔ Detail & header terupdate\n" +
                "📦 Stok disesuaikan",
                "Sukses",
                JOptionPane.INFORMATION_MESSAGE
            );

            tampilData();

        } catch (Exception e) {
            try { if (conn != null) conn.rollback(); } catch (Exception ex) {}

            JOptionPane.showMessageDialog(this,
                "Auto decision gagal:\n" + e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE
            );

        } finally {
            try { if (conn != null) conn.setAutoCommit(true); } catch (Exception e) {}
        }
    }

    private void updateStatusPeminjaman(Connection conn, int idPeminjaman) {
        try {
            String sql =
                "SELECT " +
                "SUM(status_detail = 'pending') AS pending, " +
                "SUM(status_detail IN ('disetujui','dipinjam')) AS aktif, " +
                "SUM(status_detail = 'dikembalikan') AS kembali, " +
                "COUNT(*) AS total " +
                "FROM detail_peminjaman WHERE id_peminjaman = ?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, idPeminjaman);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                int pending = rs.getInt("pending");
                int aktif = rs.getInt("aktif");
                int kembali = rs.getInt("kembali");
                int total = rs.getInt("total");

                String statusHeader;

                if (kembali == total) {
                    statusHeader = "selesai";
                } else if (aktif > 0) {
                    statusHeader = "aktif";
                } else if (pending == total) {
                    statusHeader = "pending";
                } else {
                    statusHeader = "dibatalkan";
                }

                PreparedStatement up =
                    conn.prepareStatement(
                        "UPDATE peminjaman SET status=? WHERE id=?");
                up.setString(1, statusHeader);
                up.setInt(2, idPeminjaman);
                up.executeUpdate();
            }

        } catch (SQLException e) {
            throw new RuntimeException(
                "Gagal update status peminjaman", e);
        }
    } 
    
    private void tampilData() {

        DefaultTableModel model = (DefaultTableModel) tblWP.getModel();
        model.setRowCount(0);

        try {
            String sql =
                "SELECT p.id, w.nama_lengkap, s.nama_sarana, d.jumlah, " +
                "p.urgensi, p.tanggal_pinjam, p.tanggal_kembali, " +
                "w.status_pernikahan, w.kepemilikan_rumah, " +
                "w.pekerjaan, w.penghasilan " +
                "FROM detail_peminjaman d " +
                "JOIN peminjaman p ON d.id_peminjaman = p.id " +
                "JOIN warga w ON p.id_warga = w.id " +
                "JOIN sarana s ON d.id_sarana = s.id " +
                "WHERE d.status_detail = 'pending' " +   // 🔥 KUNCI
                "AND d.id_sarana = ? " +
                "AND DATE(p.tanggal_pinjam) = ?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, idSaranaAktif);
            ps.setDate(2, tanggalPinjam);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[] {
                    rs.getInt("id"),                 // id_peminjaman
                    rs.getString("nama_lengkap"),
                    rs.getString("nama_sarana"),
                    rs.getInt("jumlah"),
                    rs.getString("urgensi"),
                    rs.getDate("tanggal_pinjam"),
                    rs.getDate("tanggal_kembali"),
                    rs.getString("status_pernikahan"),
                    rs.getString("kepemilikan_rumah"),
                    rs.getString("pekerjaan"),
                    rs.getInt("penghasilan"),
                    "", // nilai S
                    "", // nilai V
                    ""  // ranking
                });
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "Gagal menampilkan data:\n" + e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    } 
    
    private int nilaiUrgensi(String u) {
        switch (u) {
            case "Kematian": return 5;
            case "Pernikahan": return 4;
            case "Sunatan": return 3;
            case "Pengajian": return 2;
            case "Arisan": return 1;
            case "Acara Pribadi": return 1;
            default: return 1;
        }
    }

    
    private int nilaiStatus(String s) {
        switch (s) {
            case "Fakir Miskin": return 4;
            case "Yatim / Piatu": return 3;
            case "Janda": return 3;
            case "Menikah": return 2;
            case "Belum Menikah": return 1;
            default: return 1;
        }
    }

    private int nilaiRumah(String r) {
        switch (r) {
            case "Tinggal Bareng Orang Tua": return 3;
            case "Kontrak": return 2;
            case "Rumah Sendiri": return 1;
            default: return 1;
        }
    }

    
    
    private int nilaiPekerjaan(String p) {
        switch (p) {
            case "Tidak Bekerja": return 5;
            case "Karyawan Swasta": return 4;
            case "Karyawan BUMN": return 3;
            case "PNS":
            case "TNI":
            case "POLRI": return 2;
            default: return 1;
        }
    }

    
    private int nilaiPenghasilan(int gaji) {
        if (gaji == 0) return 5;
        if (gaji <= 1000000) return 4;
        if (gaji <= 3000000) return 3;
        return 1;
    }


    
    private void hitungWP() {

        int rowCount = tblWP.getRowCount();
        if (rowCount == 0) return;

        double[] nilaiS = new double[rowCount];
        double totalS = 0;

        double w1 = 0.40; // urgensi
        double w2 = 0.10; // status
        double w3 = 0.15; // rumah
        double w4 = 0.20; // pekerjaan
        double w5 = 0.15; // penghasilan

        for (int i = 0; i < rowCount; i++) {

            // ✅ AMBIL STRING, BUKAN PARSE INT
            String urgensi   = tblWP.getValueAt(i, 4).toString();
            String status    = tblWP.getValueAt(i, 7).toString();
            String rumah     = tblWP.getValueAt(i, 8).toString();
            String pekerjaan = tblWP.getValueAt(i, 9).toString();
            int penghasilan  = Integer.parseInt(
                tblWP.getValueAt(i, 10).toString()
            );

            // ✅ KONVERSI KE NILAI WP
            int c1 = nilaiUrgensi(urgensi);
            int c2 = nilaiStatus(status);
            int c3 = nilaiRumah(rumah);
            int c4 = nilaiPekerjaan(pekerjaan);
            int c5 = nilaiPenghasilan(penghasilan);

            // ✅ RUMUS WP
            double S =
                Math.pow(c1, w1) *
                Math.pow(c2, w2) *
                Math.pow(c3, w3) *
                Math.pow(c4, w4) *
                Math.pow(c5, w5);

            nilaiS[i] = S;
            totalS += S;

            // tampilkan nilai S
            tblWP.setValueAt(String.format("%.5f", S), i, 11);
        }

        // normalisasi + ranking
        beriRanking(nilaiS, totalS);
    } // copas aja



    private void beriRanking(double[] wp, double total) {
        int n = wp.length;
        int colCount = tblWP.getColumnCount();

        Double[][] data = new Double[n][2];

        // hitung nilai V
        for (int i = 0; i < n; i++) {
            double v = wp[i] / total;
            data[i][0] = (double) i; 
            data[i][1] = v;

            tblWP.setValueAt(String.format("%.5f", v), i, 12); 
        }

        Arrays.sort(data, (a, b) -> Double.compare(b[1], a[1]));

        DefaultTableModel model = (DefaultTableModel) tblWP.getModel();
        Object[][] temp = new Object[n][colCount];

        for (int i = 0; i < n; i++) {
            int row = data[i][0].intValue();

            for (int j = 0; j < colCount; j++) {
                temp[i][j] = model.getValueAt(row, j);
            }

            temp[i][colCount - 1] = i + 1;
        }

        model.setRowCount(0);
        for (Object[] row : temp) {
            model.addRow(row);
        }
    }
    

   


    


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnHitung;
    private javax.swing.JButton btnKembali;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblWP;
    // End of variables declaration//GEN-END:variables
}
