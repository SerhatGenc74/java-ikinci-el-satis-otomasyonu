package Interface;

import java.util.List;


public interface ICrud<T> {
    void Ekle(T nesne);
    void Sil(int ID);
    void Guncelle(T nesne);
    List<T> Listele();
    List<T> ara(String kelime);
}
