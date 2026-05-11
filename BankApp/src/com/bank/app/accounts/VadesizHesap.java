package com.bank.app.accounts;

import com.bank.app.cards.KrediKarti;
//VadesizHesap sınıfı BankaHesabi sınıfından miras alır (extends)
public class VadesizHesap extends BankaHesabi{
    private String hesapTuru;
    
    public VadesizHesap(double bakiye) {
        super(bakiye);
        this.hesapTuru = "Vadesiz";
    }
    // Para Transferi Metodu__ Bir hesaptan diğerine para aktarır
    public void paraTransferi(BankaHesabi aliciHesap , BankaHesabi gonderenHesap , double miktar ){
        if(miktar <= 0){
            System.out.println("Gecersiz miktar!! Transfer başarısız.");
        }
        else if (gonderenHesap.getBakiye() < miktar) {
            System.out.println("Yetersiz bakiye!! Transfer başarısız.");
        }
        else {
        	// Gönderen hesabın bakiyesini düşür, alıcı hesabınkini artır
            double newBakiye = gonderenHesap.getBakiye() - miktar;
            gonderenHesap.setBakiye(newBakiye);
            aliciHesap.setBakiye(aliciHesap.getBakiye()+miktar);
            System.out.println("Transfer başarılı. Gönderen hesap yeni bakiyesi: " + gonderenHesap.getBakiye());
        }
    }// Kredi Kartı Borç Ödeme Metodu
    public void krediKartiBorcOdeme(KrediKarti kart ,double miktar){
        if(miktar <= 0){
            System.out.println("Gecersiz miktar!!");
        }
        else if (getBakiye() < miktar) {
            System.out.println("Yetersiz bakiye!!");
        }
        else if (kart.getGuncelBorc() < miktar) {
            System.out.println("Ödenecek miktar kart borcundan fazla!!");
        }
        else{
        	// Hesap bakiyesini düşür ve kart borcunu güncelle
        	
            double newBakiye = getBakiye() - miktar;
            setBakiye(newBakiye);

            double newBorc = kart.getGuncelBorc() - miktar;
            kart.setGuncelBorc(newBorc);

            double newLimit = kart.getKullanabilirLimit() + miktar;
            kart.setKullanabilirLimit(newLimit);

            System.out.println("Borc Ödemesi başarılı. ");
        }
    }

    public String getHesapTuru() {
        return hesapTuru;
    }

    public void setHesapTuru(String hesapTuru) {
        this.hesapTuru = hesapTuru;
    }

    @Override
    public String toString() {
        return "VadesizHesap{" +
                "hesapTuru='" + hesapTuru + '\'' +
                '}' + super.toString();
    }
}
