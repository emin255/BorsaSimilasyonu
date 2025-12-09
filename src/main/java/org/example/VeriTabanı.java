package org.example;

import java.sql.*;

public class VeriTabanı {
    private static final String URL = "jdbc:sqlite:borsa.db";

    public static void tablolariKur() {
        String sqlAyarlar = "CREATE TABLE IF NOT EXISTS ayarlar (" +
                "id INTEGER PRIMARY KEY , " +
                "isim TEXT, " +
                "sifre TEXT, " +
                "bakiye REAL)";

        String sqlPozisyonlar = "CREATE TABLE IF NOT EXISTS pozisyonlar (" +
                "id INTEGER PRIMARY KEY , " +
                "sahipİsmi TEXT, " +
                "sembol TEXT, " +
                "adet INTEGER, " +
                "maliyet REAL)";

        try (Connection conn = DriverManager.getConnection(URL);
             Statement stmt = conn.createStatement()) {

            stmt.execute(sqlAyarlar);
            stmt.execute(sqlPozisyonlar);

        } catch (SQLException e) {
            System.out.println("❌ Tablo kurma hatası: " + e.getMessage());
        }
    }
    public static portfoy girisYap(String kAdi, String sifre) {

        String sqlKullaniciBul = "SELECT * FROM ayarlar WHERE isim = ? AND sifre = ?";

        try (Connection conn = DriverManager.getConnection(URL)) {

            try (PreparedStatement pstmt = conn.prepareStatement(sqlKullaniciBul)) {
                pstmt.setString(1, kAdi);
                pstmt.setString(2, sifre);

                ResultSet rs = pstmt.executeQuery();

                if (rs.next()) {
                    double bakiye = rs.getDouble("bakiye");

                    portfoy girisYapanHesap = new portfoy(bakiye, kAdi, sifre);

                    yukle(girisYapanHesap, conn);

                    System.out.println("📂 Giriş Başarılı: " + kAdi);
                    return girisYapanHesap;
                }
            }
        } catch (SQLException e) {
            System.out.println("⚠️ Giriş Hatası: " + e.getMessage());
        }

        return null;
    }
    public static void kaydet(portfoy portfoy) {
        String sqlGuncelleKullanici = "UPDATE ayarlar SET bakiye = ?, sifre = ? WHERE isim = ?";

        String sqlPozisyonSil = "DELETE FROM pozisyonlar WHERE sahipİsmi = ?";
        String sqlPozisyonEkle = "INSERT INTO pozisyonlar(sahipİsmi, sembol, adet, maliyet) VALUES(?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(URL)) {
            conn.setAutoCommit(false);

            try (PreparedStatement pstmt = conn.prepareStatement(sqlGuncelleKullanici)) {
                pstmt.setDouble(1, portfoy.getBakiye());
                pstmt.setString(2, portfoy.getSifre());

                pstmt.setString(3, portfoy.getKullaniciadi());

                int etkilenenSatir = pstmt.executeUpdate();
                if (etkilenenSatir == 0) {
                    System.out.println("⚠️ Uyarı: Güncellenecek kullanıcı bulunamadı!");
                }
            }

            try (PreparedStatement pstmt = conn.prepareStatement(sqlPozisyonSil)) {
                pstmt.setString(1, portfoy.getKullaniciadi());
                pstmt.executeUpdate();
            }

            try (PreparedStatement pstmt = conn.prepareStatement(sqlPozisyonEkle)) {
                for (Pozisyon p : portfoy.getPozisyonlar()) {
                    pstmt.setString(1, portfoy.getKullaniciadi());
                    pstmt.setString(2, p.getHisse().getSembol());
                    pstmt.setInt(3, p.getAdet());
                    pstmt.setDouble(4, p.getortlamaMaliyet());
                    pstmt.executeUpdate();
                }
            }

            conn.commit(); // İşlemi Onayla
            System.out.println("💾 Kayıt Başarılı: " + portfoy.getKullaniciadi());

        } catch (SQLException e) {
            System.out.println("❌ KAYIT HATASI: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static boolean yeniKullaniciOlustur(portfoy yeniPortfoy) {
        String sqlEkle = "INSERT INTO ayarlar(isim, sifre, bakiye) VALUES(?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(URL);
             PreparedStatement pstmt = conn.prepareStatement(sqlEkle)) {

            pstmt.setString(1, yeniPortfoy.getKullaniciadi());
            pstmt.setString(2, yeniPortfoy.getSifre());
            pstmt.setDouble(3, yeniPortfoy.getBakiye());

            pstmt.executeUpdate();
            System.out.println("✅ Kayıt Başarılı: " + yeniPortfoy.getKullaniciadi());
            return true;

        } catch (SQLException e) {
            // Eğer aynı isimde kullanıcı varsa hata verir (UNIQUE kısıtlaması)
            System.out.println("❌ Kayıt Başarısız (Bu isim kullanılıyor olabilir): " + e.getMessage());
            return false;
        }
    }
    // --- YARDIMCI METOD (Private yaptık çünkü sadece bu sınıf kullanacak) ---
    private static void yukle(portfoy p, Connection conn) {
        String sql = "SELECT * FROM pozisyonlar WHERE sahipİsmi = ?";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, p.getKullaniciadi()); // Sadece bu isme ait olanları getir

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                String sembol = rs.getString("sembol");
                int adet = rs.getInt("adet");
                double maliyet = rs.getDouble("maliyet");

                // Hisse ve Pozisyonu oluştur
                Hisse hisse = new Hisse(sembol, maliyet, sembol);
                Pozisyon pozisyon = new Pozisyon(hisse, adet, maliyet);

                // Cüzdanın listesine ekle
                p.getPozisyonlar().add(pozisyon);
            }
        } catch (SQLException e) {
            System.out.println("⚠️ Hisseler yüklenirken hata: " + e.getMessage());
        }
    }
}
