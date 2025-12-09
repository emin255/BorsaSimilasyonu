package org.example;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        VeriTabanı.tablolariKur();
        boolean kontrol = true;
        boolean kontrol1 = true;
        portfoy portfoy = null;
        System.out.println("Giriş yapmak için 1,Yeni hesap için 2,Sistemi kapatmak için 3 ü tuşlayınız...");
        int state = scanner.nextInt();
        while(kontrol1){
            String kullanıcıAdı;
            String sifre;
            switch (state){
                case 1:
                    System.out.println("Kullanıcı adınızı giriniz..");
                    kullanıcıAdı = scanner.next();
                    System.out.println("Sifre giriniz..");
                    sifre = scanner.next();
                    portfoy = VeriTabanı.girisYap(kullanıcıAdı,sifre);
                    if(portfoy != null){
                        System.out.println("Giriş Başarılı");
                        System.out.println("Hoşgeldin "+ portfoy.getKullaniciadi());
                    }
                    else{
                        System.out.println("Geçersiz Kullanıcı Adı veya Şifre");
                    }
                    System.out.println("---------------------\n");
                    kontrol1 = false;
                    break;
                case 2:
                    System.out.println("Kullanıcı adınızı giriniz..");
                    kullanıcıAdı = scanner.next();
                    System.out.println("Sifre giriniz..");
                    sifre = scanner.next();
                    portfoy = new portfoy(10000,kullanıcıAdı,sifre);
                    boolean kayıt = VeriTabanı.yeniKullaniciOlustur(portfoy);
                    if(kayıt){
                        System.out.println("Lütfen Giriş Yapınız");
                    }
                    state = 1;
                    break;
                case 3:
                    kontrol = false;
                    kontrol1 = false;
                    break;
                default:
                    System.out.println("Geçersiz Seçim");

            }
        }
        while(kontrol){
            System.out.println("Yapmak istediğiniz işlemi seçiniz(satın almak için 1, satmak için 2, portföy görüntülemek için 3 çıkmak için 0)");
            int durum =  scanner.nextInt();
            scanner.nextLine();
            int sayı;
            String anlıkHisse;
            switch (durum){
                case 0:
                    VeriTabanı.kaydet(portfoy);
                    System.out.println("Sistemden Çıkılıyor....");
                    kontrol = false;
                    break;
                case 1:
                    System.out.println("Almak istediğiniz hisseyi giriniz");
                    anlıkHisse = scanner.next();
                    System.out.println("Adet giriniz");
                    sayı = scanner.nextInt();
                    portfoy.hisseSatınAl(anlıkHisse,sayı);
                    break;
                case 2:
                    System.out.println("Satmak istediğiniz hisseyi giriniz");
                    anlıkHisse = scanner.next();
                    System.out.println("Adet giriniz");
                    sayı = scanner.nextInt();
                    portfoy.hisseSat(anlıkHisse,sayı);
                    break;
                case 3:
                    portfoy.fiyatlarıGüncelle();
                    portfoy.portfoydurumu();
                    break;
            }
        }
    }
}