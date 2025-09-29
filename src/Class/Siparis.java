package Class;

import java.security.Timestamp;
import java.time.LocalDateTime;



public class Siparis {
    
    public Siparis() {
    }

    public Siparis(int id, int urunSiparisID, int saticiID, LocalDateTime siparisTarihi, String durum,int AdresID) {
        this.id = id;
        this.urunSiparisID = urunSiparisID;
        this.saticiID = saticiID;
        this.siparisTarihi = siparisTarihi;
        this.durum = durum;
        this.AdresID = AdresID;
        
    }
    public Siparis(int id,LocalDateTime siparisTarihi, String durum,String SaticiAd,String UrunAd,int Fiyat,int AdresID)
    {
        this.id = id;
        this.saticiAd = SaticiAd;
        this.siparisTarihi = siparisTarihi;
        this.durum = durum;
        this.urunAd = UrunAd;
        this.saticiAd = SaticiAd;
        this.fiyat = Fiyat;
        this.AdresID = AdresID;
    }
    
     // Getter - Setter'lar
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUrunSiparisID() { return urunSiparisID; }
    public void setUrunSiparisID(int urunSiparisID) { this.urunSiparisID = urunSiparisID; }

    public int getSaticiID() { return saticiID; }
    public void setSaticiID(int saticiID) { this.saticiID = saticiID; }

    public LocalDateTime getSiparisTarihi() { return siparisTarihi; }
    public void setSiparisTarihi(LocalDateTime siparisTarihi) { this.siparisTarihi = siparisTarihi; }

    public String getDurum() { return durum; }
    public void setDurum(String durum) { this.durum = durum; }
    
     public String getMusteriAd() {return MusteriAd;}
    public void setMusteriAd(String ad) {this.MusteriAd = ad;}
    
     public String getSaticiAd() {return saticiAd;}
    public void setSaticAd(String ad) {this.saticiAd = ad;}

    public String getUrunAdi() {return urunAd;}
    public void setUrunAdi(String urunAd) { this.urunAd = urunAd;}

    public double getFiyat() {return fiyat;}
    public void setFiyat(double fiyat){this.fiyat = fiyat;}
    
    public int getAdresID() {return AdresID;}
    public void setAdresID(int AdresID){this.AdresID = AdresID;}
    
    public String getAdres() {return Adres;}
    public void setAdres(String Adres){this.Adres = Adres;}

    
    private int id;
    private int urunSiparisID;
    private int saticiID;
    private LocalDateTime siparisTarihi;
    private String durum;
    private String urunAd;
    private double fiyat;
    private String saticiAd;
    private String MusteriAd;
    private int AdresID;
    private String Adres;
    
    
}
