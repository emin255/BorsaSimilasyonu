package org.example;

public abstract class Varlık {
    private String sembol;
    private double fiyat;
    private String isim;

    public Varlık(String sembol, double fiyat, String isim) {
        this.sembol = sembol;
        this.fiyat = fiyat;
        this.isim = isim;
    }
    public String getSembol() {
        return sembol;
    }

    public void setSembol(String sembol) {
        this.sembol = sembol;
    }

    public double getFiyat() {
        return fiyat;
    }

    public void setFiyat(double fiyat) {
        this.fiyat = fiyat;
    }

    public String getIsim() {
        return isim;
    }

    public void setIsim(String isim) {
        this.isim = isim;
    }

}
