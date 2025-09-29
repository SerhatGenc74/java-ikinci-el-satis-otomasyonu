package Class;


public class Adres {
    private int id;
    private int kullaniciId;
    private String Sehir;
    private String ilce;
    private String Ulke;
    private String sokak;

    // Boş constructor
    public Adres() {
    }

    // Parametreli constructor (isteğe bağlı)
    public Adres(int id, int kullaniciId, String il, String ilce, String Ulke, String sokak) {
        this.id = id;
        this.kullaniciId = kullaniciId;
        this.Sehir = il;
        this.ilce = ilce;
        this.Ulke = Ulke;
        this.sokak = sokak;
    }

    // Getter ve Setter metodları
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getKullaniciId() {
        return kullaniciId;
    }

    public void setKullaniciId(int kullaniciId) {
        this.kullaniciId = kullaniciId;
    }

    public String getSehir() {
        return Sehir;
    }

    public void setSehir(String il) {
        this.Sehir = il;
    }

    public String getIlce() {
        return ilce;
    }

    public void setIlce(String ilce) {
        this.ilce = ilce;
    }

    public String getUlke() {
        return Ulke;
    }

    public void setUlke(String Ulke) {
        this.Ulke = Ulke;
    }

    public String getSokak() {
        return sokak;
    }

    public void setSokak(String sokak) {
        this.sokak = sokak;
    }

    // Adresi tek satır olarak döndüren yardımcı metot (opsiyonel)
    public String getTamAdres() {
        return Sehir + ", " + ilce + ", " + Ulke + ", " + sokak;
    }
}
