public class Rezervasyon {
    private Misafir misafir;
    private Oda oda;
    private int kisiSayisi;
    private int geceSayisi;

    public Rezervasyon(Misafir misafir, Oda oda, int kisiSayisi, int geceSayisi) {
        if (misafir == null || oda == null) {
            throw new IllegalArgumentException("Misafir ve oda null olamaz.");
        }
        if (kisiSayisi < 1 || kisiSayisi > oda.getKapasite()) {
            throw new IllegalArgumentException("Kisi sayisi 1 ile oda kapasitesi arasinda olmalidir.");
        }
        if (geceSayisi < 1 || geceSayisi > 30) {
            throw new IllegalArgumentException("Gece sayisi 1 ile 30 arasinda olmalidir.");
        }

        this.misafir = misafir;
        this.oda = oda;
        this.kisiSayisi = kisiSayisi;
        this.geceSayisi = geceSayisi;
    }

    public Misafir getMisafir() {
        return misafir;
    }

    public Oda getOda() {
        return oda;
    }

    public int getKisiSayisi() {
        return kisiSayisi;
    }

    public int getGeceSayisi() {
        return geceSayisi;
    }

    public double toplamUcret() {
        double toplamUcret = oda.getGeceFiyati() * geceSayisi;
        if (geceSayisi >= 7) {
            toplamUcret = toplamUcret * 0.9;
        }
        return toplamUcret;
    }

    public void ozetYazdir() {
        System.out.println("Misafir: " + misafir.tamAd()
                + " | Oda: " + oda.getOdaNumarasi()
                + " | Gece: " + geceSayisi
                + " | Toplam ucret: " + toplamUcret() + " TL");
    }
}
