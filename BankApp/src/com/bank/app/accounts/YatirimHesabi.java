package com.bank.app.accounts;
//YatirimHesabi sınıfı BankaHesabi sınıfından miras alır
public class YatirimHesabi extends BankaHesabi{
    private String hesapTuru;
 // Constructor: Üst sınıfın yapıcı metodunu çağırır ve hesap türünü belirler
    public YatirimHesabi(double bakiye) {
        super(bakiye);
        this.hesapTuru = "Yatırım";
    }
    public void paraEkle(double miktar){
    	// Para Ekleme Metodu (Deposit)
        if(miktar <= 0){
            System.out.println("Gecersiz miktar!!");
        
        } else {
        	 // Mevcut bakiyeyi al ve miktarı ekle
            double newBakiye = getBakiye() + miktar;
            setBakiye(newBakiye);

            System.out.println("Para eklendi");
            }
    }
    // Para Çekme Metodu (Withdraw)
    public void paraCek(double miktar){
        if (miktar <= 0){
            System.out.println("Gecersiz miktar!!");
        }
        else if (miktar > getBakiye()) {
            System.out.println("Yetersiz bakiye!!");
        }
        else {
        	// Bakiyeden miktarı düş
            double newBakiye = getBakiye() - miktar;
            setBakiye(newBakiye);
            System.out.println("Para cekildi");
        }
    }
 // Hesap türünü döndüren getter metodu
    public String getHesapTuru() {
        return hesapTuru;
    }

    public void setHesapTuru(String hesapTuru) {
        this.hesapTuru = hesapTuru;
    }
 // Hesap türünü güncelleyen setter metodu
    @Override
    public String toString() {
        return "YatirimHesabi{" +
                "hesapTuru='" + hesapTuru + '\'' +
                super.toString() +'}';
    }
}
