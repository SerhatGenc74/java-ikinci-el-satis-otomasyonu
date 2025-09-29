package Frame;
import Class.*;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
public class SiparislerFrame extends javax.swing.JFrame {

    
    private JPanel panelSiparisler;
    public SiparislerFrame() {
        initComponents();
        
        setTitle("Siparişlerim");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        panelSiparisler = new JPanel();
        panelSiparisler.setLayout(new BoxLayout(panelSiparisler, BoxLayout.Y_AXIS)); // Dikey kartlar
        JScrollPane scrollPane = new JScrollPane(panelSiparisler);

        add(scrollPane, BorderLayout.CENTER);
        SiparisGoster();
    }

   
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 404, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    
    SiparisYonetim sy = new SiparisYonetim();
  private void SiparisGoster() {
    panelSiparisler.removeAll();
    java.util.List<Siparis> siparisler = sy.MusteriSiparisleri(KullaniciOturum.getKullaniciID());

    AdresYonetim adresYonetim = new AdresYonetim(); // Adres verilerini çekmek için

    for (Siparis s : siparisler) {
        JPanel Kart = new JPanel(null); // null layout
        Kart.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        Kart.setPreferredSize(new Dimension(450, 140));

        JLabel lblSiparisID = new JLabel("Sipariş ID: " + s.getId());
        lblSiparisID.setBounds(10, 10, 200, 20);
        Kart.add(lblSiparisID);

        JLabel lblUrunAdi = new JLabel("Ürün: " + s.getUrunAdi());
        lblUrunAdi.setBounds(10, 35, 300, 20);
        Kart.add(lblUrunAdi);

        JLabel lblFiyat = new JLabel("Fiyat: " + s.getFiyat() + " TL");
        lblFiyat.setBounds(10, 60, 150, 20);
        Kart.add(lblFiyat);

        JLabel lblDurum = new JLabel("Durum: " + s.getDurum());
        lblDurum.setBounds(10, 85, 150, 20);
        Kart.add(lblDurum);

        JLabel lblTarih = new JLabel("Tarih: " + s.getSiparisTarihi().toString());
        lblTarih.setBounds(220, 10, 200, 20);
        Kart.add(lblTarih);

        JLabel lblSatici = new JLabel("Satıcı: " + s.getSaticiAd());
        lblSatici.setBounds(220, 35, 200, 20);
        Kart.add(lblSatici);

        // Adres bilgisi etiketi
        try {
            Adres adres = adresYonetim.AdresGetir(s.getAdresID());
            if (adres != null) {
                String tamAdres = adres.getSehir()+ "/" + adres.getIlce() + ", " +
                                  adres.getUlke()+  " " + adres.getSokak();
                JLabel lblAdres = new JLabel("Adres: " + tamAdres);
                lblAdres.setBounds(220, 60, 400, 20);
                Kart.add(lblAdres);
            }
        } catch (Exception ex) {
            System.out.println("Adres bilgisi alınamadı: " + ex.getMessage());
        }

        JButton btnIptal = new JButton("İptal");
        btnIptal.setBounds(220, 85, 80, 25);
        Kart.add(btnIptal);

        btnIptal.addActionListener(e -> {
            try {
                sy.Sil(s.getId());
                JOptionPane.showMessageDialog(null, "Sipariş iptal edildi.");
                SiparisGoster();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Sipariş iptal edilemedi.");
            }
        });
        
        
         // Adres Güncelle butonu
        JButton btnAdresGuncelle = new JButton("Adres Güncelle");
        btnAdresGuncelle.setBounds(310, 85, 140, 25);
        Kart.add(btnAdresGuncelle);

       btnAdresGuncelle.addActionListener(e -> {
        try {
        String Sehir = JOptionPane.showInputDialog("Yeni İl:");
        String ilce = JOptionPane.showInputDialog("Yeni İlçe:");
        String Ulke = JOptionPane.showInputDialog("Yeni Ülke:");
        String sokak = JOptionPane.showInputDialog("Yeni Sokak:");

        if (Sehir == null || ilce == null || Ulke == null || sokak == null ||
            Sehir.trim().isEmpty() || ilce.trim().isEmpty() || Ulke.trim().isEmpty() || sokak.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Adres bilgileri eksik!");
            return;
        }

        Adres guncellenmisAdres = new Adres();
        guncellenmisAdres.setId(s.getAdresID()); // mevcut adresin ID’si
        guncellenmisAdres.setSehir(Sehir);
        guncellenmisAdres.setIlce(ilce);
        guncellenmisAdres.setUlke(Ulke);
        guncellenmisAdres.setSokak(sokak);

        adresYonetim.Guncelle(guncellenmisAdres);

        JOptionPane.showMessageDialog(null, "Adres başarıyla güncellendi.");
        SiparisGoster(); // Güncel adresi göster

    } catch (Exception ex) {
        JOptionPane.showMessageDialog(null, "Adres güncellenemedi.");
    }
});


        panelSiparisler.add(Kart);
    }

    panelSiparisler.revalidate();
    panelSiparisler.repaint();
}
    
    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(() -> {
            new SiparislerFrame().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
