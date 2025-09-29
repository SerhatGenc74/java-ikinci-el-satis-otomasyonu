package Frame;
import Class.*;

public class AdminFrame extends javax.swing.JFrame {
   
    public AdminFrame() {
        initComponents();
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnKullaniciYonetim = new javax.swing.JButton();
        btnUrunYonetim = new javax.swing.JButton();
        btnSiparisYonetim = new javax.swing.JButton();
        btnOturumKapat = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        btnCikis = new javax.swing.JButton();
        btnAdresYonetim2 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        btnKullaniciYonetim.setText("Kullanıcı Yönetim");
        btnKullaniciYonetim.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKullaniciYonetimActionPerformed(evt);
            }
        });

        btnUrunYonetim.setText("Ürün Yönetim");
        btnUrunYonetim.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUrunYonetimActionPerformed(evt);
            }
        });

        btnSiparisYonetim.setText("Sipariş Yönetim");
        btnSiparisYonetim.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSiparisYonetimActionPerformed(evt);
            }
        });

        btnOturumKapat.setText("Oturumu Kapat");
        btnOturumKapat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnOturumKapatActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jLabel1.setText("ADMİN PANEL");

        btnCikis.setText("Çıkış");
        btnCikis.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCikisActionPerformed(evt);
            }
        });

        btnAdresYonetim2.setText("Adres Yönetim");
        btnAdresYonetim2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAdresYonetim2ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(186, 186, 186)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 247, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(76, 76, 76)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnCikis, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnOturumKapat, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(131, 131, 131))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnKullaniciYonetim)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnUrunYonetim, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnSiparisYonetim, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnAdresYonetim2, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap(65, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnKullaniciYonetim, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnUrunYonetim, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSiparisYonetim, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAdresYonetim2, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 58, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCikis, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnOturumKapat, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(23, 23, 23))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnKullaniciYonetimActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKullaniciYonetimActionPerformed
        KullaniciYonetimForm ky = new KullaniciYonetimForm();
        ky.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        ky.setVisible(true);
    }//GEN-LAST:event_btnKullaniciYonetimActionPerformed

    private void btnUrunYonetimActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUrunYonetimActionPerformed
        UrunYonetimFrame uf = new UrunYonetimFrame();
        uf.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        uf.setVisible(true);
    }//GEN-LAST:event_btnUrunYonetimActionPerformed

    private void btnSiparisYonetimActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSiparisYonetimActionPerformed
        SiparisYonetimFrame syf = new SiparisYonetimFrame();
        syf.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        syf.setVisible(true);
    }//GEN-LAST:event_btnSiparisYonetimActionPerformed

    private void btnOturumKapatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnOturumKapatActionPerformed
        KullaniciOturum.OturumSonlandir();
        this.setVisible(false);
        GirisFrame giris = new GirisFrame();
        giris.setVisible(true);
    }//GEN-LAST:event_btnOturumKapatActionPerformed

    private void btnCikisActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCikisActionPerformed
        System.exit(0);
    }//GEN-LAST:event_btnCikisActionPerformed

    private void btnAdresYonetim2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAdresYonetim2ActionPerformed
        AdresYonetimFrame ayf = new AdresYonetimFrame();
        ayf.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        ayf.setVisible(true);
    }//GEN-LAST:event_btnAdresYonetim2ActionPerformed

    
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new AdminFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdresYonetim2;
    private javax.swing.JButton btnCikis;
    private javax.swing.JButton btnKullaniciYonetim;
    private javax.swing.JButton btnOturumKapat;
    private javax.swing.JButton btnSiparisYonetim;
    private javax.swing.JButton btnUrunYonetim;
    private javax.swing.JLabel jLabel1;
    // End of variables declaration//GEN-END:variables
}
