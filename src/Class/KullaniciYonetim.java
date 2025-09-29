package Class;
import Interface.*;
import java.sql.*;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JPanel;
public class KullaniciYonetim implements Interface.IKullaniciYonetim {

    @Override
    public void Ekle(Kullanici kullanici) {
        Connection conn = null;
        PreparedStatement ps = null;
        try{
            conn = Baglanti.BaglantiKur();
                String sql = "INSERT INTO Kullanici (Ad,Email,password,phone,RolID) VALUES (?,?,?,?,?) ";
                 ps = conn.prepareStatement(sql);
                 ps.setString(1, kullanici.getAd());
                 ps.setString(2, kullanici.getEmail());
                 ps.setString(3, kullanici.getPassword());
                 ps.setString(4,kullanici.getPhone());
                 ps.setInt(5, kullanici.getRolID());
                 ps.executeUpdate();
                 
                 ps.close();
                 conn.close();
        }
        catch(Exception ex)
        {}
        finally{}
    }

    @Override
    public void Sil(int ID) {
        Connection conn = null;
        PreparedStatement pst = null;
        try {
            String sql = "DELETE FROM Kullanici WHERE ID = ?";
        conn = Baglanti.BaglantiKur();
        pst = conn.prepareStatement(sql);
        
        pst.setInt(1, ID);
        
        pst.executeUpdate();
        
        pst.close();
        conn.close();
            
        } catch (Exception e) {
            
        }    
    }

    @Override
    public void Guncelle(Kullanici kullanici) {
        Connection conn = null;
    PreparedStatement ps = null;

    try {
        conn = Baglanti.BaglantiKur();
        String sql = "UPDATE Kullanici SET Ad = ?, Email = ?, Sifre = ? ,RolID = ? WHERE Id = ?";
        ps = conn.prepareStatement(sql);
        ps.setString(1, kullanici.getAd());
        ps.setString(2, kullanici.getEmail());
        ps.setString(3, kullanici.getPassword());
        ps.setInt(4,kullanici.getRolID());
        ps.setInt(5, kullanici.getId());

        ps.executeUpdate();
        ps.close();
        conn.close();
    } 
    catch(Exception ex)
            {
            }
    }

    @Override
    public List<Kullanici> Listele() {
        List<Kullanici> kullanicilar = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
    
        try {
        conn = Baglanti.BaglantiKur();
        String sql = "SELECT ID,Ad,Email,Phone,Password,RolID FROM Kullanici"; // veya gerekli kolonlar
        ps = conn.prepareStatement(sql);
        rs = ps.executeQuery();
        
        while (rs.next()) {
            Kullanici k = new Kullanici();
            k.setId(rs.getInt("ID"));
            k.setAd(rs.getString("Ad"));
            k.setEmail(rs.getString("Email"));
            k.setPhone(rs.getString("Phone"));
            k.setPassword(rs.getString("Password"));
            k.setRolID(rs.getInt("RolID"));
            // diğer alanlar
            kullanicilar.add(k);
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
    
    return kullanicilar;
    }

    @Override
    public List<Kullanici> ara(String kelime) {
        List<Kullanici> kullanicilar = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
    
        try {
        conn = Baglanti.BaglantiKur();
        String sql = "SELECT ID,Ad,Email,Phone,Password,RolID FROM Kullanici Where Email like  ? "; // veya gerekli kolonlar
        ps = conn.prepareStatement(sql);
        ps.setString(1, "%"+kelime+"%");
        rs = ps.executeQuery();
        
        
        while (rs.next()) {
            Kullanici k = new Kullanici();
            k.setId(rs.getInt("ID"));
            k.setAd(rs.getString("Ad"));
            k.setEmail(rs.getString("Email"));
            k.setPhone(rs.getString("Phone"));
            k.setPassword(rs.getString("Password"));
            k.setRolID(rs.getInt("RolID"));
            // diğer alanlar
            kullanicilar.add(k);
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
    return kullanicilar;
    }

    @Override
    public List<Kullanici> GetByIdKullanici()  {
        List<Kullanici> model = new ArrayList<>();
        try{
            
        Connection conn = Baglanti.BaglantiKur();
        String sql = "SELECT ad, email, Password as sifre, Phone as telefon FROM Kullanici WHERE ID = ?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, KullaniciOturum.getKullaniciID());
        ResultSet rs = stmt.executeQuery();
        
        Kullanici k = new Kullanici();
        if (rs.next()) {
        k.setAd(rs.getString("ad"));
        k.setEmail(rs.getString("email"));
        k.setPassword(rs.getString("sifre"));
        k.setPhone( rs.getString("telefon"));
        model.add(k);
        rs.close();
        stmt.close();
        conn.close();
       
        }
        }
        catch(Exception ex)
        {
        }
         return model;
        }
    }
    

