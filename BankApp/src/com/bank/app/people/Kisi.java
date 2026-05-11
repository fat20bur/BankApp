package com.bank.app.people;

public class Kisi {
	// Kişisel bilgiler__ Ad, Soyad, E-posta ve Telefon Numarası
    private String ad;
    private String soyad;
    private String email;
    private int telefonNumarasi;
// Constructor__ Yeni bir kişi nesnesi oluşturulduğunda bilgileri atar
    public Kisi(String ad, String soyad, String email, int telefonNumarasi) {
        this.ad = ad;
        this.soyad = soyad;
        this.email = email;
        this.telefonNumarasi = telefonNumarasi;
    }
 // Ad bilgisini döndürür
    public String getAd() {
        return ad;
    }
 // Ad bilgisini günceller
    public void setAd(String ad) {
        this.ad = ad;
    }
// Soyad bilgisini döndürür
    public String getSoyad() {
        return soyad;
    }
 // Soyad bilgisini günceller
    public void setSoyad(String soyad) {
        this.soyad = soyad;
    }
 // E-posta bilgisini günceller
    public String getEmail() {
        return email;
    }
 // Telefon numarasını döndürür
    public void setEmail(String email) {
        this.email = email;
    }
 // Telefon numarasını günceller
    public int getTelefonNumarasi() {
        return telefonNumarasi;
    }

    public void setTelefonNumarasi(int telefonNumarasi) {
        this.telefonNumarasi = telefonNumarasi;
    }
 // Kişi bilgilerini metin formatında döndürür
    @Override
    public String toString() {
        return "Kisi{" +
                "ad='" + ad + '\'' +
                ", soyad='" + soyad + '\'' +
                ", email='" + email + '\'' +
                ", telefonNumarasi=" + telefonNumarasi +
                '}';
    }

}
