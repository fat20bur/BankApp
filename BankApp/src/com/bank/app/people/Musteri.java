package com.bank.app.people;

import com.bank.app.accounts.BankaHesabi;
import com.bank.app.accounts.VadesizHesap;
import com.bank.app.accounts.YatirimHesabi;
import com.bank.app.cards.KrediKarti;

import java.util.ArrayList;
import java.util.Random;
// Musteri sınıfı Kisi sınıfından miras alır
public class Musteri extends Kisi{
    private String musteriNumarasi;
    private ArrayList<BankaHesabi> hesaplar;
    private ArrayList<KrediKarti> krediKartlari;
// Constructor__ Müşteri bilgilerini alır ve listeleri başlatır
    public Musteri(String ad, String soyad, String email, int telefonNumarasi) {
        super(ad, soyad, email, telefonNumarasi);
        Random random = new Random();
        // 'M' ile başlayan rastgele müşteri numarası oluşturur
        this.musteriNumarasi = "M"+random.nextInt(1, 1000);

        this.hesaplar = new ArrayList<>();
        this.krediKartlari = new ArrayList<>();
    }
// Müşteri numarasını döndürür
    public String getMusteriNumarasi() {
        return musteriNumarasi;
    }
 // Yeni hesap ekleme metodu
    public void setMusteriNumarasi(String musteriNumarasi) {
        this.musteriNumarasi = musteriNumarasi;
    }
    //hesap ekle
    public void hesapEkle(String hesapTuru){
        if(hesapTuru.equalsIgnoreCase("vadesiz")){
            VadesizHesap vadesizHesap = new VadesizHesap(0);
            hesaplar.add(vadesizHesap);
            System.out.println("Vadesiz hesap olusturuldu.");
        }else if (hesapTuru.equalsIgnoreCase("yatirim")){
            YatirimHesabi yatirimHesabi = new YatirimHesabi(0);
            hesaplar.add(yatirimHesabi);
            System.out.println("Yatırım hesap olusturuldu.");
        }else{
            System.out.println("Gecersiz hesap turu!!");
        }
    }
    //hesap sil
    public void hesapSil(BankaHesabi hesap){
        if (hesap.getBakiye() > 0) {
            System.out.println("Hesapta bakiye var!! Hesap silinemedi.");
        }else{
            hesaplar.remove(hesap);
            System.out.println("Hesap silindi.");
        }
    }
    //kredi kartı ekle
    public void krediKartEkle(double limit){
        KrediKarti newKart = new KrediKarti(limit,0);
        krediKartlari.add(newKart);
        System.out.println("Kredi kartı olusturuldu.");
    }
    //kredi kartı sil
    public void krediKartSil(KrediKarti kart){
        if (kart.getGuncelBorc() == 0){
            krediKartlari.remove(kart);
            System.out.println("Kredi kartı silindi.");
        }
        else {
            System.out.println("Kart borcu var!! Kart silinemedi.");
        }
    }
// Hesap listesini döndürür
    public ArrayList<BankaHesabi> getHesaplar() {
        return hesaplar;
    }
 // Kredi kartları listesini günceller
    public void setHesaplar(ArrayList<BankaHesabi> hesaplar) {
        this.hesaplar = hesaplar;
    }
// Kredi kartları listesini döndürür
    public ArrayList<KrediKarti> getKrediKartlari() {
        return krediKartlari;
    }
    // Kredi kartları listesini günceller

    public void setKrediKartlari(ArrayList<KrediKarti> krediKartlari) {
        this.krediKartlari = krediKartlari;
    }
 // Müşteri ve üst sınıf (Kisi) bilgilerini birleştirerek döndürür
    @Override
    public String toString() {
        return "Musteri{" +
                "musteriNumarasi='" + musteriNumarasi + '\'' +
                ", hesaplar=" + hesaplar +
                ", krediKartlari=" + krediKartlari +","+
                    super.toString() +
                '}';
    }
}
