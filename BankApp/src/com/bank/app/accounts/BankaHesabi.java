package com.bank.app.accounts;

import java.util.Random;

public class BankaHesabi {
// Değişkenler__ IBAN ve Bakiye bilgileri
    private String iban;
    private double bakiye;
 // Constructor__ Yeni bir hesap oluşturulduğunda çalışan blok
    public BankaHesabi( double bakiye) {
        Random random = new Random();
     // Rastgele bir IBAN numarası
        this.iban = "TR"+random.nextInt(10000000, 99999999);
        this.bakiye = bakiye;

    }
    
 // IBAN bilgisini döndürür
    public String getIban() {
        return iban;
    }
 // IBAN bilgisini günceller
    public void setIban(String iban) {
        this.iban = iban;
    }
 // Mevcut bakiyeyi döndürür
    public double getBakiye() {
        return bakiye;
    }
 // Bakiyeyi günceller
    public void setBakiye(double bakiye) {
        this.bakiye = bakiye;
    }
 // Hesap bilgilerini metin (String) olarak döndürür
    @Override
    public String toString() {
        return "BankaHesabi{" +
                "iban='" + iban + '\'' +
                ", bakiye=" + bakiye +
                '}';
    }
}
