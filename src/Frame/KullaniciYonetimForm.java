package Frame;

import Class.*;
import java.lang.invoke.MethodHandles;
import java.util.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
public class KullaniciYonetimForm extends javax.swing.JFrame {

     KullaniciYonetim ky = new KullaniciYonetim();
    public KullaniciYonetimForm() {
        initComponents();
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        KullaniciTable = new javax.swing.JTable();
        btnEkle = new javax.swing.JButton();
        btnListele = new javax.swing.JButton();
        btnGuncelle = new javax.swing.JButton();
        btnSil = new javax.swing.JButton();
        txtAdSoyad = new javax.swing.JTextField();
        txtEmailAra = new javax.swing.JTextField();
        txtSifre = new javax.swing.JTextField();
        txtTelNo = new javax.swing.JTextField();
        txtRolID = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        txtID = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowActivated(java.awt.event.WindowEvent evt) {
                formWindowActivated(evt);
            }
        });

        KullaniciTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        KullaniciTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                KullaniciTableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(KullaniciTable);

        btnEkle.setText("Ekle");
        btnEkle.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEkleActionPerformed(evt);
            }
        });

        btnListele.setText("Listele");
        btnListele.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnListeleActionPerformed(evt);
            }
        });

        btnGuncelle.setText("Güncelle");
        btnGuncelle.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuncelleActionPerformed(evt);
            }
        });

        btnSil.setText("Sil");
        btnSil.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSilActionPerformed(evt);
            }
        });

        txtEmailAra.addInputMethodListener(new java.awt.event.InputMethodListener() {
            public void caretPositionChanged(java.awt.event.InputMethodEvent evt) {
            }
            public void inputMethodTextChanged(java.awt.event.InputMethodEvent evt) {
                txtEmailAraİnputMethodTextChanged(evt);
            }
        });
        txtEmailAra.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtEmailAraActionPerformed(evt);
            }
        });

        txtSifre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtSifreActionPerformed(evt);
            }
        });

        jLabel1.setText("Email");

        jLabel2.setText("Ad Soyad");

        jLabel3.setText("Sifre");

        jLabel4.setText("Telefon No");

        jLabel5.setText("RolID");

        txtID.setEnabled(false);

        jLabel6.setText("ID");

        jLabel7.setText("Ara");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 440, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(btnSil, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnEkle, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnGuncelle, javax.swing.GroupLayout.DEFAULT_SIZE, 135, Short.MAX_VALUE)
                    .addComponent(btnListele, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel7)
                            .addComponent(txtEmailAra))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addComponent(jLabel6)
                        .addGap(65, 65, 65))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(txtID, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(4, 4, 4)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addComponent(txtAdSoyad, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3)
                    .addComponent(txtSifre, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4)
                    .addComponent(txtTelNo, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5)
                    .addComponent(txtRolID, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(145, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 232, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addComponent(btnEkle)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnSil)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnGuncelle)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnListele)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel7)
                        .addGap(5, 5, 5)
                        .addComponent(txtEmailAra, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 28, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel1)
                        .addComponent(jLabel2)
                        .addComponent(jLabel6)
                        .addComponent(jLabel3))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel4)
                        .addComponent(jLabel5)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtSifre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtTelNo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtRolID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtAdSoyad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void KullaniciTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_KullaniciTableMouseClicked
         
        int selectedRow = KullaniciTable.getSelectedRow();
        if (selectedRow != -1) {
            txtID.setText(KullaniciTable.getValueAt(selectedRow, 0).toString());
            txtAdSoyad.setText(KullaniciTable.getValueAt(selectedRow, 1).toString());      
            txtEmail.setText(KullaniciTable.getValueAt(selectedRow, 2).toString());   // 3: Email
            txtSifre.setText(KullaniciTable.getValueAt(selectedRow, 3).toString());// 4: Şifre (güvenli değil ama örnek)
            txtTelNo.setText(KullaniciTable.getValueAt(selectedRow, 4).toString());
            txtRolID.setText(KullaniciTable.getValueAt(selectedRow, 5).toString());
        }
    }//GEN-LAST:event_KullaniciTableMouseClicked

    private void txtSifreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSifreActionPerformed
        
    }//GEN-LAST:event_txtSifreActionPerformed

    private void btnListeleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnListeleActionPerformed
       KullaniciListele();
    }//GEN-LAST:event_btnListeleActionPerformed

    private void btnGuncelleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuncelleActionPerformed
        int selectedRow = KullaniciTable.getSelectedRow();
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(null, "Lütfen bir kullanıcı seçin!");
        return;
    }

    int kullaniciId = (int) KullaniciTable.getValueAt(selectedRow, 0); // ID sütunu

    Kullanici k = new Kullanici();
    k.setId(kullaniciId);
    k.setAd(txtAdSoyad.getText());
    k.setEmail(txtEmail.getText());
    k.setPhone(txtTelNo.getText());
    k.setPassword(txtSifre.getText());
    k.setRolID(Integer.valueOf(txtRolID.getText()));

    try {
        ky.Guncelle(k);
        JOptionPane.showMessageDialog(null, "Kullanıcı güncellendi.");
        KullaniciListele(); // tabloyu yenile
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(null, "Hata: " + ex.getMessage());
    }
    }//GEN-LAST:event_btnGuncelleActionPerformed

    
    private void formWindowActivated(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowActivated
        KullaniciListele();
    }//GEN-LAST:event_formWindowActivated

    private void btnEkleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEkleActionPerformed
       
        Kullanici k = new Kullanici();
        k.setAd(txtAdSoyad.getText());
        k.setEmail(txtEmail.getText());
        k.setPhone(txtTelNo.getText());
        k.setPassword(txtSifre.getText());
        k.setRolID(Integer.valueOf(txtRolID.getText()));
        try {
            ky.Ekle(k);
            JOptionPane.showMessageDialog(null, "Kullanıcı Eklendi.");
        } catch (Exception e) {
                    JOptionPane.showMessageDialog(null, "Hata "+e.getMessage());

        }
        
    }//GEN-LAST:event_btnEkleActionPerformed

    private void btnSilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSilActionPerformed
        int selectedRow = KullaniciTable.getSelectedRow();
         if (selectedRow == -1) {
        JOptionPane.showMessageDialog(null, "Lütfen bir kullanıcı seçin!");
        return;
        }
        int kullaniciId = (int) KullaniciTable.getValueAt(selectedRow, 0); // ID sütunu
        ky.Sil(kullaniciId);
    }//GEN-LAST:event_btnSilActionPerformed

    private void txtEmailAraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtEmailAraActionPerformed
         DefaultTableModel model = new DefaultTableModel();
         model.setColumnIdentifiers(new String[]{"ID", "Ad","Email","Password","Phone","RolID"}); // Kolon isimleri       
        
         try {
         List<Kullanici> kullanicilar = ky.ara(txtEmailAra.getText());
        for (Kullanici k : kullanicilar) {
            model.addRow(new Object[]{
                k.getId(),
                k.getAd(),
                k.getEmail(),
                k.getPassword(),
                k.getPhone(),
                k.getRolID()
            });
        }     
        KullaniciTable.setModel(model);
         }
         catch(Exception ex){}
    }//GEN-LAST:event_txtEmailAraActionPerformed

    private void txtEmailAraİnputMethodTextChanged(java.awt.event.InputMethodEvent evt) {//GEN-FIRST:event_txtEmailAraİnputMethodTextChanged
        
    }//GEN-LAST:event_txtEmailAraİnputMethodTextChanged

    public void KullaniciListele()
    {
        
    DefaultTableModel model = new DefaultTableModel();
    model.setColumnIdentifiers(new String[]{"ID", "Ad","Email","Password","Phone","RolID"}); // Kolon isimleri

    KullaniciYonetim ky = new KullaniciYonetim();
    try {
        List<Kullanici> kullanicilar = ky.Listele(); // Veritabanından kullanıcıları getir
        for (Kullanici k : kullanicilar) {
            model.addRow(new Object[]{
                k.getId(),
                k.getAd(),
                k.getEmail(),
                k.getPassword(),
                k.getPhone(),
                k.getRolID()
            });
            KullaniciTable.setModel(model);
        }
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Kullanıcılar listelenemedi: " + e.getMessage());
    }
    }
   
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new KullaniciYonetimForm().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable KullaniciTable;
    private javax.swing.JButton btnEkle;
    private javax.swing.JButton btnGuncelle;
    private javax.swing.JButton btnListele;
    private javax.swing.JButton btnSil;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField txtAdSoyad;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtEmailAra;
    private javax.swing.JTextField txtID;
    private javax.swing.JTextField txtRolID;
    private javax.swing.JTextField txtSifre;
    private javax.swing.JTextField txtTelNo;
    // End of variables declaration//GEN-END:variables
}
