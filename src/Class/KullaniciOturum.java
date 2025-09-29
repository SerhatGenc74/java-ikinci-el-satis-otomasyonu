package Class;

public class KullaniciOturum {
    
    private static int kullaniciID;
    private static String kullaniciAdi;
    private static int rolID;

    public static void setKullaniciID(int id) { kullaniciID = id; }
    public static int getKullaniciID() { return kullaniciID; }

    public static void setKullaniciAdi(String ad) { kullaniciAdi = ad; }
    public static String getKullaniciAdi() { return kullaniciAdi; }

    public static void setRolID(int id) { rolID = id; }
    public static int getRolID() { return rolID; }
    
    public static void OturumSonlandir()
    {
        setKullaniciID(0);
        setKullaniciAdi("");
        setRolID(0);
    }
    
}
