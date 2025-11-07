package AplikasiCekCuaca;

import java.io.*;
import java.net.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import org.json.*;

public class FormCuaca extends javax.swing.JFrame {

    private String apiKey = "42d2f10ecc2e855b59a4acb7f9fde741"; // API key kamu

    public FormCuaca() {
        initComponents();
        setTitle("Aplikasi Cek Cuaca");
        setLocationRelativeTo(null);
        DefaultTableModel model = new DefaultTableModel(new Object[]{"Kota", "Suhu (°C)", "Deskripsi"}, 0);
        tblDataCuaca.setModel(model);
    }
    
    private JSONObject getDataCuaca(String kota) {
        try {
            String urlStr = "https://api.openweathermap.org/data/2.5/weather?q="
                    + kota + "&appid=" + apiKey + "&units=metric&lang=id";
            URL url = new URL(urlStr);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) {
                sb.append(line);
            }
            br.close();

            return new JSONObject(sb.toString());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Kota tidak ditemukan atau koneksi bermasalah!");
            return null;
        }
    }
    
    private void tampilkanCuaca(JSONObject data) {
    if (data == null) return;

    JSONObject main = data.getJSONObject("main");
    JSONArray weather = data.getJSONArray("weather");
    JSONObject kondisi = weather.getJSONObject(0);

    String namaKota = data.getString("name");
    double suhu = main.getDouble("temp");
    String deskripsi = kondisi.getString("description");
    String ikon = kondisi.getString("icon");

    lblHasil.setText("Kota: " + namaKota + " | Suhu: " + suhu + "°C | " + deskripsi);

    // Gambar ikon cuaca dari URL
    try {
        URL imgUrl = new URL("https://openweathermap.org/img/wn/" + ikon + "@2x.png");
        ImageIcon img = new ImageIcon(new ImageIcon(imgUrl).getImage().getScaledInstance(80, 80, java.awt.Image.SCALE_SMOOTH));
        lblGambar.setIcon(img);
    } catch (Exception e) {
        lblGambar.setIcon(null);
    }

    // Tambahkan ke tabel
    DefaultTableModel model = (DefaultTableModel) tblDataCuaca.getModel();
    model.addRow(new Object[]{namaKota, suhu, deskripsi});
}
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        lblKota = new javax.swing.JLabel();
        txtKota = new javax.swing.JTextField();
        btnCek = new javax.swing.JButton();
        lblHasil = new javax.swing.JLabel();
        lblGambar = new javax.swing.JLabel();
        cmbFavorit = new javax.swing.JComboBox<>();
        lblFavorit = new javax.swing.JLabel();
        btnSimpanFavorit = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblDataCuaca = new javax.swing.JTable();
        btnSimpanCSV = new javax.swing.JButton();
        btnMuatData = new javax.swing.JButton();

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(jTable1);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel1.setText("APLIKASI CEK CUACA");

        lblKota.setText("Masukan Nama Kota");

        btnCek.setText(" Cek Cuaca");
        btnCek.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCekActionPerformed(evt);
            }
        });

        cmbFavorit.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                cmbFavoritItemStateChanged(evt);
            }
        });
        cmbFavorit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbFavoritActionPerformed(evt);
            }
        });

        lblFavorit.setText("Favorit");

        btnSimpanFavorit.setText("Simpan Ke Favorit");
        btnSimpanFavorit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimpanFavoritActionPerformed(evt);
            }
        });

        tblDataCuaca.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane2.setViewportView(tblDataCuaca);

        btnSimpanCSV.setText("Simpan Ke CSV");
        btnSimpanCSV.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimpanCSVActionPerformed(evt);
            }
        });

        btnMuatData.setText("Muat Data");
        btnMuatData.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMuatDataActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(208, 208, 208)
                        .addComponent(jLabel1))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                .addGap(65, 65, 65)
                                .addComponent(lblKota)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(txtKota, javax.swing.GroupLayout.PREFERRED_SIZE, 213, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 380, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(lblHasil)
                                        .addGap(80, 80, 80)
                                        .addComponent(lblGambar))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(lblFavorit)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(cmbFavorit, javax.swing.GroupLayout.PREFERRED_SIZE, 213, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(btnCek, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnSimpanFavorit, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(btnMuatData, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnSimpanCSV, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblKota)
                    .addComponent(txtKota, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCek))
                .addGap(65, 65, 65)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblHasil)
                    .addComponent(lblGambar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 66, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cmbFavorit, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblFavorit)
                    .addComponent(btnSimpanFavorit))
                .addGap(11, 11, 11)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addGap(46, 46, 46)
                        .addComponent(btnSimpanCSV)
                        .addGap(18, 18, 18)
                        .addComponent(btnMuatData)))
                .addGap(37, 37, 37))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCekActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCekActionPerformed
        String kota = txtKota.getText().trim();
