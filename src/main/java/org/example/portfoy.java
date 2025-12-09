package org.example;

import java.util.ArrayList;
import java.util.List;

public class portfoy {
    private double bakiye;
    private String kullaniciadi;
    private String sifre;
    private List<Pozisyon> pozisyonlar;
    public double getTotalBakiye(){
        double totalPozisyonlar = 0;
        for(Pozisyon p : pozisyonlar){
            totalPozisyonlar += p.getortlamaMaliyet()*p.getAdet();
        }
        return bakiye + totalPozisyonlar;
    }
    public portfoy(double başlangıçbakiye,String kullaniciadi,String sifre){
        this.setKullaniciadi(kullaniciadi);
        this.setSifre(sifre);
        this.setBakiye(başlangıçbakiye);
        this.setPozisyonlar(new ArrayList<>());
    }

    public void hisseSat(String sembol,int adet){
        for(Pozisyon pozisyon: this.getPozisyonlar()){
            if(pozisyon.getHisse().getSembol().equals(sembol)){
                if(pozisyon.getAdet()>=adet){
                    pozisyon.adetEksilt(adet);
                    setBakiye(getBakiye() + pozisyon.getHisse().getFiyat()*adet);
                }else{
                    System.out.println("Elinde yeterli hisse yok");
                }
            }else{
                System.out.println("Bu hisse elinde yok");
                return;
            }
        }
    }

    public void hisseSatınAl(String sembol, int adet){
        BorsaServisi servis = new BorsaServisi();
        Hisse anlıkHisse = servis.hisseGetir(sembol);
        if(anlıkHisse == null){
            System.out.println("Hisse bulunamadı");
            return;
        }
        double toplamtutar = anlıkHisse.getFiyat()*adet;

        if(toplamtutar <= getBakiye()){
            this.setBakiye(this.getBakiye() - toplamtutar);
            Pozisyon mevcutPozisyon = null;
            for(Pozisyon p : this.pozisyonlar){
                if(p.getHisse().getSembol().equalsIgnoreCase(sembol)){
                    mevcutPozisyon = p;
                    break;
                }
            }
            if(mevcutPozisyon != null){
                mevcutPozisyon.adetEkle(adet,anlıkHisse.getFiyat());
                mevcutPozisyon.getHisse().setFiyat(anlıkHisse.getFiyat());
            }else{
                Pozisyon pozisyon = new Pozisyon(anlıkHisse,adet,anlıkHisse.getFiyat());
                this.getPozisyonlar().add(pozisyon);
            }
            System.out.println("Hisse "+anlıkHisse.getSembol()+" "+adet+" tane alındı");
        }
        else{
            System.out.println("Yetersiz bakiye");
        }
    }
    public void portfoydurumu(){
        System.out.println("---------Potföy durumu-------------");
        System.out.println("Toplam para = "+ this.getBakiye());

        System.out.println("Sahip olunan hisseler");
        for(Pozisyon p: this.getPozisyonlar()){
            System.out.println(p.getHisse().getSembol()+
                    " | Adet: " + p.getAdet() +
                    " | Ort. Maliyet: " + p.getortlamaMaliyet()+
                    " Anlık fiyat: "+ p.getHisse().getFiyat());
        }
    }

    public void fiyatlarıGüncelle(){
            BorsaServisi servis = new BorsaServisi();
            for(Pozisyon p: this.getPozisyonlar()){
                Hisse güncelVeri = servis.hisseGetir(p.getHisse().getSembol());
                if(güncelVeri != null){
                    p.getHisse().setFiyat(güncelVeri.getFiyat());
                }
            }
    }


    public double getBakiye() {
        return bakiye;
    }

    public void setBakiye(double bakiye) {
        this.bakiye = bakiye;
    }

    public List<Pozisyon> getPozisyonlar() {
        return pozisyonlar;
    }

    public void setPozisyonlar(List<Pozisyon> pozisyonlar) {
        this.pozisyonlar = pozisyonlar;
    }

    public String getKullaniciadi() {
        return kullaniciadi;
    }

    public void setKullaniciadi(String kullaniciadi) {
        this.kullaniciadi = kullaniciadi;
    }

    public String getSifre() {
        return sifre;
    }

    public void setSifre(String sifre) {
        this.sifre = sifre;
    }
}
