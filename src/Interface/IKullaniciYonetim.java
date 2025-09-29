/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Interface;

import Class.Kullanici;


public interface IKullaniciYonetim extends ICrud<Kullanici>{
    java.util.List<Kullanici> GetByIdKullanici();
}
