import com.bank.app.accounts.BankaHesabi;
import com.bank.app.cards.KrediKarti;
import com.bank.app.people.Musteri;

import java.util.Scanner;

//Main içinde kullanmak için BankaHesabi sınıfını import ettik
public class Main {
	public static void main(String[] args) {
    	//Programın yürütülmeye başladığı ana metot
        Scanner input= new Scanner(System.in);
     //   Kullanıcıdan veri almak için Scanner oluşturduk

        Musteri musteri = null;
//        Başlangıçta müşteri yok
        int secim;    //Kullanıcının seçimini tutar
        
        do{     // Kullanıcı çıkış yapana kadar döngü devam eder
            System.out.println("******************************************");
            System.out.println("------BANKA UYGULAMASINA HOSGELDINIZ------");

            System.out.println("\n Lutfen yapmak istediginiz islemi seciniz:");
            
            System.out.println("1- Musteri olustur");
            System.out.println("2- Hesap ac");
            System.out.println("3- Para yatir");
            System.out.println("4- Para transferi"); // eksik
            System.out.println("5- Kredi karti olustur");
            System.out.println("6- Kredi karti borcu ode"); //eksik
            System.out.println("7- Hesap sil");
            System.out.println("8- Kredi karti sil");
            System.out.println("9- Hesaplarimi goster");
            System.out.println("10- Kredi kartlarimi goster");
            System.out.println("0- Cikis");
            System.out.println("\n******************************************");
            System.out.print("Seciminiz: ");
            secim = input.nextInt(); // Kullanıcının seçimini alır

            switch (secim){ // Seçime göre ilgili işlem çalışır
                case 1:   
             
                    input.nextLine();
                    System.out.print("Ad: ");
                    String ad = input.nextLine();
                    System.out.print("Soyad: ");
                    String soyad = input.nextLine();
                    System.out.print("Email: ");
                    String email = input.nextLine();
                    System.out.print("Telefon numarasi: ");
                    int telefonNumarasi = input.nextInt();
                    musteri = new Musteri(ad, soyad, email, telefonNumarasi);
                    System.out.println("Musteri olusturuldu.");
                    System.out.println(musteri);
                    break;
                case 2://Hesap Açma İşlemi
                	//Müşteri nesnesinin oluşturulup oluşturulmadığını kontrol eder
                	
                	
                    if (musteri == null) {  /// Seçime göre ilgili hesap türünü müşteriye ekler
                        System.out.println("Lutfen once musteri olusturun!!");
                        break;
                    }
                    else{     // Kullanıcıya hesap türü seçeneklerini sunar
                        System.out.println("Hesap turunu seciniz:");
                        System.out.println("1- Vadesiz hesap");
                        System.out.println("2- Yatirim hesap");
                        int hesapTuru = input.nextInt();  
                        // Kullanıcının seçimini alır
                        if (hesapTuru == 1) {
                            musteri.hesapEkle("vadesiz");
                        }else if (hesapTuru == 2) {
                            musteri.hesapEkle("yatirim");
                        }else{
                            System.out.println("Gecersiz secim!!");
                        }
                          // Hatalı giriş kontrolü 
                        }
                        break;
                        
                case 3: //Para Yatırma İşlemi
                	
                	// Müşteri ve hesap varlığı kontrol edilir
                	
                    if(musteri == null || musteri.getHesaplar().isEmpty()){
                        System.out.println("Once musteri ve hesap olusturun!!");
                        break;
                    }
                    System.out.println("Hangi hesaba para yatirmak istiyorsunuz? ");
                    for (int i = 0; i < musteri.getHesaplar().size(); i++) {
                        System.out.println((i+1)+"- "+musteri.getHesaplar().get(i));
                    }
                    int hesapSecimi = input.nextInt();
                    if (hesapSecimi < 1 || hesapSecimi > musteri.getHesaplar().size()) {
                        System.out.println("Gecersiz secim!!");
                        break;
                    }
                    System.out.print("Yatirmak istediginiz miktar: ");
                    // Kullanıcıya hangi hesaba yatıracağı sorulur ve liste gösterilir
                    double miktar = input.nextDouble();
                    BankaHesabi secilenHesap =musteri.getHesaplar().get(hesapSecimi-1);
                    double newBakiye = secilenHesap.getBakiye() + miktar;
                    secilenHesap.setBakiye(newBakiye);
                    System.out.println("Para yatirildi.");
                    break;

                case 4://Para Transferi İşlemi
                	
                	// Transfer için en az iki hesap olması gerektiği kontrol edilir
                        if(musteri == null || musteri.getHesaplar().size() < 2){
                            System.out.println("En az iki hesap olusturun!!");
                            break;
                        }
                            System.out.println("Hangi hesaptan para transferi ya4pmak istiyorsunuz? ");
                            for (int i = 0; i < musteri.getHesaplar().size(); i++) {
                                System.out.println((i+1)+"- "+musteri.getHesaplar().get(i));
                            }
                            int gonderenHesapSecimi = input.nextInt();
                            if (gonderenHesapSecimi < 1 || gonderenHesapSecimi > musteri.getHesaplar().size()) {
                                System.out.println("Gecersiz secim!!");
                                break;
                            }
                            System.out.println("Hangi hesaba para transferi yapmak istiyorsunuz? ");
                            for (int i = 0; i < musteri.getHesaplar().size(); i++) {
                                if (i != gonderenHesapSecimi-1) {
                                    System.out.println((i+1)+"- "+musteri.getHesaplar().get(i));
                                }
                            }
                            int aliciHesapSecimi = input.nextInt();
                            if (aliciHesapSecimi < 1 || aliciHesapSecimi > musteri.getHesaplar().size() || aliciHesapSecimi == gonderenHesapSecimi) {
                                System.out.println("Gecersiz secim!!");
                                break;
                            }
                            System.out.print("Transfer etmek istediginiz miktar: ");
                            double transferMiktar = input.nextDouble();
                            BankaHesabi gonderenHesap = musteri.getHesaplar().get(gonderenHesapSecimi-1);
                            BankaHesabi aliciHesap = musteri.getHesaplar().get(aliciHesapSecimi-1);
                            if (gonderenHesap.getBakiye() < transferMiktar) {
                                System.out.println("Yetersiz bakiye!! Transfer başarısız.");
                            }
                            else {
                                double newGonderenBakiye = gonderenHesap.getBakiye() - transferMiktar;
                                gonderenHesap.setBakiye(newGonderenBakiye);
                                aliciHesap.setBakiye(aliciHesap.getBakiye()+transferMiktar);
                                System.out.println("Transfer başarılı. ");
                            }
                    break;
              case  5://Yeni Kredi Kartı Oluşturma
            	// Müşteri kaydı olup olmadığı kontrol edilir
                    if(musteri == null){
                        System.out.println("Lutfen once musteri olusturun!!");
                        break;
                    }
                    System.out.print("Kredi karti limiti: ");
                    double limit = input.nextDouble();
                    musteri.krediKartEkle(limit);
                    break;
                case 6://Kredi Kartı Borç Ödeme İşlemi
                	
                	// Müşteri ve kredi kartı varlığı kontrol edilir
                    if(musteri == null || musteri.getKrediKartlari().isEmpty()){
                        System.out.println("Once musteri ve kredi karti olusturun!!");
                        break;
                    }
                    System.out.println("Hangi kredi kartina borc odeyeceksiniz? ");
                    for (int i = 0; i < musteri.getKrediKartlari().size(); i++) {
                        System.out.println((i+1)+"- "+musteri.getKrediKartlari().get(i));
                    }
                    int kartSecimi = input.nextInt();
                    if (kartSecimi < 1 || kartSecimi > musteri.getKrediKartlari().size()) {
                        System.out.println("Gecersiz secim!!");
                        break;
                    }
                    KrediKarti secilenKart = musteri.getKrediKartlari().get(kartSecimi-1);
                    System.out.print("Odemek istediginiz miktar: ");
                    double odemeMiktar = input.nextDouble();
                    if (odemeMiktar <= 0){
                        System.out.println("Gecersiz miktar!!");
                    }
                    else if (secilenKart.getGuncelBorc() < odemeMiktar) {
                        System.out.println("Odenecek miktar kart borcundan fazla!!");
                    }
                    else{
                        BankaHesabi odemeHesabi = null;
                        for (BankaHesabi hesap : musteri.getHesaplar()) {
                            if (hesap.getBakiye() >= odemeMiktar) {
                                odemeHesabi = hesap;
                                break;
                            }
                        }
                        if (odemeHesabi == null) {
                            System.out.println("Yetersiz bakiye!!");
                        }
                        else{
                            odemeHesabi.setBakiye(odemeHesabi.getBakiye() - odemeMiktar);

                            double newBorc = secilenKart.getGuncelBorc() - odemeMiktar;
                            secilenKart.setGuncelBorc(newBorc);

                            double newLimit = secilenKart.getKullanabilirLimit() + odemeMiktar;
                            secilenKart.setKullanabilirLimit(newLimit);

                            System.out.println("Borc Ödemesi başarılı. ");
                        }
                    }
                    break;
                    //
           
                case 7://Hesap Silme İşlemi
                	
                	// Müşteri varlığı ve silinecek hesap olup olmadığı kontrol edilir
                	
                    if(musteri == null || musteri.getHesaplar().isEmpty()){
                        System.out.println("Once musteri ve hesap olusturun!!");
                        break;
                    }
                    System.out.println("Hangi hesabi silmek istiyorsunuz? ");
                    for (int i = 0; i < musteri.getHesaplar().size(); i++) {
                        System.out.println((i+1)+"- "+musteri.getHesaplar().get(i));
                    }
                    int silinecekHesapSecim = input.nextInt();
                    if (silinecekHesapSecim < 1 || silinecekHesapSecim > musteri.getHesaplar().size()) {
                        System.out.println("Gecersiz secim!!");
                        break;
                    }
                    BankaHesabi silinecekHesap = musteri.getHesaplar().get(silinecekHesapSecim-1);
                    musteri.hesapSil(silinecekHesap);
                    break;
                case    8://Kredi Kartı Silme İşlemi
                	
                	//Müşteri varlığı ve silinecek kart olup olmadığı kontrol edilir
                    if(musteri == null || musteri.getKrediKartlari().isEmpty()){
                        System.out.println("Once musteri ve kredi karti olusturun!!");
                        break;
                    }
                    System.out.println("Hangi kredi kartini silmek istiyorsunuz? ");
                    for (int i = 0; i < musteri.getKrediKartlari().size(); i++) {
                        System.out.println((i+1)+"- "+musteri.getKrediKartlari().get(i));
                    }
                    int silinecekKartSecim = input.nextInt();
                    if (silinecekKartSecim < 1 || silinecekKartSecim > musteri.getKrediKartlari().size()) {
                        System.out.println("Gecersiz secim!!");
                        break;
                    }
                    KrediKarti silinecekKart = musteri.getKrediKartlari().get(silinecekKartSecim-1);
                    musteri.krediKartSil(silinecekKart);
                    break;
                case 9://Hesaplarımı Göster
                	
                	// Listelenecek hesap olup olmadığı kontrol edilir
                    if(musteri == null || musteri.getHesaplar().isEmpty()){
                        System.out.println("Once musteri ve hesap olusturun!!");
                        break;
                    }
                    System.out.println("Hesaplariniz: ");
                    for (BankaHesabi hesap : musteri.getHesaplar()) {
                        System.out.println(hesap);
                    }
                    break;
                case 10://Kredi Kartlarını Göster
                	// Listelenecek kredi kartı olup olmadığı kontrol edilir
                    if(musteri == null || musteri.getKrediKartlari().isEmpty()){
                        System.out.println("Once musteri ve kredi karti olusturun!!");
                        break;
                    }
                    System.out.println("Kredi kartlariniz: ");
                    for (KrediKarti kart : musteri.getKrediKartlari()) {
                        System.out.println(kart);
                    }
                    break;
                case 0:
                    System.out.println("Cikis yapiliyor...");
                    break;
                default://Geçersiz Seçim Durumu
                    System.out.println("Gecersiz secim!!");
            }
        } while (secim != 0);
         

        }
}
