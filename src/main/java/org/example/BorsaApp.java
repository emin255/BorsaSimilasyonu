package org.example;

import javafx.application.Application;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.List;

public class BorsaApp extends Application {

    private portfoy benimPortfoy;
    private Stage anaPencere; // Pencereyi her yerden erişebilmek için buraya koyduk
    //
    // Deneme
    @Override
    public void start(Stage pencere) {
        this.anaPencere = pencere;
        VeriTabanı.tablolariKur(); // Veritabanını hazırla

        // Uygulama açılınca direkt Giriş Ekranını göster
        girisEkraniniGoster();

        pencere.setTitle("Borsa Takip Sistemi v2.0");
        pencere.show();
    }

    // --- SAHNE 1: GİRİŞ EKRANI ---
    private void girisEkraniniGoster() {
        VBox girisLayout = new VBox(10);
        girisLayout.setPadding(new Insets(20));
        girisLayout.setAlignment(Pos.CENTER);

        Label baslik = new Label("🔐 Kullanıcı Girişi");
        baslik.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        TextField kadiInput = new TextField();
        kadiInput.setPromptText("Kullanıcı Adı");

        PasswordField sifreInput = new PasswordField();
        sifreInput.setPromptText("Şifre");

        Button girisButon = new Button("Giriş Yap");
        Label mesajLabel = new Label(); // Hata mesajları için

        Button kaydolButton = new Button("Kaydol");
        kaydolButton.setOnAction(e -> {
            String kadi = kadiInput.getText();
            String sifre = sifreInput.getText();
            portfoy portfoy = new portfoy(10000, kadi, sifre);
            VeriTabanı.yeniKullaniciOlustur(portfoy);
            this.benimPortfoy = portfoy;
            anaEkraniGoster();
        });
        girisButon.setOnAction(e -> {
            String kadi = kadiInput.getText();
            String sifre = sifreInput.getText();

            // Veritabanından sorgula
            portfoy girisYapan = VeriTabanı.girisYap(kadi, sifre);

            if (girisYapan != null) {
                // BAŞARILI!
                this.benimPortfoy = girisYapan;
                anaEkraniGoster(); // Tablo ekranına geç
            } else {
                // BAŞARISIZ
                mesajLabel.setText("❌ Hatalı kullanıcı adı veya şifre!");
                mesajLabel.setStyle("-fx-text-fill: red;");
            }
        });

        girisLayout.getChildren().addAll(baslik, kadiInput, sifreInput, girisButon, mesajLabel,kaydolButton);
        Scene girisSahnesi = new Scene(girisLayout, 300, 250);
        anaPencere.setScene(girisSahnesi);
    }
    private void anaEkraniGoster() {
        Label baslikLabel = new Label("📈 Portföy: " + benimPortfoy.getKullaniciadi());
        baslikLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        Label bakiyeLabel = new Label("Nakit Bakiye: $" + benimPortfoy.getBakiye());
        bakiyeLabel.setStyle("-fx-font-size: 16px;");

        Label totalBakiyeLabel = new Label("Total Bakiye "+ benimPortfoy.getTotalBakiye());
        totalBakiyeLabel.setStyle("-fx-font-size: 16px;");

        TableView<Pozisyon> tablo = new TableView<>();

        TableColumn<Pozisyon, String> sembolKolon = new TableColumn<>("Hisse");
        sembolKolon.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getHisse().getSembol()));

        TableColumn<Pozisyon, Number> adetKolon = new TableColumn<>("Adet");
        adetKolon.setCellValueFactory(data -> new SimpleIntegerProperty(data.getValue().getAdet()));

        TableColumn<Pozisyon, Number> maliyetKolon = new TableColumn<>("Ort. Maliyet");
        maliyetKolon.setCellValueFactory(data -> new SimpleDoubleProperty(data.getValue().getortlamaMaliyet()));

        TableColumn<Pozisyon, Number> fiyatKolon = new TableColumn<>("Güncel Fiyat");
        fiyatKolon.setCellValueFactory(data -> new SimpleDoubleProperty(data.getValue().getHisse().getFiyat()));

        tablo.getColumns().addAll(sembolKolon, adetKolon, maliyetKolon, fiyatKolon);

        List<Pozisyon> liste = benimPortfoy.getPozisyonlar();
        ObservableList<Pozisyon> veri = FXCollections.observableArrayList(liste);
        tablo.setItems(veri);

        Button yenileButton = new Button("🔄 Fiyatları Güncelle");
        yenileButton.setOnAction(e -> {
            benimPortfoy.fiyatlarıGüncelle();
            bakiyeLabel.setText("Nakit Bakiye: $" + benimPortfoy.getBakiye());

            tablo.refresh();
        });

        TextField sembolKutusu = new TextField();
        sembolKutusu.setPromptText("Sembol (Örn: IBM)"); // Silik yazı
        sembolKutusu.setPrefWidth(100); // Genişlik ayarı
        sembolKutusu.setPrefSize(100, 100);

        TextField adetKutusu = new TextField();
        adetKutusu.setPromptText("Adet");

        Button satınAlButton = new Button("Hisse Satın Al");

        HBox alimPaneli = new HBox(10); // Elemanlar arası 10px boşluk
        alimPaneli.setPadding(new Insets(10));
        alimPaneli.getChildren().addAll(sembolKutusu, adetKutusu, satınAlButton);

        satınAlButton.setOnAction(e -> {
            String sembol = sembolKutusu.getText().trim().toUpperCase();
            String adetYazisi= adetKutusu.getText();
            int adet = Integer.parseInt(adetYazisi.trim());
            benimPortfoy.hisseSatınAl(sembol, adet);
            bakiyeLabel.setText("Nakit Bakiye $" + benimPortfoy.getBakiye());
            sembolKutusu.clear();
            adetKutusu.clear();
            List<Pozisyon> guncelListe = benimPortfoy.getPozisyonlar();
            ObservableList<Pozisyon> guncelVeri = FXCollections.observableArrayList(guncelListe);
            tablo.setItems(guncelVeri);
            tablo.refresh();
        });

        // Çıkış Butonu
        Button cikisButton = new Button("Çıkış Yap");
        cikisButton.setOnAction(e -> {
            // Çıkarken kaydet
            VeriTabanı.kaydet(benimPortfoy);
            // Giriş ekranına dön
            girisEkraniniGoster();
        });

        VBox anaLayout = new VBox(15);
        anaLayout.setPadding(new Insets(20));
        anaLayout.getChildren().addAll(totalBakiyeLabel,baslikLabel, bakiyeLabel, tablo, yenileButton, cikisButton,satınAlButton,alimPaneli,sembolKutusu,adetKutusu);

        Scene anaSahne = new Scene(anaLayout, 600, 500);
        anaPencere.setScene(anaSahne);
    }

    public static void main(String[] args) {
        launch(args);
    }
}