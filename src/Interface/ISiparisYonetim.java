/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Interface;

import Class.Siparis;
import java.util.List;


public interface ISiparisYonetim extends ICrud<Siparis> {
    List<Siparis> MusteriSiparisleri(int KullaniciID);
}
