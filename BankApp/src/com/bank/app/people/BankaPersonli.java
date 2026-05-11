package com.bank.app.people;

import java.util.ArrayList;
import java.util.Random;
// BankaPersoneli sınıfı Kisi sınıfından miras alır
public class BankaPersonli extends Kisi {
    private String personelId;
    private ArrayList<Musteri> musteriler;
// Constructor: Personel bilgilerini alır ve rastgele bir ID oluşturur
    public BankaPersonli(String ad, String soyad, String email, int telefonNumarasi) {
        super(ad, soyad, email, telefonNumarasi);
        Random random = new Random();
     // 'P' harfi ile başlayan 1-1000 arası rastgele bir personel ID
        this.personelId = "P"+random.nextInt(1, 1000);
        this.musteriler = new ArrayList<>();
    }
// Personel ID bilgisini döndürür
    public String getPersonelId() {
        return personelId;
    }
 // Personel ID bilgisini günceller
    public void setPersonelId(String personelId) {
        this.personelId = personelId;
    }
 // Personel bilgilerini metin formatında döndürür
    @Override
    public String toString() {
        return "BankaPersonli{" +
                "personelId='" + personelId + '\'' +
                ", ad='" + getAd() + '\'' +
                ", soyad='" + getSoyad() + '\'' +
                ", email='" + getEmail() + '\'' +
                ", telefonNumarasi=" + getTelefonNumarasi() +
                '}';
    }
}
