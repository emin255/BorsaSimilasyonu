package org.example;

public class Pozisyon {
    private Hisse hisse;
    private int adet;
    private double ortalamaMaliyet;

    public Pozisyon(Hisse Hisse, int adet, double ortalamaMaliyet) {
        this.hisse = Hisse;
        this.adet = adet;
        this.ortalamaMaliyet = ortalamaMaliyet;
    }

    public void adetEkle(int eklenecekadet,double yenifiyat){
        double eskiMaliyet = adet*ortalamaMaliyet;
        double yeniMaliyet = eklenecekadet*yenifiyat;
        this.adet = eklenecekadet+adet;
        this.ortalamaMaliyet = (eskiMaliyet+yeniMaliyet)/this.adet;
    }
    public void adetEksilt(int eksilecekadet){
        this.adet = adet-eksilecekadet;
    }

    public double anlıkDegerHesapla(){
        return adet*this.hisse.getFiyat();
    }

    public Hisse getHisse() {
        return hisse;
    }

    public void setHisse(Hisse hisse) {
        this.hisse = hisse;
    }

    public int getAdet() {
        return adet;
    }

    public void setAdet(int adet) {
        this.adet = adet;
    }

    public double getortlamaMaliyet() {
        return ortalamaMaliyet;
    }

    public void setMaliyet(double maliyet) {
        this.ortalamaMaliyet = maliyet;
    }
}
