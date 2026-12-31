package view;

public class FormUtama extends javax.swing.JFrame {

    public FormUtama() {
        initComponents();
        model.UserSession sesi = model.UserSession.getAktif();
        boolean isAdmin = sesi != null && "admin".equalsIgnoreCase(sesi.getRole());
        menuMaster.setEnabled(isAdmin);
        menuLaporan.setEnabled(isAdmin);
        lblSelamat.setText("Selamat datang, " + (sesi == null ? "" : sesi.getNama())
                + " (" + (sesi == null ? "" : sesi.getRole()) + ")");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblSelamat = new javax.swing.JLabel();
        jMenuBar1 = new javax.swing.JMenuBar();
        menuData = new javax.swing.JMenu();
        menuMaster = new javax.swing.JMenuItem();
        menuPengajuan = new javax.swing.JMenuItem();
        menuLaporan = new javax.swing.JMenuItem();
        menuAkun = new javax.swing.JMenu();
        menuLogout = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Sistem Layanan Surat dan Kegiatan Mahasiswa");

        lblSelamat.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblSelamat.setText("Selamat datang");

        menuData.setText("Data");

        menuMaster.setText("Jenis Layanan");
        menuMaster.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                menuMasterActionPerformed(evt);
            }
        });
        menuData.add(menuMaster);

        menuPengajuan.setText("Pengajuan");
        menuPengajuan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                menuPengajuanActionPerformed(evt);
            }
        });
        menuData.add(menuPengajuan);

        menuLaporan.setText("Laporan");
        menuLaporan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                menuLaporanActionPerformed(evt);
            }
        });
        menuData.add(menuLaporan);

        jMenuBar1.add(menuData);

        menuAkun.setText("Akun");

        menuLogout.setText("Logout");
        menuLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                menuLogoutActionPerformed(evt);
            }
        });
        menuAkun.add(menuLogout);

        jMenuBar1.add(menuAkun);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblSelamat, javax.swing.GroupLayout.DEFAULT_SIZE, 876, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(250, 250, 250)
                .addComponent(lblSelamat)
                .addContainerGap(250, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void menuMasterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_menuMasterActionPerformed
        new FormJenisLayanan(this, true).setVisible(true);
    }//GEN-LAST:event_menuMasterActionPerformed

    private void menuPengajuanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_menuPengajuanActionPerformed
        javax.swing.JOptionPane.showMessageDialog(this, "Form pengajuan dikerjakan Anggota 3");
    }//GEN-LAST:event_menuPengajuanActionPerformed

    private void menuLaporanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_menuLaporanActionPerformed
        javax.swing.JOptionPane.showMessageDialog(this, "Laporan dikerjakan Anggota 5");
    }//GEN-LAST:event_menuLaporanActionPerformed

    private void menuLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_menuLogoutActionPerformed
        model.UserSession.logout();
        dispose();
        new FormLogin1().setVisible(true);
    }//GEN-LAST:event_menuLogoutActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FormUtama().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JLabel lblSelamat;
    private javax.swing.JMenu menuAkun;
    private javax.swing.JMenu menuData;
    private javax.swing.JMenuItem menuLaporan;
    private javax.swing.JMenuItem menuLogout;
    private javax.swing.JMenuItem menuMaster;
    private javax.swing.JMenuItem menuPengajuan;
    // End of variables declaration//GEN-END:variables
}
