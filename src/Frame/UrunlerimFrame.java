package Frame;


import Class.*;
import Frame.UrunOlustur.KategoriItem;
import java.awt.*;
import java.sql.*;
import java.util.ArrayList;
import javax.swing.*;

public class UrunlerimFrame extends javax.swing.JFrame {

    private JPanel panelUrunler;
    UrunYonetim uy = new UrunYonetim();
 
    public UrunlerimFrame() {
        initComponents();
        setTitle("Ürünlerim");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        panelUrunler = new JPanel();
        panelUrunler.setLayout(new BoxLayout(panelUrunler, BoxLayout.Y_AXIS)); // Dikey kartlar
        JScrollPane scrollPane = new JScrollPane(panelUrunler);

        add(scrollPane, BorderLayout.CENTER);
        urunleriYukle();
        
    }
    
    
    public void urunuDuzenle(Urun urun) {
    JTextField txtAd = new JTextField(urun.getAd());
    JTextField txtFiyat = new JTextField(String.valueOf(urun.getFiyat()));
    JTextArea txtAciklama = new JTextArea(urun.getAciklama(), 3, 20);
    JComboBox<KategoriItem> cmbKategori = new JComboBox<>();
    

    // Kategori verilerini doldur
    try (Connection conn = Baglanti.BaglantiKur();
         Statement stmt = conn.createStatement();
         ResultSet rs = stmt.executeQuery("SELECT * FROM Kategori")) {
        while (rs.next()) {
            KategoriItem item = new UrunOlustur().new KategoriItem(rs.getInt("ID"), rs.getString("Ad"));
            cmbKategori.addItem(item);
            if (item.getId() == urun.getKategori()) {
                cmbKategori.setSelectedItem(item);
            }
        }
    } catch (Exception ex) {
        ex.printStackTrace();
    }

    JPanel panel = new JPanel(new GridLayout(0, 1));
    panel.add(new JLabel("Ad:"));
    panel.add(txtAd);
    panel.add(new JLabel("Fiyat:"));
    panel.add(txtFiyat);
    panel.add(new JLabel("Açıklama:"));
    panel.add(new JScrollPane(txtAciklama));
    panel.add(new JLabel("Kategori:"));
    panel.add(cmbKategori);

    int result = JOptionPane.showConfirmDialog(null, panel, "Ürünü Düzenle", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

    if (result == JOptionPane.OK_OPTION) {
        try {
            urun.setAd(txtAd.getText());
            urun.setFiyat(Double.parseDouble(txtFiyat.getText()));
            urun.setAciklama(txtAciklama.getText());
            KategoriItem secilen = (KategoriItem) cmbKategori.getSelectedItem();
            urun.setKategori(secilen.getId());

            new UrunYonetim().Guncelle(urun);
            JOptionPane.showMessageDialog(null, "Ürün güncellendi!");
            panelUrunler.removeAll();
            panelUrunler.revalidate();
            panelUrunler.repaint();
            urunleriYukle();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Hata: " + e.getMessage());
        }
    }
}

   private void urunleriYukle() {
        try  {
            
            java.util.List<Urun> urun = uy.Listele(KullaniciOturum.getKullaniciID());
            

            for (Urun item : urun) {
                UrunYonetim uy = new UrunYonetim();
                JPanel kart = new JPanel(new GridLayout(1, 5, 1, 1));
                kart.setBorder(BorderFactory.createLineBorder(Color.GRAY));
                kart.setMaximumSize(new Dimension(600,50));

                JLabel lblAd = new JLabel(item.getAd());
                JLabel lblFiyat = new JLabel(item.getFiyat() + "₺");
                JLabel lblKategori = new JLabel("Kategorisi: " + uy.KategoriAdGetir(item.getKategori()));
                lblKategori.setToolTipText(lblKategori.getText());
                JButton btnDuzenle = new JButton("Düzenle");
                JButton btnSil = new JButton("Sil");

                int urunId = item.getId();
                
                btnDuzenle.addActionListener(e ->urunuDuzenle(item));

                btnSil.addActionListener(e -> {
                    try{
                    uy.Sil(urunId);
                    panelUrunler.remove(kart);
                    panelUrunler.revalidate();
                    panelUrunler.repaint();
                    }
                    catch(Exception ex)
                    {
                    }
                    
                });
                

                kart.add(lblAd);
                kart.add(lblFiyat);
                kart.add(lblKategori);
                kart.add(btnDuzenle);
                kart.add(btnSil);

                panelUrunler.add(kart);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 442, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    
    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new UrunlerimFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
