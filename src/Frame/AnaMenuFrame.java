package Frame;
import Class.UrunYonetim;
import java.sql.*;
import Class.*;
import com.mysql.cj.protocol.Message;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDateTime;
import java.util.*;
import javax.swing.*;


public class AnaMenuFrame extends javax.swing.JFrame {
    Siparis siparis = new Siparis();
    private int UrunSiparisID = 0;
    private int SaticiId = 0;
    
    public AnaMenuFrame() {
        initComponents();
        if (KullaniciOturum.getRolID() == 3) {
             SaticiAnaSayfa();
             btnSiparislerim.setVisible(false);
             
        }
        if (KullaniciOturum.getRolID() == 2) {
            MusteriAnaSayfa();
            btnAnaMenu.setText("Ana Menü");
            btnSiparislerim.setVisible(true);
            btnUrunEkle.setVisible(false);
            BtnUrunlerim.setVisible(false);
            btnProfilDuzenle.setVisible(true);
       }
    }

    
  
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelSekmeButton = new javax.swing.JPanel();
        btnAnaMenu = new javax.swing.JButton();
        btnSiparislerim = new javax.swing.JButton();
        btnOturumKapat = new javax.swing.JButton();
        btnCikis = new javax.swing.JButton();
        btnProfilDuzenle = new javax.swing.JButton();
        btnUrunEkle = new javax.swing.JButton();
        BtnUrunlerim = new javax.swing.JButton();
        PanelMainContent = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        btnAnaMenu.setText("Ana Menü");
        btnAnaMenu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAnaMenuActionPerformed(evt);
            }
        });

        btnSiparislerim.setText("Siparişlerim");
        btnSiparislerim.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSiparislerimActionPerformed(evt);
            }
        });

        btnOturumKapat.setText("Oturumu Kapat");
        btnOturumKapat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnOturumKapatActionPerformed(evt);
            }
        });

        btnCikis.setText("Çıkış");
        btnCikis.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCikisActionPerformed(evt);
            }
        });

        btnProfilDuzenle.setText("Profil Düzenle");
        btnProfilDuzenle.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnProfilDuzenleActionPerformed(evt);
            }
        });

        btnUrunEkle.setText("Ürün Ekle");
        btnUrunEkle.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUrunEkleActionPerformed(evt);
            }
        });

        BtnUrunlerim.setText("Ürünlerim");
        BtnUrunlerim.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnUrunlerimActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelSekmeButtonLayout = new javax.swing.GroupLayout(panelSekmeButton);
        panelSekmeButton.setLayout(panelSekmeButtonLayout);
        panelSekmeButtonLayout.setHorizontalGroup(
            panelSekmeButtonLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelSekmeButtonLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelSekmeButtonLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnSiparislerim, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnAnaMenu, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnOturumKapat, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnCikis, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(panelSekmeButtonLayout.createSequentialGroup()
                        .addComponent(btnUrunEkle, javax.swing.GroupLayout.PREFERRED_SIZE, 151, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(btnProfilDuzenle, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(BtnUrunlerim, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        panelSekmeButtonLayout.setVerticalGroup(
            panelSekmeButtonLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelSekmeButtonLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnAnaMenu, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnSiparislerim, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnUrunEkle, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(BtnUrunlerim, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 30, Short.MAX_VALUE)
                .addComponent(btnProfilDuzenle, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnOturumKapat, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnCikis, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        PanelMainContent.setLayout(null);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(panelSekmeButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(PanelMainContent, javax.swing.GroupLayout.DEFAULT_SIZE, 525, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(PanelMainContent, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addContainerGap())
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(panelSekmeButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(25, 25, 25))))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnUrunEkleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUrunEkleActionPerformed
        UrunOlustur urunolustur = new UrunOlustur();
        urunolustur.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        urunolustur.setVisible(true);
    }//GEN-LAST:event_btnUrunEkleActionPerformed

    private void btnSiparislerimActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSiparislerimActionPerformed
        SiparislerFrame sf = new SiparislerFrame();
        sf.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        sf.setVisible(true);
    }//GEN-LAST:event_btnSiparislerimActionPerformed

    private void btnAnaMenuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAnaMenuActionPerformed
        this.revalidate();
        this.repaint();
    }//GEN-LAST:event_btnAnaMenuActionPerformed

    private void btnProfilDuzenleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProfilDuzenleActionPerformed
        KullaniciDuzenleFrame kdf = new KullaniciDuzenleFrame();
        kdf.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        kdf.setVisible(true);
    }//GEN-LAST:event_btnProfilDuzenleActionPerformed

    private void BtnUrunlerimActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnUrunlerimActionPerformed
        UrunlerimFrame uf = new UrunlerimFrame();
        uf.setVisible(true);
    }//GEN-LAST:event_BtnUrunlerimActionPerformed

    private void btnCikisActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCikisActionPerformed
        System.exit(0);
    }//GEN-LAST:event_btnCikisActionPerformed

    private void btnOturumKapatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnOturumKapatActionPerformed
        KullaniciOturum.OturumSonlandir();
        this.setVisible(false);
        GirisFrame giris = new GirisFrame();
        giris.setVisible(true);
    }//GEN-LAST:event_btnOturumKapatActionPerformed

    UrunYonetim uy = new UrunYonetim();
    
    private void SaticiAnaSayfa()
    {
    PanelMainContent.removeAll();
    PanelMainContent.setLayout(new GridLayout(0, 1, 10, 10));  // Tek sütun, arada boşluk
    SiparisYonetim sy = new SiparisYonetim();
    int saticiId = KullaniciOturum.getKullaniciID();  // Giriş yapan satıcının ID'si
    java.util.List<Siparis> siparisler = sy.GelenSiparisler(saticiId);
    
    for (Siparis item : siparisler) {
    JPanel card = new JPanel(new BorderLayout());
    card.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
    card.setPreferredSize(new Dimension(400, 150));  // İsteğe bağlı
    
    // Üst: Sipariş ID ve Tarih
    JLabel lblSiparisBilgi = new JLabel(
        "Sipariş ID: " + item.getId()+ " | Tarih: " + item.getSiparisTarihi()
    );
    lblSiparisBilgi.setFont(new Font("Arial", Font.BOLD, 14));
    
    
    // Orta: Sipariş Durumu ve Müşteri Bilgileri
    JTextArea txtDetaylar = new JTextArea(
        "Durum: " + item.getDurum() + "\n" +
        "Müşteri: " + item.getMusteriAd()
    );
    txtDetaylar.setEditable(false);
    txtDetaylar.setBackground(card.getBackground());
    txtDetaylar.setFont(new Font("Arial", Font.PLAIN, 13));
    
    // Alt: Buton (Örneğin durum güncelleme için)
    JButton btnDurumGuncelle = new JButton("Durum Güncelle");
    btnDurumGuncelle.addActionListener(e -> {
        // Örnek olarak durum güncelleme dialogu açılabilir
        String yeniDurum = JOptionPane.showInputDialog(card, "Yeni durumu giriniz:", item.getDurum());
        if (yeniDurum != null && !yeniDurum.trim().isEmpty()) {
            try
            {
                sy.Guncelle(item);
                JOptionPane.showMessageDialog(card,"Başarıyla güncellendi");
                txtDetaylar.setText(
                    "Durum: " + yeniDurum.trim() + "\n" +
                    "Müşteri: " + item.getMusteriAd()
                );
            }
            catch(Exception ex)
            {
                JOptionPane.showMessageDialog(card,"Güncellenemedi");
            }
        }
    });
    
    card.add(lblSiparisBilgi, BorderLayout.NORTH);
    card.add(txtDetaylar, BorderLayout.CENTER);
    card.add(btnDurumGuncelle, BorderLayout.SOUTH);
    
    PanelMainContent.add(card);
}

    PanelMainContent.revalidate();
    PanelMainContent.repaint();
    }
    
    private void MusteriAnaSayfa() {
    // PanelMainContent'i temizle
    PanelMainContent.removeAll();
    PanelMainContent.setLayout(new GridLayout(0, 2, 10, 10)); // 2 sütun, dinamik satır sayısı

    java.util.List<Urun> urunList = uy.Listele();
    // Ürün listesini veritabanından al

    // Kontrol amaçlı yazdıralım
    System.out.println("Toplam ürün: " + urunList.size());

        for (Urun urun : urunList) {
            JPanel card = new JPanel(new BorderLayout());
            card.setBorder(BorderFactory.createLineBorder(Color.GRAY));
            card.setPreferredSize(new Dimension(200, 200));

            JLabel lblAd = new JLabel(urun.getAd(), SwingConstants.CENTER);
            lblAd.setFont(new Font("Arial", Font.BOLD, 16));

            JLabel lblFiyat = new JLabel(urun.getFiyat() + " TL", SwingConstants.CENTER);
            lblFiyat.setFont(new Font("Arial", Font.PLAIN, 14));

            JTextArea txtAciklama = new JTextArea(urun.getAciklama());
            txtAciklama.setLineWrap(true);
            txtAciklama.setWrapStyleWord(true);
            txtAciklama.setEditable(false);

            JButton btnSatinAl = new JButton("Satın Al");
            btnSatinAl.addActionListener(e -> {
                SaticiId = GetIdByUrun(urun.getId());
                odemeDialog(urun);
            });
            card.add(lblAd, BorderLayout.NORTH);
            card.add(new JScrollPane(txtAciklama), BorderLayout.CENTER);

            JPanel altPanel = new JPanel(new BorderLayout());
            altPanel.add(lblFiyat, BorderLayout.NORTH);
            altPanel.add(btnSatinAl, BorderLayout.SOUTH);

            card.add(altPanel, BorderLayout.SOUTH);

            PanelMainContent.add(card);
        }

        // Paneli yeniden çiz
        PanelMainContent.revalidate();
        PanelMainContent.repaint();
    }
    
    public void odemeDialog(Urun urun) {

 // 🏠 Adres Bilgisi Al
    String adres = JOptionPane.showInputDialog(null, "Teslimat Adresi (Şehir, İlçe, Ülke, Sokak):", "Adres Bilgisi", JOptionPane.PLAIN_MESSAGE);
    if (adres == null || adres.trim().isEmpty()) {
        JOptionPane.showMessageDialog(null, "Adres bilgisi boş olamaz!");
        return;
    }

    try {
        // 📦 Adres Nesnesi Oluştur
        String[] parcalar = adres.split(",");
        if (parcalar.length < 4) {
            JOptionPane.showMessageDialog(null, "Adres bilgisi eksik. Lütfen 'Şehir , İlçe, Ülke, Sokak' şeklinde giriniz.");
            return;
        }

    String mesaj = "Ürün: " + urun.getAd() + "\nFiyat: " + urun.getFiyat() + " TL\n\n" +
                   "Lütfen ödeme bilgilerinizi giriniz.";

    String kartNo = JOptionPane.showInputDialog(null, mesaj + "\n\nKart Numarası:", "Ödeme", JOptionPane.PLAIN_MESSAGE);
    if (kartNo == null || kartNo.trim().isEmpty()) {
        JOptionPane.showMessageDialog(null, "Kart numarası boş olamaz!");
        return;
    }

    String sonKullanma = JOptionPane.showInputDialog(null, "Son Kullanma Tarihi (AA/YY):", "Ödeme", JOptionPane.PLAIN_MESSAGE);
    if (sonKullanma == null || sonKullanma.trim().isEmpty()) {
        JOptionPane.showMessageDialog(null, "Son kullanma tarihi boş olamaz!");
        return;
    }

    String cvv = JOptionPane.showInputDialog(null, "CVV:", "Ödeme", JOptionPane.PLAIN_MESSAGE);
    if (cvv == null || cvv.trim().isEmpty()) {
        JOptionPane.showMessageDialog(null, "CVV boş olamaz!");
        return;
    }

   

        Adres yeniAdres = new Adres();
        yeniAdres.setSehir(parcalar[0].trim());
        yeniAdres.setIlce(parcalar[1].trim());
        yeniAdres.setUlke(parcalar[2].trim());
        yeniAdres.setSokak(parcalar[3].trim());
        yeniAdres.setKullaniciId(KullaniciOturum.getKullaniciID());

        // Veritabanına Adres Ekle
        AdresYonetim ay = new AdresYonetim();
        int adresId = ay.EkleVeIdDondur(yeniAdres);

        //Satın Alma
        satinAl(KullaniciOturum.getKullaniciID(), urun.getId(), urun.getFiyat(),adresId);
        JOptionPane.showMessageDialog(null, urun.getAd() + " için " + urun.getFiyat() + " TL ödendi. Teşekkürler!");
    } catch (Exception ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(null, "Ödeme sırasında hata oluştu.");
    }
}
    
    
    public void satinAl(int kullaniciId, int urunId, double fiyat, int adresId) throws SQLException {
    Connection conn = null;
    PreparedStatement psUrunSiparis = null;
    PreparedStatement psOdeme = null;

    try {
        conn = Baglanti.BaglantiKur();

        // 1. UrunSiparis tablosuna ekle
        String sqlUrunSiparis = "INSERT INTO UrunSiparis (KullaniciID, UrunID, Fiyat) VALUES (?, ?, ?)";
        psUrunSiparis = conn.prepareStatement(sqlUrunSiparis, Statement.RETURN_GENERATED_KEYS);
        psUrunSiparis.setInt(1, kullaniciId);
        psUrunSiparis.setInt(2, urunId);
        psUrunSiparis.setDouble(3, fiyat);
        psUrunSiparis.executeUpdate();

        ResultSet rsUrunSiparis = psUrunSiparis.getGeneratedKeys();
        int urunSiparisId = 0;
        if (rsUrunSiparis.next()) {
            urunSiparisId = rsUrunSiparis.getInt(1);
        }

        // 2. Sipariş oluştur
        Siparis siparis = new Siparis();    
        siparis.setUrunSiparisID(urunSiparisId);
        siparis.setDurum("Hazırlanıyor");
        siparis.setSiparisTarihi(LocalDateTime.now());
        siparis.setSaticiID(SaticiId); // Bu değişkeni yukarıda tanımlı tutman gerek
        siparis.setAdresID(adresId);

        SiparisYonetim sy = new SiparisYonetim();
        sy.Ekle(siparis);

        // 3. Ödeme tablosuna kayıt
        String sqlOdeme = "INSERT INTO Odeme (SiparisID, Miktar, OdemeYontemi, OdemeTarihi) VALUES (?, ?, ?, ?)";
        psOdeme = conn.prepareStatement(sqlOdeme);
        psOdeme.setInt(1, siparis.getId());
        psOdeme.setDouble(2, fiyat);
        psOdeme.setString(3, "Kredi Kartı");
        psOdeme.setTimestamp(4, Timestamp.valueOf(LocalDateTime.now()));
        psOdeme.executeUpdate();

        System.out.println("Satın alma işlemi tamamlandı.");
    } finally {
        if (psUrunSiparis != null) psUrunSiparis.close();
        if (psOdeme != null) psOdeme.close();
        if (conn != null) conn.close();
    }
}
    
    public void UrunsiparisEkle(int UrunID,double Fiyat)
    {
    String query = "Insert into urunsiparis(KullaniciID,UrunID,Fiyat) Values (? ,? ,? )";
    try(Connection conn = Baglanti.BaglantiKur())
    {
        PreparedStatement stmt = conn.prepareStatement(query,Statement.RETURN_GENERATED_KEYS);
        stmt.setInt(1,KullaniciOturum.getKullaniciID());
        stmt.setInt(2,UrunID);
        stmt.setDouble(3,Fiyat);
        stmt.executeUpdate();
        
        ResultSet rs = stmt.getGeneratedKeys();
        if (rs.next()) {
            UrunSiparisID = rs.getInt(1);
        }
    }
    catch(Exception ex)
    {
       JOptionPane.showMessageDialog(PanelMainContent, "Tabloya Eklenemedi");
    }
    }
    
    
    private int GetIdByUrun(int urunId)
    {
    int saticiId = -1;
    String query = "SELECT SahipID FROM Urun WHERE ID = ?";
    
    try (Connection conn = Baglanti.BaglantiKur();
         PreparedStatement stmt = conn.prepareStatement(query)) {
         
        stmt.setInt(1, urunId);
        try (ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) {
                saticiId = rs.getInt("SahipID");
            }
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    
    return saticiId;
    }

    public static void main(String args[]) {
       
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
            new AnaMenuFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BtnUrunlerim;
    private javax.swing.JPanel PanelMainContent;
    private javax.swing.JButton btnAnaMenu;
    private javax.swing.JButton btnCikis;
    private javax.swing.JButton btnOturumKapat;
    private javax.swing.JButton btnProfilDuzenle;
    private javax.swing.JButton btnSiparislerim;
    private javax.swing.JButton btnUrunEkle;
    private javax.swing.JPanel panelSekmeButton;
    // End of variables declaration//GEN-END:variables
}
