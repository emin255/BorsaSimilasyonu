package org.example;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args){
        portfoy cuzdan = new portfoy(10000);
        Scanner scanner = new Scanner(System.in);
        boolean kontrol = true;
        while(kontrol){
            System.out.println("Yapmak istediğiniz işlemi seçiniz(satın almak için 1, satmak için 2, portföy görüntülemek için 3 çıkmak için 0)");
            int durum =  scanner.nextInt();
            scanner.nextLine();
            int sayı;
            String anlıkHisse;
            switch (durum){
                case 0:
                    System.out.println("Sistemden Çıkılıyor....");
                    kontrol = false;
                    break;
                case 1:
                    System.out.println("Almak istediğiniz hisseyi giriniz");
                    anlıkHisse = scanner.next();
                    System.out.println("Adet giriniz");
                    sayı = scanner.nextInt();
                    cuzdan.hisseSatınAl(anlıkHisse,sayı);
                    break;
                case 2:
                    System.out.println("Satmak istediğiniz hisseyi giriniz");
                    anlıkHisse = scanner.next();
                    System.out.println("Adet giriniz");
                    sayı = scanner.nextInt();
                    cuzdan.hisseSat(anlıkHisse,sayı);
                    break;
                case 3:
                    cuzdan.fiyatlarıGüncelle();
                    cuzdan.portfoydurumu();
                    break;
            }
        }
    }
}