public class Oda {
    private final int odaNumarasi;
    private String odaTipi;
    private int kapasite;
    private double geceFiyati;

    public Oda(int odaNumarasi, String odaTipi, int kapasite, double geceFiyati) {
        if (odaNumarasi < 100 || odaNumarasi > 999) {
            throw new IllegalArgumentException("Oda numarasi 100 ile 999 arasinda olmalidir.");
        }
        if (!"Tek".equals(odaTipi) && !"Çift".equals(odaTipi) && !"Aile".equals(odaTipi)) {
            throw new IllegalArgumentException("Oda tipi Tek, Çift veya Aile olmalidir.");
        }
        if (kapasite < 1 || kapasite > 6) {
            throw new IllegalArgumentException("Kapasite 1 ile 6 arasinda olmalidir.");
        }
        if (!(geceFiyati > 0)) {
            throw new IllegalArgumentException("Gece fiyati sifirdan buyuk olmalidir.");
        }

        this.odaNumarasi = odaNumarasi;
        this.odaTipi = odaTipi;
        this.kapasite = kapasite;
        this.geceFiyati = geceFiyati;
    }

    public int getOdaNumarasi() {
        return odaNumarasi;
    }

    public String getOdaTipi() {
        return odaTipi;
    }

    public int getKapasite() {
        return kapasite;
    }

    public double getGeceFiyati() {
        return geceFiyati;
    }

    public void fiyatGuncelle(double yuzde) {
        double yeniFiyat = geceFiyati * (1 + yuzde / 100);
        if (!(yeniFiyat > 0)) {
            throw new IllegalArgumentException("Yeni fiyat sifirdan buyuk olmalidir.");
        }

        geceFiyati = yeniFiyat;
    }

    public void bilgiYazdir() {
        System.out.println("Oda: " + odaNumarasi + " | Tip: " + odaTipi
                + " | Kapasite: " + kapasite + " | Gecelik: " + geceFiyati + " TL");
    }
}