if (kota.isEmpty()) {
    JOptionPane.showMessageDialog(this, "Masukkan nama kota terlebih dahulu!");
    return;
}
JSONObject data = getDataCuaca(kota);
tampilkanCuaca(data);
    }//GEN-LAST:event_btnCekActionPerformed

    private void btnSimpanFavoritActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanFavoritActionPerformed
        String kota = txtKota.getText().trim();
if (!kota.isEmpty()) {
    cmbFavorit.addItem(kota);
    JOptionPane.showMessageDialog(this, "Kota " + kota + " ditambahkan ke favorit!");
} else {
    JOptionPane.showMessageDialog(this, "Masukkan nama kota terlebih dahulu!");
}
    }//GEN-LAST:event_btnSimpanFavoritActionPerformed

    private void cmbFavoritItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_cmbFavoritItemStateChanged
       if (evt.getStateChange() == java.awt.event.ItemEvent.SELECTED) {
    String kota = cmbFavorit.getSelectedItem().toString();
    txtKota.setText(kota);
}
    }//GEN-LAST:event_cmbFavoritItemStateChanged

    private void btnSimpanCSVActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanCSVActionPerformed
       try (FileWriter fw = new FileWriter("data_cuaca.csv")) {
    DefaultTableModel model = (DefaultTableModel) tblDataCuaca.getModel();
    for (int i = 0; i < model.getRowCount(); i++) {
        fw.append(model.getValueAt(i, 0) + "," + model.getValueAt(i, 1) + "," + model.getValueAt(i, 2) + "\n");
    }
    JOptionPane.showMessageDialog(this, "Data berhasil disimpan ke CSV!");
} catch (Exception e) {
    JOptionPane.showMessageDialog(this, "Terjadi kesalahan saat menyimpan data!");
}

    }//GEN-LAST:event_btnSimpanCSVActionPerformed

    private void btnMuatDataActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMuatDataActionPerformed
        try (BufferedReader br = new BufferedReader(new FileReader("data_cuaca.csv"))) {
    String line;
    DefaultTableModel model = (DefaultTableModel) tblDataCuaca.getModel();
    model.setRowCount(0); // kosongkan tabel dulu
    while ((line = br.readLine()) != null) {
        String[] data = line.split(",");
        model.addRow(data);
    }
    JOptionPane.showMessageDialog(this, "Data berhasil dimuat dari CSV!");
} catch (Exception e) {
    JOptionPane.showMessageDialog(this, "File data belum ada atau terjadi kesalahan!");
}

    }//GEN-LAST:event_btnMuatDataActionPerformed

    private void cmbFavoritActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbFavoritActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbFavoritActionPerformed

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
            java.util.logging.Logger.getLogger(FormCuaca.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FormCuaca.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FormCuaca.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FormCuaca.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FormCuaca().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCek;
    private javax.swing.JButton btnMuatData;
    private javax.swing.JButton btnSimpanCSV;
    private javax.swing.JButton btnSimpanFavorit;
    private javax.swing.JComboBox<String> cmbFavorit;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel lblFavorit;
    private javax.swing.JLabel lblGambar;
    private javax.swing.JLabel lblHasil;
    private javax.swing.JLabel lblKota;
    private javax.swing.JTable tblDataCuaca;
    private javax.swing.JTextField txtKota;
    // End of variables declaration//GEN-END:variables
}
