package Class;

import java.sql.*;
import Class.*;
import Interface.IUrunYonetim;
import java.util.ArrayList;
import java.util.List;

public class UrunYonetim implements IUrunYonetim {

    public UrunYonetim() {
    }

    @Override
    public void Ekle(Urun urun) {
        String sql = "INSERT INTO Urun (Ad, Aciklama, Fiyat, KategoriID,SahipID) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = Baglanti.BaglantiKur(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, urun.getAd());
            stmt.setString(2, urun.getAciklama());
            stmt.setDouble(3, urun.getFiyat());
            stmt.setInt(4, urun.getKategori());
            stmt.setInt(5, urun.getSaticiID());
            stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void Sil(int ID) {
        String sql = "DELETE FROM Urun WHERE ID = ?";
        try (Connection conn = Baglanti.BaglantiKur(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, ID);
            stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void Guncelle(Urun urun) {
        String sql = "UPDATE Urun SET Ad = ?, Aciklama = ?, Fiyat = ?, KategoriID = ? WHERE ID = ?";
        try (Connection conn = Baglanti.BaglantiKur(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, urun.getAd());
            stmt.setString(2, urun.getAciklama());
            stmt.setDouble(3, urun.getFiyat());
            stmt.setInt(4, urun.getKategori());
            stmt.setInt(5, urun.getId());
            stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Urun> Listele() {
        List<Urun> urunler = new ArrayList<>();
        String sql = "SELECT * FROM Urun";
        try (Connection conn = Baglanti.BaglantiKur(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Urun u = new Urun();
                u.setId(rs.getInt("ID"));
                u.setAd(rs.getString("Ad"));
                u.setAciklama(rs.getString("Aciklama"));
                u.setFiyat(rs.getDouble("Fiyat"));
                u.setKategori(rs.getInt("KategoriID"));
                u.setSaticiID(rs.getInt("SahipID"));
                urunler.add(u);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return urunler;
    }

    public List<Urun> Listele(int SahipID) {
        List<Urun> urunler = new ArrayList<>();
        String query = "SELECT * FROM Urun Where SahipID = ?";
        try (Connection conn = Baglanti.BaglantiKur(); PreparedStatement stmt = conn.prepareStatement(query);) {
            stmt.setInt(1, SahipID);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Urun u = new Urun();
                u.setId(rs.getInt("ID"));
                u.setAd(rs.getString("Ad"));
                u.setAciklama(rs.getString("Aciklama"));
                u.setFiyat(rs.getDouble("Fiyat"));
                u.setKategori(rs.getInt("KategoriID"));
                u.setSaticiID(rs.getInt("SahipID"));

                urunler.add(u);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return urunler;
    }

    @Override
    public List<Urun> ara(String kelime) {
        List<Urun> urunler = new ArrayList<>();
        String sql = "SELECT * FROM Urun Where Ad like ?";
        try (Connection conn = Baglanti.BaglantiKur(); PreparedStatement pst = conn.prepareStatement(sql);) {
            pst.setString(1, "%" + kelime + "%");
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                Urun u = new Urun();
                u.setId(rs.getInt("ID"));
                u.setAd(rs.getString("Ad"));
                u.setAciklama(rs.getString("Aciklama"));
                u.setFiyat(rs.getDouble("Fiyat"));
                u.setKategori(rs.getInt("KategoriID"));
                u.setSaticiID(rs.getInt("SahipID"));
                urunler.add(u);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return urunler;
    }

    @Override
    public String KategoriAdGetir(int KategoriID) {
        String Ad = "";
        String query = "SELECT Ad FROM Kategori WHERE ID = ?";
        try (Connection conn = Baglanti.BaglantiKur(); PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, KategoriID);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Ad = (rs.getString("Ad"));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return Ad;
    }
}
