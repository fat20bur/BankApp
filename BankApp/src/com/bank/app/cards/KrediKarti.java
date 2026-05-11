package com.bank.app.cards;

import java.util.Random;

public class KrediKarti {
// Kart bilgileri__ Numara, Limit, Mevcut Borç ve Kullanılabilir Limit
    private String kartNumarasi;
    private double limit;
    private double guncelBorc;
    private double kullanabilirLimit;
 // Constructor: Yeni bir kredi kartı oluşturur ve otomatik numara atar
    public KrediKarti(double limit, double guncelBorc) {
        Random random = new Random();
        this.kartNumarasi = "K"+random.nextInt(10000, 99999);
        this.limit = limit;
        this.guncelBorc = guncelBorc;
        this.kullanabilirLimit = limit - guncelBorc;
    }
    
 // Kart numarasını döndürür
    public String getKartNumarasi() {
        return kartNumarasi;
    }
    
 // Kart numarasını günceller
    public void setKartNumarasi(String kartNumarasi) {
        this.kartNumarasi = kartNumarasi;
    }
 // Toplam limiti döndürür
    public double getLimit() {
        return limit;
    }
 // Toplam limiti günceller
    public void setLimit(double limit) {
        this.limit = limit;
    }
 // Mevcut borç miktarını döndürür
    public double getGuncelBorc() {
        return guncelBorc;
    }
 // Mevcut borç miktarını günceller
    public void setGuncelBorc(double guncelBorc) {
        this.guncelBorc = guncelBorc;
    }
 // Kullanılabilir limit bilgisini döndürür
    public double getKullanabilirLimit() {
        return kullanabilirLimit;
    }
//Kullanılabilir limit bilgisini günceller
    public void setKullanabilirLimit(double kullanabilirLimit) {
        this.kullanabilirLimit = kullanabilirLimit;
    }
 // Kart bilgilerini metin formatında döndürür
    @Override
    public String toString() {
        return "KrediKarti{" +
                "kartNumarasi='" + kartNumarasi + '\'' +
                ", limit=" + limit +
                ", guncelBorc=" + guncelBorc +
                ", kullanabilirLimit=" + kullanabilirLimit +
                '}';
    }
}
