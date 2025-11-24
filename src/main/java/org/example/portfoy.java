package org.example;

import java.util.ArrayList;
import java.util.List;

public class portfoy {
    private double bakiye;
    private List<Pozisyon> pozisyonlar;

    public portfoy(double başlangıçbakiye){
        this.bakiye = başlangıçbakiye;
        this.pozisyonlar=new ArrayList<>();
    }

    public void hisseSat(String sembol,int adet){
        for(Pozisyon pozisyon:this.pozisyonlar){
            if(pozisyon.getHisse().getSembol().equals(sembol)){
                if(pozisyon.getAdet()>=adet){
                    pozisyon.adetEksilt(adet);
                    bakiye += pozisyon.getHisse().getFiyat()*adet;
                }else{
                    System.out.println("Elinde yeterli hisse yok");
                }
            }else{
                System.out.println("Bu hisse elinde yok");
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

        if(toplamtutar<=bakiye){
            this.bakiye -= toplamtutar;
            Pozisyon mevcutPozisyon = null;
            for(Pozisyon p : pozisyonlar){
                if(p.getHisse().getSembol().equals(sembol)){
                    mevcutPozisyon = p;
                    break;
                }
            }
            if(mevcutPozisyon != null){
                mevcutPozisyon.setAdet(adet);
                mevcutPozisyon.getHisse().setFiyat(anlıkHisse.getFiyat());
            }else{
                Pozisyon pozisyon = new Pozisyon(anlıkHisse,adet,anlıkHisse.getFiyat());
                this.pozisyonlar.add(pozisyon);
            }
            System.out.println("Hisse "+anlıkHisse.getSembol()+" "+adet+" tane alındı");
        }
        else{
            System.out.println("Yetersiz bakiye");
        }
    }
    public void portfoydurumu(){
        System.out.println("---------Potföy durumu-------------");
        System.out.println("Toplam para = "+this.bakiye);

        System.out.println("Sahip olunan hisseler");
        for(Pozisyon p:this.pozisyonlar){
            System.out.println(p.getHisse().getSembol()+
                    " | Adet: " + p.getAdet() +
                    " | Ort. Maliyet: " + p.getMaliyet()+
                    " Anlık fiyat: "+ p.getHisse().getFiyat());
        }
    }

    public void fiyatlarıGüncelle(){
            BorsaServisi servis = new BorsaServisi();
            for(Pozisyon p:this.pozisyonlar){
                Hisse güncelVeri = servis.hisseGetir(p.getHisse().getSembol());
                if(güncelVeri != null){
                    p.getHisse().setFiyat(güncelVeri.getFiyat());
                }
            }
    }



}
