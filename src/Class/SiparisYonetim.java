package Class;

import com.mysql.cj.jdbc.PreparedStatementWrapper;
import java.security.Timestamp;
import java.util.*;
import java.sql.*;


public class SiparisYonetim implements Interface.ISiparisYonetim {
    
    @Override
    public List<Siparis> MusteriSiparisleri(int KullaniciID) {
        List<Siparis> liste = new ArrayList<>();
        String sql = "SELECT " +
            "us.ID AS UrunSiparisID, " +
            "s.ID AS SiparisID, " +
            "u.Ad AS UrunAdi, " +
            "us.Fiyat, " +
            "s.Durum, " +
            "s.SiparisTarihi, " +
            "k.Ad AS SaticiAdi, " +
            "CONCAT_WS(' ', ad.Sehir, ad.Ilce, ad.Sokak, ad.Ulke) AS TamAdres, " +
               "ad.ID AS AdresID " +
            "FROM UrunSiparis us " +
            "JOIN Siparis s ON us.ID = s.urunsiparisID " +
            "JOIN Urun u ON us.UrunID = u.ID " +
            "JOIN Kullanici k ON u.SahipID = k.ID " +
            "LEFT JOIN Adres ad ON ad.ID = s.AdresID " +
            "WHERE us.KullaniciID = ? " +
            "ORDER BY s.SiparisTarihi DESC";
                     
                     

        try (Connection conn = Baglanti.BaglantiKur();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, KullaniciID);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Siparis siparis = new Siparis(
                    rs.getInt("SiparisID"),
                    rs.getTimestamp("SiparisTarihi").toLocalDateTime(),
                    rs.getString("Durum"),
                    rs.getString("SaticiAdi"),
                    rs.getString("UrunAdi"),
                    rs.getInt("Fiyat"),
                    rs.getInt("AdresID")
                    
                );
                liste.add(siparis);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return liste;
    }
    
    @Override
    public void Ekle(Siparis siparis) {
        String sql = "INSERT INTO Siparis (UrunSiparisID, SaticiID, Durum) VALUES (?, ?, ?)";
        try (Connection conn = Baglanti.BaglantiKur();
             PreparedStatement stmt = conn.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setInt(1, siparis.getUrunSiparisID());
            stmt.setInt(2, siparis.getSaticiID());
            stmt.setString(3, siparis.getDurum());
            stmt.executeUpdate();
            
            ResultSet rs = stmt.getGeneratedKeys();
           
            if (rs.next()) {
           siparis.setId(rs.getInt(1));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void Sil(int id) {
        String sql = "DELETE FROM Siparis WHERE ID = ?";
        try (Connection conn = Baglanti.BaglantiKur();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public void Guncelle(Siparis siparis) {
        String sql = "UPDATE Siparis SET Durum = ? WHERE ID = ?";
        try (Connection conn = Baglanti.BaglantiKur();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, siparis.getDurum());
            stmt.setInt(2, siparis.getId());

            stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Siparis> Listele() {
        List<Siparis> liste = new ArrayList<>();
        String sql = "SELECT * FROM Siparis";

        try (Connection conn = Baglanti.BaglantiKur();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Siparis siparis = new Siparis(
                    rs.getInt("ID"),
                    rs.getInt("UrunSiparisID"),
                    rs.getInt("SaticiID"),
                    rs.getTimestamp("SiparisTarihi").toLocalDateTime(),
                    rs.getString("Durum"),
                    rs.getInt("AdresID")
                );
                liste.add(siparis);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return liste;
    }

    @Override
    public List ara(String kelime) {
       List<Siparis> liste = new ArrayList<>();
        String sql = "SELECT * FROM Siparis Where Durum Like ?";

        try (Connection conn = Baglanti.BaglantiKur();
             PreparedStatement ps = conn.prepareStatement(sql);) {
            ps.setString(1,"%"+kelime+"%");
            
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Siparis siparis = new Siparis(
                    rs.getInt("ID"),
                    rs.getInt("UrunSiparisID"),
                    rs.getInt("SaticiID"),
                    rs.getTimestamp("SiparisTarihi").toLocalDateTime(),
                    rs.getString("Durum"),
                    rs.getInt("AdresID")
                );
                liste.add(siparis);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return liste;
    }

  public List<Siparis> GelenSiparisler(int saticiId) {
    List<Siparis> liste = new ArrayList<>();
    String query = "SELECT " +
            "us.ID AS UrunSiparisID, " +
            "s.ID AS SiparisID, " +
            "u.Ad AS UrunAdi, " +
            "us.Fiyat, " +
            "s.Durum, " +
            "s.SiparisTarihi, " +
            "k.Ad AS AliciAdi, " +
            "CONCAT_WS(' ', ad.Sehir, ad.Ilce, ad.Sokak, ad.Ulke) AS TamAdres, " +
            "ad.ID AS AdresID " +
            "FROM UrunSiparis us " +
            "JOIN Siparis s ON us.ID = s.urunsiparisID " +
            "JOIN Urun u ON us.UrunID = u.ID " +
            "JOIN Kullanici k ON us.KullaniciID= k.ID " +
            "LEFT JOIN Adres ad ON ad.ID = s.AdresID " +
            "WHERE s.SaticiID = ? " +
            "ORDER BY s.SiparisTarihi DESC";
    try (Connection conn = Baglanti.BaglantiKur();
         PreparedStatement ps = conn.prepareStatement(query)) {
        ps.setInt(1, saticiId);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            Siparis sd = new Siparis();
            sd.setId(rs.getInt("SiparisID"));
            sd.setUrunSiparisID(rs.getInt("UrunSiparisID"));
            sd.setUrunAdi(rs.getString("UrunAdi"));
            sd.setSiparisTarihi(rs.getTimestamp("SiparisTarihi").toLocalDateTime());
            sd.setDurum(rs.getString("Durum"));
            sd.setMusteriAd(rs.getString("AliciAdi"));
            sd.setAdresID(rs.getInt("AdresID"));
            sd.setAdres(rs.getString("TamAdres"));
            liste.add(sd);
        }
    } 
    catch (SQLException e)
    {
        e.printStackTrace();
    }
    return liste;
}  

}
