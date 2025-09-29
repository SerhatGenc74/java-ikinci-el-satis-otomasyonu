package Class;


public class Urun {
    
    public Urun(String ad, String aciklama, double fiyat, int KategoriID,int SaticiID) {
        this.id = id;
        this.ad = ad;
        this.aciklama = aciklama;
        this.fiyat = fiyat;
        this.KategoriID = KategoriID;
        this.SaticiID = SaticiID;
        
    }
    public Urun(){}
    
    private int id;
    private String ad;
    private String aciklama;
    private double fiyat;
    private int KategoriID;
    private int SaticiID;
    
    
    public int getId() { return id; }
    public String getAd() { return ad; }
    public String getAciklama() { return aciklama; }
    public double getFiyat() { return fiyat; }
    public int getKategori() { return KategoriID; }
    public int getSaticiID() { return SaticiID;}
    
    //Setter
    public void setId(int id){this.id = id;}
    public void setAd(String ad) {this.ad = ad;}
    public void setAciklama(String aciklama) { this.aciklama = aciklama; }
    public void setFiyat(double fiyat) { this.fiyat=fiyat; }
    public void setKategori(int KategoriID) { this.KategoriID = KategoriID; }
    public void setSaticiID(int SaticiID){this.SaticiID = SaticiID;}
    
}
