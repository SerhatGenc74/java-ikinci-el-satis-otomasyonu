package Class;
import java.sql.*;
import Class.*;
import Interface.ICrud;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
public class AdresYonetim implements ICrud<Adres>{
    
    
    public int EkleVeIdDondur(Adres adres) throws SQLException {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        int adresId = -1;

        try {
            conn = Baglanti.BaglantiKur();

            String sql = "INSERT INTO Adres (KullaniciID, Sehir, Ilce, Ulke, Sokak) VALUES (?, ?, ?, ?, ?)";
            ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, adres.getKullaniciId());
            ps.setString(2, adres.getSehir());
            ps.setString(3, adres.getIlce());
            ps.setString(4, adres.getUlke());
            ps.setString(5, adres.getSokak());

            ps.executeUpdate();
            rs = ps.getGeneratedKeys();

            if (rs.next()) {
                adresId = rs.getInt(1);
            }

        } finally {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
            if (conn != null) conn.close();
        }

        return adresId;
    }

    public Adres AdresGetir(int adresId) throws SQLException {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        Adres adres = null;

        try {
            conn = Baglanti.BaglantiKur();

            String sql = "SELECT * FROM Adres WHERE ID = ?";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, adresId);
            rs = ps.executeQuery();

            if (rs.next()) {
                adres = new Adres();
                adres.setId(rs.getInt("ID"));
                adres.setKullaniciId(rs.getInt("KullaniciID"));
                adres.setSehir(rs.getString("Sehir"));
                adres.setIlce(rs.getString("Ilce"));
                adres.setUlke(rs.getString("Ulke"));
                adres.setSokak(rs.getString("Sokak"));
            }

        } finally {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
            if (conn != null) conn.close();
        }

        return adres;
    }
    public void Guncelle(Adres adres)
    {
        try(Connection conn = Baglanti.BaglantiKur();){
        String sql = "UPDATE Adres SET Sehir = ?, Ilce = ?, Ulke = ?, Sokak = ? WHERE ID = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, adres.getSehir());
            ps.setString(2, adres.getIlce());
            ps.setString(3, adres.getUlke());
            ps.setString(4, adres.getSokak());
            ps.setInt(5, adres.getId());
            ps.executeUpdate();
            ps.close();
            conn.close();
        }
        catch(Exception ex)
        {
        
        }
        
    
    }

    @Override
    public void Ekle(Adres adres)  {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        int adresId = -1;

        try {
            conn = Baglanti.BaglantiKur();

            String sql = "INSERT INTO Adres (KullaniciID, Sehir, Ilce, Ulke, Sokak) VALUES (?, ?, ?, ?, ?)";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, adres.getKullaniciId());
            ps.setString(2, adres.getSehir());
            ps.setString(3, adres.getIlce());
            ps.setString(4, adres.getUlke());
            ps.setString(5, adres.getSokak());

            ps.executeUpdate();
            rs = ps.getGeneratedKeys();

            if (rs.next()) {
                adresId = rs.getInt(1);
            }

        }
        catch(Exception ex)
        {
        
        }
        finally {
            try{if (rs != null) rs.close();
            if (ps != null) ps.close();
            if (conn != null) conn.close();}
            catch(Exception ex){}
            
        }
    }

    @Override
    public void Sil(int ID)  {
        String sql = "DELETE FROM Adres WHERE ID = ?";
        try (Connection conn = Baglanti.BaglantiKur();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, ID);
            stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Adres> Listele() {
        List<Adres> Adresler = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
    
        try {
        conn = Baglanti.BaglantiKur();
        String sql = "SELECT ID,KullaniciID,Sehir,Ilce,Ulke,Sokak FROM Adres"; // veya gerekli kolonlar
        ps = conn.prepareStatement(sql);
        rs = ps.executeQuery();
        
        while (rs.next()) {
            Adres a = new Adres();
            a.setId(rs.getInt("ID"));
            a.setKullaniciId(rs.getInt("KullaniciID"));
            a.setSehir(rs.getString("Sehir"));
            a.setIlce(rs.getString("Ilce"));
            a.setUlke(rs.getString("Ulke"));
            a.setSokak(rs.getString("Sokak"));
            // diğer alanlar
            Adresler.add(a);
        }
    } 
    catch(Exception ex){
        
    }
    finally {
        
            try {
                ps.close();
                 rs.close();
                 conn.close();
            } catch (SQLException ex) {
                Logger.getLogger(KullaniciYonetim.class.getName()).log(Level.SEVERE, null, ex);
            }
         
    }
        return Adresler;
    }

    @Override
    public List<Adres> ara(String kelime) {
        List<Adres> Adresler = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
    
        try {
        conn = Baglanti.BaglantiKur();
        String sql = "SELECT ID,KullaniciID,Sehir,Ilce,Ulke,Sokak FROM Adres Where Sehir like ?"; // veya gerekli kolonlar
        ps = conn.prepareStatement(sql);
        ps.setString(1, "%"+kelime+"%");
        rs = ps.executeQuery();
        
        while (rs.next()) {
            Adres a = new Adres();
            a.setId(rs.getInt("ID"));
            a.setKullaniciId(rs.getInt("KullaniciID"));
            a.setSehir(rs.getString("Sehir"));
            a.setIlce(rs.getString("Ilce"));
            a.setUlke(rs.getString("Ulke"));
            a.setSokak(rs.getString("Sokak"));
            // diğer alanlar
            Adresler.add(a);
        }
    } 
    catch(Exception ex){
        
    }
    finally {
        
            try {
                ps.close();
                 rs.close();
                 conn.close();
            } catch (SQLException ex) {
                Logger.getLogger(KullaniciYonetim.class.getName()).log(Level.SEVERE, null, ex);
            }
         
    }
        return Adresler;
    }
}
